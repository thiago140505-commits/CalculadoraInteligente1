fun main() {

    println("Digite a expressão (ex: (5+2)*3):")
    val input = readLine()?.replace(" ", "") ?: return

    if (input.length < 9) {
        println("Expressão muito curta")
        return
    }

    val tokens = tokenize(input)
    val resultado = resolver(tokens)

    println("Resultado: $resultado")
}

fun tokenize(input: String): MutableList<String> {
    val tokens = mutableListOf<String>()
    var numeroAtual = ""

    for (c in input) {
        when {
            c.isDigit() -> numeroAtual += c

            c in listOf('+', '-', '*', '/', '(', ')') -> {
                if (numeroAtual.isNotEmpty()) {
                    tokens.add(numeroAtual)
                    numeroAtual = ""
                }
                tokens.add(c.toString())
            }

            else -> {
                println("Caractere inválido: $c")
                return mutableListOf()
            }
        }
    }

    if (numeroAtual.isNotEmpty()) {
        tokens.add(numeroAtual)
    }

    return tokens
}

fun encontrarFecha(tokens: List<String>, inicio: Int): Int {
    for (i in inicio until tokens.size) {
        if (tokens[i] == ")") {
            return i
        }
    }
    return -1
}

fun resolver(tokens: MutableList<String>): Double {
    if (tokens.isEmpty()) return 0.0

    while (tokens.contains("(")) {
        val abre = tokens.lastIndexOf("(")
        val fecha = encontrarFecha(tokens, abre)

        if (fecha == -1) {
            println("Erro: parênteses inválidos")
            return 0.0
        }

        val subLista = tokens.subList(abre + 1, fecha).toMutableList()
        val resultado = resolverSemParenteses(subLista)

        for (i in fecha downTo abre) {
            tokens.removeAt(i)
        }

        tokens.add(abre, resultado.toString())
    }

    return resolverSemParenteses(tokens)
}

fun resolverSemParenteses(tokens: MutableList<String>): Double {

    // * e /
    var i = 0
    while (i < tokens.size) {
        if (tokens[i] == "*" || tokens[i] == "/") {
            val num1 = tokens[i - 1].toDouble()
            val num2 = tokens[i + 1].toDouble()

            val resultado = if (tokens[i] == "*") {
                num1 * num2
            } else {
                if (num2 == 0.0) {
                    println("Erro: divisão por zero")
                    return 0.0
                }
                num1 / num2
            }

            tokens[i - 1] = resultado.toString()
            tokens.removeAt(i)
            tokens.removeAt(i)

            i--
        } else {
            i++
        }
    }

    // + e -
    i = 0
    while (i < tokens.size) {
        if (tokens[i] == "+" || tokens[i] == "-") {
            val num1 = tokens[i - 1].toDouble()
            val num2 = tokens[i + 1].toDouble()

            val resultado = if (tokens[i] == "+") {
                num1 + num2
            } else {
                num1 - num2
            }

            tokens[i - 1] = resultado.toString()
            tokens.removeAt(i)
            tokens.removeAt(i)

            i--
        } else {
            i++
        }
    }

    return tokens[0].toDouble()
}