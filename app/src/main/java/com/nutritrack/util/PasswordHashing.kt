package com.nutritrack.util

import java.security.MessageDigest

// Use the SHA-256 Algorithm for hashing
private const val ALGORITHM = "SHA-256"

// Hashes a given input string using the specified hashing algorithm.
fun hashPassword(password: String): String {
    val bytes = MessageDigest.getInstance(ALGORITHM).digest(password.toByteArray())
    return bytes.joinToString("") { "%02x".format(it) }
}

// Verifies if a given password string matches the hashed value of the password stored in the
// database.
fun verifyHash(password: String, hashedValue: String?): Boolean {
    val inputHash = hashPassword(password)
    return inputHash == hashedValue
}