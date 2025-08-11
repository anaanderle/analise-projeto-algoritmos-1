import kotlin.random.Random

fun main() {
    var array: Array<Int>? = null
    var option = 0

    do {
        println("Escolha uma opção:")
        println("1. Criar um array de 1000 números aleatórios entre 0 e 1500")
        println("2. Ordenar o array")
        println("3. Verificar números primos")
        println("Outro para sair")
        readLine()?.toIntOrNull()?.let { option = it }

        when (option) {
            1 -> {
                array = createArray()
                println("Array criado com sucesso!")
                println(array.joinToString())
            }

            2 -> {
                if (array == null) {
                    println("Array ainda não criado.")
                } else {
                    array = orderArray(array)
                    println("Array ordenado com sucesso!")
                    println(array.joinToString())
                }
            }

            3 -> {
                if (array == null) {
                    println("Array ainda não criado.")
                } else {
                    val primeNumbers = getPrimeNumbers(array)
                    if (primeNumbers.isEmpty()) {
                        println("Nenhum número primo encontrado no array.")
                    } else {
                        println("Números primos encontrados:")
                        println(primeNumbers.joinToString())
                    }
                }
            }

            else -> {
                println("Saindo do programa.")
            }
        }
    } while (option in 1..3)
}

fun createArray(): Array<Int> {
    return Array(1000) { Random.nextInt(0, 1501) }
}

fun orderArray(array: Array<Int>): Array<Int> {
    return array.sortedArray()
}

fun Int.isPrime(): Boolean {
    val finalNumber = (this / 2) + 1

    if (finalNumber < 2) return false

    for (i in 2 until finalNumber) {
        if (this % i == 0) return false
    }

    return true
}

fun getPrimeNumbers(array: Array<Int>): Array<Int> {
    return array.filter { it.isPrime() }.toTypedArray()
}