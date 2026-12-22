class BankAccount(val accountID: String, var balance: Double) {
    constructor(accountID: String) : this(accountID, 0.0)

    fun deposit(amount: Double) {
        if (amount <= 0.0) {
            println("Error: Deposit amount must be positive")
            return
        }
        balance += amount
        println("Deposited $amount -> New balance: ${balance.toInt()}")
    }

    fun withdraw(amount: Double) {
        if (amount <= 0.0) {
            println("Error: Withdrawal amount must be positive")
        } else if (balance >= amount) {
            balance -= amount
            println("Withdrew $amount -> New balance: ${balance.toInt()}")
        } else {
            println("Error: Insufficient balance to withdraw ${amount.toInt()}")
        }
    }
}
