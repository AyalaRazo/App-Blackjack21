package com.blackjack21.model

enum class Suit(val symbol: String, val isRed: Boolean) {
    HEARTS("♥", true),
    DIAMONDS("♦", true),
    CLUBS("♣", false),
    SPADES("♠", false)
}

enum class Rank(val display: String, val baseValue: Int) {
    ACE("A", 11),
    TWO("2", 2),
    THREE("3", 3),
    FOUR("4", 4),
    FIVE("5", 5),
    SIX("6", 6),
    SEVEN("7", 7),
    EIGHT("8", 8),
    NINE("9", 9),
    TEN("10", 10),
    JACK("J", 10),
    QUEEN("Q", 10),
    KING("K", 10)
}

data class Card(
    val rank: Rank,
    val suit: Suit,
    val isFaceUp: Boolean = true
) {
    val displayValue: String get() = rank.display
    val isRed: Boolean get() = suit.isRed
    val isAce: Boolean get() = rank == Rank.ACE
}

class Deck {
    private val cards: MutableList<Card> = mutableListOf()

    init {
        reset()
    }

    fun reset() {
        cards.clear()
        for (suit in Suit.values()) {
            for (rank in Rank.values()) {
                cards.add(Card(rank, suit))
            }
        }
        shuffle()
    }

    fun shuffle() {
        cards.shuffle()
    }

    fun drawCard(): Card? {
        return if (cards.isNotEmpty()) cards.removeAt(0) else null
    }

    val size: Int get() = cards.size
}

fun calculateHandValue(hand: List<Card>, targetScore: Int = 21): Int {
    var total = 0
    var aces = 0

    for (card in hand) {
        if (card.isAce) {
            aces++
            total += 11
        } else {
            total += card.rank.baseValue
        }
    }

    while (total > targetScore && aces > 0) {
        total -= 10
        aces--
    }

    return total
}

fun isBust(hand: List<Card>, targetScore: Int = 21): Boolean =
    calculateHandValue(hand, targetScore) > targetScore

fun isBlackjack(hand: List<Card>, targetScore: Int = 21): Boolean =
    hand.size == 2 && calculateHandValue(hand, targetScore) == targetScore
