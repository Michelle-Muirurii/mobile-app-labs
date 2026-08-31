//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("Welcome to the Tenant Management System")
    println("--------Tenant----------")
    println("-----------------------------------")
    println("Welcome to Tenant Management System")
    println("-----------------------------------\n")

    println("------------Tenant One-------------")

    val tenantName = "Fareed Kamau"
    val phoneNumber = "+2367"
    val tenantEmail = "fareed.kamau@strathmore.edu"
    val tenantId = 204
    val rentDue = 22300.0
    // Explicitly stating the Data Types
    val block: Char = 'D'
    var hasPaid: Boolean =  true
    println("Enter the Amount Paid: ")
    var tenantAmountPaid = readln().toInt()

    //String Template Expression
    println("TenantName: $tenantName")
    //Operator - Example (-) as a {Mathematical Operator and there is a method syntax(use of words like times, div)}, Comparison Operator (like greater than, less than) and Logical (Like or, and)
    println("The Tenant owes us ${rentDue - tenantAmountPaid}")
    var tenantBalance: Double = rentDue - tenantAmountPaid

    // if/else statement to make decisions
    if (tenantBalance == 0.0){
        println("Rent Status: Paid!")
    }else if (tenantBalance < 10000){
        println("The Tenant owes us an Understandable Amount")
    }else {
        println("The Tenant owes us way too much!")
    }

    // Ranges {(downTo - in descending order), step size(used when skipping in a range like from 1..6 step 2 to give output of 1,3,5)}
    // When Statement - easier method than using if/else statements
    // For Loops - Allows multiple items to be printed instead of repeating the lines of code
    // While Loops - {always need a condition as the line of code only runs if it meets the condition stated} and to stop, we use 'statement--'}
    // Do-While Loops - Code runs first then the condition is checked after code runs
    // Repeat Loops - For Example, repeat(2) where the printed line will be repeated twice

}

