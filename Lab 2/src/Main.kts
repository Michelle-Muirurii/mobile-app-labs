#!/usr/bin/env kotlin

fun main() {
    println("-----------------------------------")
    println("Welcome to the Tenant Management System")
    println("--------Tenant----------")
    println("-----------------------------------")

    ///////////////////////-------------------------/////////
    //----------- TENANT INFORMATION ------------------//

    val tenantName: String ="Aaron Abonyo"
    val phoneNumber: String ="079100257"
    val tenantEmail: String? ="aaronabonyo@gmail.com"
    val rentPayable: Double = 20000.0
    val amountPaid: Double = 30000.0
    val tenantID : Int = 1

    val tenant: MutableList<String> = mutablelidtof(
        "Jane Wanjiku" ,
        "Brian Omar" ,
        "Mary Ochieng"
    )

    //add a tenant
    tenants. add("Malcolm Wachira")

    //property List
    val houses: Array<String> = arrayOf(
        "A-101" ,
        "A-102" ,
        "A-103" ,
        "A-104" ,
        "A-105"
    )
    //Rent Information
    val balance :Double = rentPayable- amountPaid
    val monthInArrears = 2

    val rentOutstanding :Boolean =balance >0
    val needsReminder :Boolean =rentOutstanding && monthInArrears > 0

    var running = true

    println("-----------------------------------")
    println("Welcome to the Tenant Management System")
    println("----------------------------------")
    println("Welcome property manager\n")

    while (running) {
        println("-----------------------------------")
        println("Main Menu")
        println("----------------------------------")
        println(" 1. View all tenants")
        println(" 2. View available houses")
        println(" 3. Check tenant rent")
        println(" 4. Check tenant status")
        println(".....................")
    }
    println("Choose an option")


}