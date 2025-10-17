package pertemuan11

data class Player (val nama : String) {

        var health: Int = 100
        var level : Int = 1

        fun takeDamage(damage: Int) {
            health = (health - damage).coerceAtLeast(0)
        }

        fun levelUp() {
            level++
            health = 100
        }

        fun showStatus() {
            println("Nama: $nama, Level: $level, Health: $health")
        }
    }

    fun main() {

        val player = Player("Malvin")
        player.showStatus()
        player.takeDamage(30)
        player.showStatus()
        player.levelUp()
        player.showStatus()
    }



