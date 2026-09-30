package com.hibernate.controller;

import org.springframework.web.bind.annotation.*;

import com.hibernate.entity.User;
import com.hibernate.repo.PowerWiseREPO;

/*
 * =========================================================
 * USER CONTROLLER
 * =========================================================
 *
 * This controller connects the frontend with the
 * existing Hibernate repository.
 *
 * Flow:
 *
 * index.html
 *     ↓
 * JavaScript
 *     ↓
 * UserController
 *     ↓
 * PowerWiseREPO
 *     ↓
 * Hibernate
 *     ↓
 * MySQL
 *
 * We are NOT creating CRUD again.
 * We are using the existing PowerWiseREPO CRUD methods.
 */

@RestController
@RequestMapping("/api/users")
public class UserController {

    /*
     * Existing Hibernate repository.
     */
    private final PowerWiseREPO repo = new PowerWiseREPO();


    /*
     * =====================================================
     * CREATE USER
     * =====================================================
     *
     * HTTP:
     * POST /api/users
     */
    @PostMapping
    public String createUser(@RequestBody User user) {

        // Save user using existing Hibernate repository
        repo.saveUser(user);

        return "User created successfully";
    }


    /*
     * =====================================================
     * LOGIN USER
     * =====================================================
     *
     * HTTP:
     * POST /api/users/login
     *
     * The frontend sends email and password.
     * We check them against users stored in the database.
     */
    @PostMapping("/login")
    public User login(@RequestBody User loginUser) {

        // Get all users from database
        for (User user : repo.getAllUsers()) {

            // Check email and password
            if (user.getEmail().equals(loginUser.getEmail())
                    && user.getPassword().equals(loginUser.getPassword())) {

                // Login successful
                return user;
            }
        }

        // Login failed
        return null;
    }


    /*
     * =====================================================
     * GET USER BY ID
     * =====================================================
     *
     * HTTP:
     * GET /api/users/{id}
     */
    @GetMapping("/{id}")
    public User getUser(@PathVariable int id) {

        return repo.getUserById(id);
    }


    /*
     * =====================================================
     * GET ALL USERS
     * =====================================================
     *
     * HTTP:
     * GET /api/users
     */
    @GetMapping
    public Object getAllUsers() {

        return repo.getAllUsers();
    }


    /*
     * =====================================================
     * UPDATE USER
     * =====================================================
     *
     * HTTP:
     * PUT /api/users/{id}
     */
    @PutMapping("/{id}")
    public String updateUser(
            @PathVariable int id,
            @RequestBody User user) {

        // Set the ID received from the URL
        user.setUserId(id);

        // Update using existing Hibernate repository
        repo.updateUser(user);

        return "User updated successfully";
    }


    /*
     * =====================================================
     * DELETE USER
     * =====================================================
     *
     * HTTP:
     * DELETE /api/users/{id}
     */
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id) {

        // Delete using existing Hibernate repository
        repo.deleteUser(id);

        return "User deleted successfully";
    }
}