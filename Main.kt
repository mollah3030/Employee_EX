open class Employee(
    protected val name: String,
    protected val baseSalary: Double
) {
    open fun calculateSalary(): Double {
        return baseSalary
    }
}

class FullTimeEmployee(
    name: String,
    baseSalary: Double,
    private val bonus: Double
) : Employee(name, baseSalary) {
    override fun calculateSalary(): Double {
        return baseSalary + bonus
    }
}

class PartTimeEmployee(
    name: String,
    private val hourlyRate: Double,
    private val hoursWorked: Int
) : Employee(name, baseSalary = 0.0) {
    override fun calculateSalary(): Double {
        return hourlyRate * hoursWorked
    }
}

fun main() {
    val employees: Map<String, Employee> = mapOf(
        "Alice" to FullTimeEmployee("Alice", 3000.0, 500.0),
        "Bob" to PartTimeEmployee("Bob", 20.0, 80),
        "Charlie" to FullTimeEmployee("Charlie", 2800.0, 300.0),
        "Diana" to PartTimeEmployee("Diana", 18.5, 60)
    )

    for ((name, employee) in employees) {
        val salary = employee.calculateSalary()
        println("$name's salary: $salary")
    }
}
