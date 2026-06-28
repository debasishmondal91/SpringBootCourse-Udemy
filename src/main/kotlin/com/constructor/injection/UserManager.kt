package com.constructor.injection

class UserManager(private val userDataProvider: UserDataProvider) {

    fun getUserDetails(): String {
        return userDataProvider.getUserDetails()
    }
}