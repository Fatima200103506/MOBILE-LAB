import java.time.Instant
data class Transaction(
    val type: String,
    val amount: Double,
    val timestamp: Long,
    val note: String?
)

class Account(
    val accountId: String,
    val owner: String,
    balance: Double
) {
    private var balance = balance
    val transactions = mutableListOf<Transaction>()

    fun deposit(amount: Double) = apply {
        if (amount > 0) {
            balance += amount
            transactions.add(Transaction("DEPOSIT", amount, System.currentTimeMillis(), null))
            println("Deposited $amount to $owner") // пример использования 'also'
        } else println("Invalid deposit amount")
    }

    fun withdraw(amount: Double) {
        if (amount > 0 && amount <= balance) {
            balance -= amount
            transactions.add(Transaction("WITHDRAW", amount, System.currentTimeMillis(), null))
        } else println("Invalid withdrawal")
    }

    fun transferTo(target: Account, amount: Double) {
        if (amount > 0 && amount <= balance) {
            withdraw(amount)
            target.deposit(amount)
            transactions.add(Transaction("TRANSFER", amount, System.currentTimeMillis(), "To ${target.owner}"))
        } else println("Invalid transfer")
    }

    fun getBalance() = balance
}

fun printStatement(account: Account, lastN: Int = 5) = with(account) {
    println("\nAccount: $accountId, Owner: $owner, Balance: ${getBalance()}")
    println("Last $lastN transactions:")
    transactions.takeLast(lastN).forEach {
        it.note?.let { note -> println("${it.type}: ${it.amount}, note: $note") }
            ?: println("${it.type}: ${it.amount}")
    }
}
fun findTransactionsOver(account: Account, amount: Double) =
    account.transactions.filter { it.amount > amount }


fun totalSpent(account: Account) =
    account.transactions.filter { it.type == "WITHDRAW" || it.type == "TRANSFER" }
        .sumOf { it.amount }