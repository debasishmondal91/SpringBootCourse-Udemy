package com.autowired.name

import org.springframework.beans.factory.getBean
import org.springframework.boot.runApplication
import org.springframework.context.ApplicationContext
import org.springframework.context.support.ClassPathXmlApplicationContext

class AutowiredApp

fun main(args: Array<String>) {
    runApplication<AutowiredApp>(*args)

    val context: ApplicationContext =
        ClassPathXmlApplicationContext("applicationAutowiredContext.xml")

    val myCar = context.getBean<Car>("carBean")
    myCar.displayDetails()
}