package com.example.shared

expect fun platform(): String

fun helloWorld(): String {
    return "Hello, ${platform()}!"
}