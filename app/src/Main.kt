fun printPersonName(person: Person) {
    println("This is a ${person.getName()}")
}

fun main() {
    val employee = Employee()
    val manager = Manager()

    printPersonName(employee)  // Output: This is a Employee
    printPersonName(manager)   // Output: This is a Manager
}
