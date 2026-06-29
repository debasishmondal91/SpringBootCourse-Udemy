package com.component.annotation

import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.stereotype.Component

@Component
@SpringBootApplication
data class Employee(
    @Value("\${employee.default-id:101}")
    private val id: Int,
    private val firstName: String? = null,
    private val lastName: String? = null,
    private val salary: Double? = null,
)
