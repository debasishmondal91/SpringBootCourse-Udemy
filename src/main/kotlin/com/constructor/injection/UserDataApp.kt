package com.constructor.injection

import com.example.springexample.SpringExampleApplication
import org.springframework.boot.runApplication
import org.springframework.context.ApplicationContext
import org.springframework.context.support.ClassPathXmlApplicationContext

class UserDataApp

fun main(args: Array<String>) {
    runApplication<SpringExampleApplication>(*args)

    val context: ApplicationContext = ClassPathXmlApplicationContext("applicationBeanContext.xml")

    val userManager = context.getBean("userManager") as UserManager

    println("userManager: ${userManager.getUserDetails()}")

}

