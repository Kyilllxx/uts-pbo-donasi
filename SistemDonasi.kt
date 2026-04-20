class Donatur(val nama: String, saldoAwal: Double) {
    private var saldo: Double = saldoAwal

    fun getSaldo(): Double = saldo

    fun donasi(kampanye: KampanyeDonasi, nominal: Double) {
        when {
            nominal <= 0 ->
                println("GAGAL: Nominal donasi harus lebih dari 0!")
            nominal > saldo ->
                println("GAGAL: Saldo $nama tidak cukup! Saldo: Rp$saldo, Nominal: Rp$nominal")
            else -> {
                saldo -= nominal
                kampanye.terimaDonasi(nominal)
                println("SUKSES: $nama berhasil donasi Rp$nominal")
                println("Sisa saldo $nama: Rp$saldo")
            }
        }
    }
}

class KampanyeDonasi(val judul: String, private val targetMaksimal: Double) {
    private var saldoTerkumpul: Double = 0.0

    fun getSaldoTerkumpul(): Double = saldoTerkumpul

    fun terimaDonasi(nominal: Double) {
        if (saldoTerkumpul + nominal > targetMaksimal) {
            println("GAGAL: Donasi melebihi target kampanye!")
        } else {
            saldoTerkumpul += nominal
            println("Dana terkumpul: Rp$saldoTerkumpul / Target: Rp$targetMaksimal")
        }
    }
}

class Pengelola(val nama: String) {
    fun lihatRekap(kampanye: KampanyeDonasi) {
        println("\nREKAP KAMPANYE: ${kampanye.judul}")
        println("Dana terkumpul: Rp${kampanye.getSaldoTerkumpul()}")
    }
}

fun main() {
    val kampanye = KampanyeDonasi("Beasiswa Mahasiswa ITK", targetMaksimal = 10000000.0)
    val donatur = Donatur("Ilham", saldoAwal = 500000.0)
    val pengelola = Pengelola("Admin BEM")

    println("=== SIMULASI GAGAL ===")
    donatur.donasi(kampanye, 1000000.0)

    println("\n=== SIMULASI SUKSES ===")
    donatur.donasi(kampanye, 200000.0)

    pengelola.lihatRekap(kampanye)
}