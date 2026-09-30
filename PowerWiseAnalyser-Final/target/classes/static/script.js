/* =========================================================
   SECTION NAVIGATION
   ========================================================= */

function showSection(sectionId) {

    const sections =
        document.querySelectorAll(".page-section");

    sections.forEach(function(section) {
        section.classList.remove("active");
    });

    const selectedSection =
        document.getElementById(sectionId);

    if (selectedSection) {
        selectedSection.classList.add("active");
    }

    // Load dashboard when dashboard is opened
    if (sectionId === "dashboard") {
        loadDashboard();
    }

    // Load meters
    if (sectionId === "meter") {
        loadMeters();
    }

    // Load appliances
    if (sectionId === "appliance") {
        loadAppliances();
    }

    window.scrollTo({
        top: 0,
        behavior: "smooth"
    });
}


/* =========================================================
   DASHBOARD
   ========================================================= */

async function loadDashboard() {

    let userId =
        localStorage.getItem("powerwiseUserId");

    let userName =
        localStorage.getItem("powerwiseUserName");

    let userEmail =
        localStorage.getItem("powerwiseUserEmail");


    /*
     * If user ID is not available,
     * use user ID 1 for testing.
     */

    if (
        !userId ||
        userId === "0" ||
        userId === "null" ||
        userId === "undefined"
    ) {

        userId = "1";

        localStorage.setItem(
            "powerwiseUserId",
            userId
        );
    }


    /* =====================================================
       DISPLAY USER NAME
       ===================================================== */

    const welcomeElement =
        document.getElementById(
            "dashboardWelcome"
        );


    if (welcomeElement) {

        if (
            userName &&
            userName !== "null" &&
            userName !== "undefined"
        ) {

            welcomeElement.textContent =
                "Welcome, " +
                userName +
                "! 👋";

        }

        else if (userEmail) {

            welcomeElement.textContent =
                "Welcome, " +
                userEmail +
                "! 👋";

        }

        else {

            welcomeElement.textContent =
                "Welcome to PowerWise";
        }
    }


    /* =====================================================
       LOAD DASHBOARD DATA
       ===================================================== */

    try {

        const response =
            await fetch(
                "/api/dashboard/" +
                userId
            );


        if (!response.ok) {

            console.error(
                "Dashboard API failed:",
                response.status
            );

            return;
        }


        const data =
            await response.json();


        /* =================================================
           CURRENT USAGE
           ================================================= */

        const usageElement =
            document.getElementById(
                "dashboardUsage"
            );


        if (usageElement) {

            usageElement.textContent =
                Number(
                    data.totalConsumption || 0
                ).toFixed(2)
                + " kWh";
        }


        /* =================================================
           APPLIANCES
           ================================================= */

        const appliancesElement =
            document.getElementById(
                "dashboardAppliances"
            );


        if (appliancesElement) {

            appliancesElement.textContent =
                data.totalAppliances || 0;
        }


        /* =================================================
           CURRENT BILL
           ================================================= */

        const billElement =
            document.getElementById(
                "dashboardBill"
            );


        if (billElement) {

            billElement.textContent =
                "₹ " +
                Number(
                    data.currentBill || 0
                ).toFixed(2);
        }


        /* =================================================
           ALERTS
           ================================================= */

        const alertsElement =
            document.getElementById(
                "dashboardAlerts"
            );


        if (alertsElement) {

            alertsElement.textContent =
                data.totalAlerts || 0;
        }

    }

    catch (error) {

        console.error(
            "Dashboard error:",
            error
        );
    }
}


/* =========================================================
   LOGIN
   ========================================================= */

const loginForm =
    document.getElementById(
        "loginForm"
    );


if (loginForm) {

    loginForm.addEventListener(
        "submit",
        async function(event) {

            event.preventDefault();


            const email =
                document.getElementById(
                    "loginEmail"
                ).value.trim();


            const password =
                document.getElementById(
                    "loginPassword"
                ).value.trim();


            if (!email || !password) {

                alert(
                    "Please enter email and password."
                );

                return;
            }


            try {

                const response =
                    await fetch(
                        "/api/users/login",
                        {
                            method: "POST",

                            headers: {
                                "Content-Type":
                                    "application/json"
                            },

                            body:
                                JSON.stringify({
                                    email: email,
                                    password: password
                                })
                        }
                    );


                if (!response.ok) {

                    alert(
                        "Login failed. Please check your email and password."
                    );

                    return;
                }


                const user =
                    await response.json();


                /* =================================================
                   CHECK USER
                   ================================================= */

                if (
                    !user ||
                    !user.userId
                ) {

                    alert(
                        "Invalid email or password."
                    );

                    return;
                }


                /* =================================================
                   SAVE USER ID
                   ================================================= */

                localStorage.setItem(
                    "powerwiseUserId",
                    user.userId
                );


                /* =================================================
                   GET USER NAME
                   ================================================= */

                let loggedInName =
                    user.userName;


                /*
                 * If userName is not available,
                 * fetch user details using user ID.
                 */

                if (
                    !loggedInName ||
                    loggedInName === "null" ||
                    loggedInName === "undefined"
                ) {

                    try {

                        const userResponse =
                            await fetch(
                                "/api/users/" +
                                user.userId
                            );


                        if (userResponse.ok) {

                            const fullUser =
                                await userResponse.json();


                            loggedInName =
                                fullUser.userName;
                        }

                    }

                    catch (error) {

                        console.error(
                            "User details error:",
                            error
                        );
                    }
                }


                /* =================================================
                   FINAL FALLBACK
                   ================================================= */

                if (
                    !loggedInName ||
                    loggedInName === "null" ||
                    loggedInName === "undefined"
                ) {

                    loggedInName =
                        email.substring(
                            0,
                            email.indexOf("@")
                        );
                }


                /* =================================================
                   SAVE USER INFORMATION
                   ================================================= */

                localStorage.setItem(
                    "powerwiseUserName",
                    loggedInName
                );


                localStorage.setItem(
                    "powerwiseUserEmail",
                    email
                );


                /* =================================================
                   SUCCESS MESSAGE
                   ================================================= */

                alert(
                    "Login successful! Welcome " +
                    loggedInName
                );


                /* =================================================
                   OPEN DASHBOARD
                   ================================================= */

                showSection(
                    "dashboard"
                );


                /*
                 * Load dashboard immediately
                 */

                loadDashboard();

            }

            catch (error) {

                console.error(
                    "Login error:",
                    error
                );


                alert(
                    "Cannot connect to server. " +
                    "Please make sure Spring Boot is running."
                );
            }

        }
    );
}


/* =========================================================
   LOAD USER NAME WHEN PAGE OPENS
   ========================================================= */

document.addEventListener(
    "DOMContentLoaded",
    function() {

        const userId =
            localStorage.getItem(
                "powerwiseUserId"
            );


        /*
         * If user is already logged in,
         * show dashboard data.
         */

        if (userId) {

            loadDashboard();
        }

    }
);