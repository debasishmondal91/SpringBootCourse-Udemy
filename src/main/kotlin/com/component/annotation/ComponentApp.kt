package com.component.annotation

import org.springframework.boot.runApplication
import org.springframework.context.ApplicationContext
import org.springframework.context.support.ClassPathXmlApplicationContext

class ComponentApp

fun main(args: Array<String>) {
    runApplication<ComponentApp>(*args)

    val context: ApplicationContext = ClassPathXmlApplicationContext("applicationComponentContext.xml")
    val employee = context.getBean("employee") as Employee

    println("Employee Details: $employee")
}