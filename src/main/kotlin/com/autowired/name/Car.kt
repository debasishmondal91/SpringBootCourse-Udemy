package com.autowired.name

class Car {

    lateinit var specification: Specification

    fun displayDetails() {
        println("Car details: $specification")
    }
}