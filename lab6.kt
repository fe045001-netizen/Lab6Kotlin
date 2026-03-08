class Player(val firstName: String, val lastName: String) {

    var totalPoints: Int = 0
    var bestLevelScore: Int = 0

    fun getFullName(): String {
        return firstName + " " + lastName
    }
}

class ScoreManager {

    fun updateBestScore(currentBest: Int, levelScore: Int): Int {
        if (levelScore > currentBest) {
            return levelScore
        }
        return currentBest
    }
}

fun main() {

    val player1 = Player("Nicola", "Tesla")
    val player2 = Player("Thomas", "Edison")

    val scoreManager = ScoreManager()
    var levelPoints = 0

    // --- Player 1 scores : 20, 35, 25 ---
    levelPoints = 20
    player1.totalPoints += levelPoints
    player1.bestLevelScore = scoreManager.updateBestScore(player1.bestLevelScore, levelPoints)

    levelPoints = 35
    player1.totalPoints += levelPoints
    player1.bestLevelScore = scoreManager.updateBestScore(player1.bestLevelScore, levelPoints)

    levelPoints = 25
    player1.totalPoints += levelPoints
    player1.bestLevelScore = scoreManager.updateBestScore(player1.bestLevelScore, levelPoints)

    // --- Player 2 scores : 15, 30, 10 ---
    levelPoints = 15
    player2.totalPoints += levelPoints
    player2.bestLevelScore = scoreManager.updateBestScore(player2.bestLevelScore, levelPoints)

    levelPoints = 30
    player2.totalPoints += levelPoints
    player2.bestLevelScore = scoreManager.updateBestScore(player2.bestLevelScore, levelPoints)

    levelPoints = 10
    player2.totalPoints += levelPoints
    player2.bestLevelScore = scoreManager.updateBestScore(player2.bestLevelScore, levelPoints)

    // --- Determine the winner ---
    val winnerPlayer: Player
    if (player1.totalPoints >= player2.totalPoints) {
        winnerPlayer = player1
    } else {
        winnerPlayer = player2
    }

    println("Winner " + winnerPlayer.getFullName() + " with a combined score of " + winnerPlayer.totalPoints)
    println("Personal Best Score = " + winnerPlayer.bestLevelScore)
}
