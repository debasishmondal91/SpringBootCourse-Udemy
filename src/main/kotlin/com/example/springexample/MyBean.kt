package com.example.springexample

class MyBean {

    val message: String? = null

    private fun setMessage(msg: String) {
        println(msg)
    }

    private fun showMessage() {
        println(message)
    }
}