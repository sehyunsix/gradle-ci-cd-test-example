package org.example.gradlecicdtestexample

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class GradleCiCdTestExampleApplication

fun main(args: Array<String>) {
    runApplication<GradleCiCdTestExampleApplication>(*args)
}
