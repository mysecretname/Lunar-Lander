/*
 * Author: Ian McCallister
 * 
 * Collaboration statement: 
 * 
 * Casually discussed project with student Zev Thompson. Recieved guidance with Maven from 
 * Prof Jean Salac and Prefect Rachel Azan. IT Help from Tech Director Mike Tie.
 * 
 * Reflection:
 * 
 * Part 1:
 * 
 * The most challenging part of this project for me was definitely getting maven to run on 
 * my computer. With regards to writing code, learning class syntax was probably the most 
 * difficult part. Altogether, I probably spent 45 minutes coding, and 2 hours debugging. 
 * 
 * Part 2:
 * 
 * Getting multiplayer working wasn't too hard, but it did introduce a bunch of new edge cases
 * that I needed to work through, which was probably the most time-consuming aspect of the 
 * experience. Altogether, I probably spent another 90 minutes coding. 
 */

class lunarLander(
    var altitude: Int = 1000,
    var velocity: Int = 40,
    var fuel: Int = 25,
    ) {

    // burns fuel amount requested by player and adds velocity to lander
    fun burn(fuel_requested: Int){ 
        if(fuel >= fuel_requested && fuel_requested >= 0) {
            fuel -= fuel_requested
            velocity -= 4 * fuel_requested

        } else {
            println("insufficient fuel")
        }
        
    }

    // handles "acceleration" of lander due to gravity and collision with ground
    fun gravity() {
        if (status() == "landed" || status() == "crashed"){
            altitude = 0 
            velocity = 0
        } else {
            velocity += 2 
            altitude -= velocity
        }
    }

    // returns current status of the lander
    fun status(): String {    
        return when {
            altitude > 0 ->  "inflight"
            altitude <= 0 && velocity >= 5 ->  "crashed"
            else ->  "landed"

        }
    }
} 

fun main() {
    
    println("Number of players:")
    val numPlayers: Int = readln().toInt()

    val lander1 = lunarLander()
    val lander2 = lunarLander()

    val spacer: String = "\n".repeat(5)

    println("Welcome to Lunar Lander!")

    // checks whether game is 1 or 2 player, then runs game version for either case 
    when (numPlayers) {
        1 -> {
            while(lander1.status() != "crashed" && lander1.status() != "landed") {
            
                println("------------- \n  alt: ${lander1.altitude} \n  vel: ${lander1.velocity} \n fuel: ${lander1.fuel} \n-------------")
                print("burn: ")
                var burnAmount = readln().toInt()
                lander1.burn(burnAmount)
                lander1.gravity()
                print(spacer)
            }
            println("you ${lander1.status()}!")
        }
        2 -> {
            while(!((lander1.status() == "crashed" || lander2.status() == "crashed") || (lander1.status() == "landed" && lander2.status() == "landed"))) {

                println("Lander 1 Status \n ------------- \n  alt: ${lander1.altitude} \n  vel: ${lander1.velocity} \n fuel: ${lander1.fuel} \n-------------")
                print("burn: ")
                var burnAmount = readln().toInt()
                lander1.burn(burnAmount)
                lander1.gravity()
                print(spacer)

                println("Lander 2 Status \n ------------- \n  alt: ${lander2.altitude} \n  vel: ${lander2.velocity} \n fuel: ${lander2.fuel} \n-------------")
                print("burn: ")
                burnAmount = readln().toInt()
                lander2.burn(burnAmount)
                lander2.gravity()
                print(spacer)
            }
            println("\nlander 1 status: ${lander1.status()}! \nlander 2 status: ${lander2.status()}!")
        }
        else -> {
            println("Invalid player number")
        }
    }  
}
