var prohibited_words = listOf(
    "free",
    "money",
    "earn",
    "win",
    "prize",
    "click",
    "buy",
    "unbeatable",
    "promotion",
    "deal",
    "reward",
    "coupon",
    "discount",
    "price",
    "alert",
    "account",
    "delivery",
    "order",
    "purchase",
    "brand-new",
    "congratulations",
    "fee",
    "claim"
)

fun spam_score(message: String): Int {
    var score = 0
    val cleanMessage = message.trim()
    val lowerMessage = cleanMessage.lowercase()
    var words = lowerMessage.count { it.isWhitespace() } + 1
    if (words > 5)
        score++
    var exclamations = lowerMessage.count { it == '!' }
    if (exclamations > 3)
        score++
    for (word in prohibited_words)
        if (word in lowerMessage)
            score += 2
    return score
}

fun main() {
    var result: Int
    var messages = listOf(
        "Courier Notice: Your package is on hold due to an incomplete address. Update your delivery details within 24 hours to avoid return.",
        "Security Alert: Did you authorize a transfer of 1,450 RON? If not, secure your account immediately here",
        "Hey, are we still meeting for coffee tomorrow?",
        "Action Required: Your account will be locked in 24 hours. Body: 'Dear Customer, we detected an unusual sign-in attempt. Click here to verify your identity and password, or your account will be permanently suspended'",
        "Thank you for your order #89421. Body: 'Your payment of $499.99 for an Apple Watch has been processed. If you did not make this purchase, call our support desk immediately to cancel.'",
        "CONGRATULATIONS! You've been selected! Body: 'You are today's lucky winner of a brand-new smartphone! Claim your reward now by paying a small shipping fee.'",
        "BUY NOW!!! SPECIAL DISCOUNT!!!",
        "Hello! How are you?",
    )
    for (message in messages) {
        result = spam_score(message)
        if (result >= 5)
            println("Score: $result. This message is spam.\n")
        else
            println("Score: $result.This message is not spam.\n")
    }

}
