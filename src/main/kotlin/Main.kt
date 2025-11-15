import kotlin.random.Random

fun main() {
    while (true) {
        print("Выберите задачу (1 - Камень/Ножницы/Бумага, 2 - Шифр Порты, 0 - выход): ")
        when (readln().toIntOrNull()) {
            0 -> {
                println("Программа завершена")
                break
            }
            1 -> playRPS()
            2 -> portCipher()
            else -> println("Неверный выбор")
        }
    }
}

// ---------- ЗАДАЧА 1 ----------
fun playRPS() {
    val choices = mapOf(1 to "Камень", 2 to "Ножницы", 3 to "Бумага")
    val comp = (1..3).random()

    println("Компьютер: ${choices[comp]}")
    print("Твой выбор (1=Камень 2=Ножницы 3=Бумага): ")

    val player = readln().toIntOrNull()
    if (player == null || player !in 1..3) {
        println("Неверный ввод")
        return
    }

    println("Игрок: ${choices[player]}")
    if (player == comp) {
        println("Ничья")
        return
    }

    val playerWins = (player == 1 && comp == 2) ||
            (player == 2 && comp == 3) ||
            (player == 3 && comp == 1)

    if (playerWins) println("Игрок выигрывает")
    else println("Компьютер выигрывает")
}

// ---------- ЗАДАЧА 2 ----------
fun portCipher() {
    val alphabet = listOf(
        'А','Б','В','Г','Д','Е','Ж','З','И',
        'К','Л','М','Н','О','П','Р','С','Т','У',
        'Ф','Х','Ц','Ч','Ш','Щ','Ъ','Ы','Ь','Э','Ю','Я'
    )

    val message = askMessage()
    val filler = askFiller()
    val prepared = prepare(message, filler)

    val mode = askMode()
    val table = if (mode == 1) createStandardTable(alphabet)
    else createRandomTable(alphabet)

    val pairs = prepared.chunked(2)
    val encrypted = pairs.map { encrypt(it, table) }

    println("\nИсходные пары:")
    println(pairs.joinToString(" "))

    println("\nЗашифрованное сообщение:")
    println(encrypted.joinToString(" "))

    println("\nТаблица шифрования:")
    printTable(table, alphabet)
}
fun askMessage(): String {
    print("Введите сообщение (буквы без пробелов): ")
    return readln()
        .uppercase()
        .replace(" ", "")
        .replace('Ё','Е')
        .replace('Й','И')
}
fun askFiller(): Char {
    print("Введите вспомогательный символ: ")
    val ch = readln().uppercase().first()
    return if (ch == 'Ё') 'Е' else if (ch == 'Й') 'И' else ch
}
fun askMode(): Int {
    print("Использовать типовую таблицу (1) или случайную (2): ")
    return readln().toIntOrNull() ?: 1
}

fun prepare(text: String, filler: Char): String {
    return if (text.length % 2 == 0) text else text + filler
}

fun createStandardTable(alphabet: List<Char>): Map<Pair<Char,Char>, String> {
    val map = mutableMapOf<Pair<Char,Char>, String>()
    var num = 1
    for (row in alphabet) {
        for (col in alphabet) {
            map[row to col] = num.toString().padStart(3, '0')
            num++
        }
    }
    return map
}
fun createRandomTable(alphabet: List<Char>): Map<Pair<Char,Char>, String> {
    val map = mutableMapOf<Pair<Char,Char>, String>()
    val nums = (1..(alphabet.size * alphabet.size))
        .map { it.toString().padStart(3, '0') }
        .shuffled()

    var index = 0
    for (row in alphabet) {
        for (col in alphabet) {
            map[row to col] = nums[index++]
        }
    }
    return map
}
fun encrypt(pair: String, table: Map<Pair<Char,Char>, String>): String {
    return table[pair[0] to pair[1]] ?: "???"
}
fun printTable(table: Map<Pair<Char,Char>, String>, alphabet: List<Char>) {
    for (row in alphabet) {
        for (col in alphabet) {
            print("${table[row to col]} ")
        }
        println()
    }
}
