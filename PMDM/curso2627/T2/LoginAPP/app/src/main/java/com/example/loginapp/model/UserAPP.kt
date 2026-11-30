package com.example.loginapp.model

import java.io.Serializable

class UserAPP(
    var mail: String,
    var pass: String,
    var age: Int = 0,
    var name: String? = null
): Serializable{
    override fun toString(): String {
        return mail
    }
}