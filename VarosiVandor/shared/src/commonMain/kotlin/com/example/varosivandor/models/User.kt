package Objects

class User(val Szulido: String,
           val Vnev: String,
           val Knev:String,
           val Nickname: String,
           var Longitude: Double,
           var Lattitude: Double,
           var Lista: Array<City>,
           var Coins:Int = 0,
           var Points:Int=0) {


    fun checkDistance() {

    }

    fun changeSzulido() {

    }

    fun changeVnev() {

    }

    fun changeKnev() {

    }

    fun changeNickname() {

    }

    fun P2C(point: Int): Int {
        return point / 10;
    }

    fun Pontszámítás() {

    }
}