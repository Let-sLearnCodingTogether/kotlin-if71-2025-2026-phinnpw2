package pertemuan4

fun main () {
    val finalExam = 'A'

    when(finalExam) {
        'A' -> println("Lulus")
        'B' -> println("Lulus juga")
        'C' -> println("Ya bisa lulus")
        else -> println("Tidak lulus")
    }

    when {
        finalExam == 'A' || finalExam == 'B' -> println("lulus")
        finalExam == 'C' -> println("Ya bisa lulus")
        else -> println("Tidak Lulus")
    }

    var grade = 88

    when {
        grade > 80 -> grade = 90
    }
}

