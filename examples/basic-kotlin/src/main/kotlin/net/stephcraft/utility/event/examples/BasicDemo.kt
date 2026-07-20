package net.stephcraft.utility.event.examples

import net.stephcraft.utility.Event

/** Demo */
fun main() {
    val player = Player()
    val playerLog = PlayerLog(player) // this adds console log functionality to the player

    with(player) {
        walk()
        walk()
        jump()
        walk()
        collectPoints(10)
        jump()
        jump()
        walk()
        walk()
        collectPoints(100)
    }
}

/** Player console log functionality */
class PlayerLog(player: Player) {

    init {
        player.onJump.bind(this, "onPlayerJump")
        player.onWalk.bind(this, "onPlayerWalk")
        player.onCollectPoints.bind(this, "onPlayerCollectPoints")
    }

    fun onPlayerJump() = println("Player jumped!")
    fun onPlayerWalk() = println("Player walked.")
    fun onPlayerCollectPoints(points: Int) = println("Player collected: $points points")
}

/** Player */
class Player {

    // --- player events ---

    val onJump = Event()
    val onWalk = Event()
    val onCollectPoints = Event(Int::class.java)

    // --- player variables ---

    var x: Int = 0
    var y: Int = 0
    var points: Int = 0

    // --- player actions ---

    fun jump() {
        y += JUMP_HEIGHT
        onJump.trigger()
    }

    fun walk() {
        x += WALK_DISTANCE
        onWalk.trigger()
    }

    fun collectPoints(points: Int) {
        this.points += points
        onCollectPoints.trigger(points)
    }

    companion object {
        const val JUMP_HEIGHT = 10
        const val WALK_DISTANCE = 2
    }
}