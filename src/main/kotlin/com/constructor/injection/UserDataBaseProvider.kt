package com.constructor.injection

class UserDataBaseProvider: UserDataProvider {

    override fun getUserDetails(): String {
        return "User Data from Database"
    }
}