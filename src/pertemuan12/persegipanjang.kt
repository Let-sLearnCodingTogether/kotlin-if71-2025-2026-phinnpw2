package pertemuan12

class LuasPersegiPanjang(val panjang : Double, val lebar : Double) {
    val luasPersegiPanjang : Double
        get() = panjang * lebar
}

class hitungIpk(val IpkAwal : Double) {
    var ipkAkhir: Double = IpkAwal
        set(value) {
            field = if (value < 0.0) {
                0.0
            } else if (value > 4.0) {
                4.0
            } else {
                value
            }
        }
}

fun main() {
    val persegiPanjang = LuasPersegiPanjang(
        panjang = 100.0,
        lebar = 100000.0
    )
    println(persegiPanjang.luasPersegiPanjang)

    val hitungIpkMahasiswa = hitungIpk(3.0)
//    hitungIpkMahasiswa.ipkAkhir = -0.5
    println(hitungIpkMahasiswa.ipkAkhir)
}
