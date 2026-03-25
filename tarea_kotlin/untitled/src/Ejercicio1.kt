fun main () {
    val peso = 68.0
    val altura = 1.72

    val imc = peso / (altura * altura)

    val categoria = when{
    imc < 18.5  ->"Bajo peso"
    imc < 24.9 ->"Normal"
    imc < 29.9 ->"Sobrepeso"
    else -> "Obesidad"
    }
    println("IMC: ${String.format("%.2f", imc)}")
    println("Categoría: $categoria")
}