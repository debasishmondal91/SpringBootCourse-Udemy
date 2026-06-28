package com.constructor.injection

class NewDataBaseProvider: UserDataProvider {

    override fun getUserDetails(): String {
        return "New Database in Action"
    }
}