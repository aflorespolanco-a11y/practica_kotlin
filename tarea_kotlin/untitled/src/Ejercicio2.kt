fun celsiusAFahrenheit(c: Double): Double = (c * 9/5) + 32

fun fahrenheitACelsius(f: Double): Double = (f -32) * 9/5

fun celsiusAKelvin(c: Double): Double = c + 273.15

fun convertir(valor : Double, desde: String, hasta: String ): Double {
    return when {
        desde.equals("C",true) && hasta.equals("F", true) -> celsiusAFahrenheit(valor)
        desde.equals("F", true) && hasta.equals("C", true) -> fahrenheitACelsius(valor)
        desde.equals("C", true) && hasta.equals("K", true) -> celsiusAKelvin(valor)
        desde.equals("C", true) && hasta.equals("C", true) -> valor
        desde.equals("F", true) && hasta.equals("F", true) -> valor
        desde.equals("K", true) && hasta.equals("K", true) -> valor
        else -> throw IllegalArgumentException("Conversión no soportada")
    }
}
fun main(){
    println("100°C -> ${convertir(100.0, "C", "F")}°F")
    println("0°C -> ${convertir(0.0, "C", "K")}K")
    println("32°F -> ${convertir(32.0, "F", "C")}°C")
}