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
 * The most challenging part of this project for me was definitely getting maven to run on 
 * my computer. With regards to writing code, learning class syntax was probably the most 
 * difficult part. Altogether, I probably spent 45 minutes coding, and 2 hours debugging. 
 */

class LunarLander(
    var altitude: Int = 1000,
    var velocity: Int = 40,
    var fuel: Int = 25,
    ) {

    fun burn(fuel_requested: Int){ 
        if(fuel >= fuel_requested) {
            fuel -= fuel_requested
            velocity -= 4 * fuel_requested

        } else {
            println("out of fuel")
        }

        velocity += 2 
        altitude -= velocity
    }

    fun status(): String {    
        return when {
            altitude > 0 ->  "inflight"
            altitude <= 0 && velocity >= 5 ->  "crashed"
            else ->  "landed"

        }
    }
}

fun main() {
    val lander1 = LunarLander(1000, 40, 25)
    println("Welcome to Lunar Lander!")

    while(lander1.status() != "crashed" && lander1.status() != "landed") {
        println("------------- \n  alt: ${lander1.altitude} \n  vel: ${lander1.velocity} \n fuel: ${lander1.fuel} \n-------------")
        print("burn: ")
        val burnAmount = readln().toInt()
        lander1.burn(burnAmount)
        
    }

    println("you ${lander1.status()}!")

}
