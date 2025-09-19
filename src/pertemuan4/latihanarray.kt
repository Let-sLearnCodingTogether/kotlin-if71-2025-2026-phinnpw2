package pertemuan4

fun main() {
    val hari  : Array<String> = arrayOf("Senin", "Selasa", "Rabu" , "Kamis", "Jumat", "Sabtu", "Minggu")

    println("Jumlah Hari : ${hari.size}")
    println("Hari Pertama : ${hari[0]}")
    println("Hari Terakhir : ${hari[6]}")
    hari.set(4, "Jum'at")
    println("${hari[4]} Barokah")
}