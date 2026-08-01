package org.example

import java.text.NumberFormat
import java.util.Locale

//Escreva um programa que calcule a área de um retângulo de base 10 e lado 5.
fun exercicio1() {
    val base = 10
    val lado = 5
    val area = base * lado

    println("A área de um retângulo de base ${base} e lado ${lado} é: ${area}")
}

//Escreva um programa que tenha a capacidade de:
//- Armazenar seu nome completo
//- Armazenar o número que você calça
//- Armazenar a população do Brasil (212.500.000)
fun exercicio2(){
    var nome_completo : String
    var numero_calcado : Int
    val populacao_do_brasil = 212500000
    val populacao_formatada = NumberFormat.getNumberInstance(Locale("pt", "BR")).format(populacao_do_brasil)


    print("Nome completo: ")
    nome_completo = readln()

    print("\n")
    print("numero calcado: ")
    numero_calcado = readln().toInt()

    println("Seu nome é ${nome_completo}.\nVocê calça número ${numero_calcado}.\nA população do Brasil é: ${populacao_formatada}")

}
//Escreva um programa que seja capaz de realizar as operações aritmeticas básicas, explicadas abaixo:
//• Soma de dois números
//• O valor da divisão de dois números
//• O valor do resto da divisão de dois números
//• O valor de incrementar e decrementar uma variável (pré e pós incremento, pré e pós decremento)
fun exercicio3(){

    var valorPrimeiro : Float
    val valorSegundo : Float

    print("Primeiro valor: ")
    valorPrimeiro = readln().toFloat()

    print("\nSegundo valor: ")
    valorSegundo = readln().toFloat()

    //soma
    println("Soma: ${valorPrimeiro + valorSegundo}")

    //divisão
    println("Divisão: ${valorPrimeiro / valorSegundo}")

    //resto da divisão
    println("Resto da divisão: ${valorPrimeiro % valorSegundo}")

    //incrementos e decrementos
    println("pré incremento: ${++valorPrimeiro}")
    println("pós incremento: ${valorPrimeiro++}")
    println("pré decremento: ${--valorPrimeiro}")
    println("pós decremento: ${valorPrimeiro--}")


}

fun main() {
    exercicio3()
}