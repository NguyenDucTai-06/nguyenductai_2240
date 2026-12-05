package com.ute.nguyenductai_2240

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
data class TheLuot(
    val maThe_2240: String,
    val hoTen_2240: String,
    val soLuot_2240: Int,
    val tenVietTat_2240: String,
    val nhomPhanLoai_2240: String
)
fun String.chuanHoaTen_2240(): String = trim()

fun String.vietTatTen_2240(): String = trim()
    .split(Regex("\\s+"))
    .filter { it.isNotEmpty() }
    .joinToString("") { it[0].uppercase() }
object QuyTacThe_2240 {
    fun taoMaThe_2240(soThuTu: Int): String = "T$soThuTu"
    fun phanLoai_2240(soLuong: Int): String = when (soLuong) {
        in 1..3 -> "Ít lượt"
        in 4..6 -> "Vừa lượt"
        in 7..9 -> "Nhiều lượt"
        else -> "Không hợp lệ"
    }
}
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}