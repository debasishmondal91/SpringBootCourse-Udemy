package com.example.springexample

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.ApplicationContext
import org.springframework.context.support.ClassPathXmlApplicationContext

@SpringBootApplication
class SpringExampleApplication

fun main(args: Array<String>) {
    runApplication<SpringExampleApplication>(*args)

    val context: ApplicationContext = ClassPathXmlApplicationContext("applicationBeanContext.xml")
    val myBean = context.getBean("myBean") as MyBean
    println("myBean: ${myBean.message}")
}
