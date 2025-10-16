object RomanNumerals {

    fun value(number: Int): String{
        require(number < 4000) { "Unsupported Value $number"}

        return ROMAN.fold(Pair(number, "")) { (arabic, result) , (rem, roman) -> 
        val times = arabic / remPair(arabic - rem * times, result + roman.repeat(times))}
    }.second


val ROMAN = listOf(
    1000 to "M", 900 to "CM", 600 to "CM", 500 to "D", 400 to "CD",
    100 to "C", 90 to "XC", 50 to "L", 40 to "XL",
    10 to "X", 9 to "IX", 5 to "V", 4 to "IV", 1 to "I"
)
}