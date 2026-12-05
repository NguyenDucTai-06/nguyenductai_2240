package com.ute.nguyenductai_2240

import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.appcompat.app.*
import androidx.recyclerview.widget.*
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
class TheLuotAdapter(
    private val ds: List<TheLuot>,
    private val onClick: (String) -> Unit
) : RecyclerView.Adapter<TheLuotAdapter.VH>() {

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val t1: TextView = v.findViewById(android.R.id.text1)
        val t2: TextView = v.findViewById(android.R.id.text2)
    }
    override fun onCreateViewHolder(p: ViewGroup, t: Int) =
        VH(LayoutInflater.from(p.context).inflate(android.R.layout.simple_list_item_2, p, false))

    override fun getItemCount() = ds.size

    override fun onBindViewHolder(h: VH, pos: Int) {
        val x = ds[pos]
        h.t1.text = "${x.maThe_2240} · ${x.hoTen_2240} · ${x.soLuot_2240} lượt"
        h.t2.text = "Viết tắt: ${x.tenVietTat_2240} | Nhóm: ${x.nhomPhanLoai_2240}"
        h.itemView.setOnClickListener { onClick(x.maThe_2240) }
    }
}
class MainActivity : AppCompatActivity() {
    private val edtMaQuay by lazy { findViewById<EditText>(R.id.edtMaQuay) }
    private val edtHoTen by lazy { findViewById<EditText>(R.id.edtHoTen) }
    private val edtSoLuot by lazy { findViewById<EditText>(R.id.edtSoLuot) }
    private val txtChon by lazy { findViewById<TextView>(R.id.txtDangChon) }
    private val ds = mutableListOf<TheLuot>()
    private lateinit var adapter: TheLuotAdapter
    private var dem = 0
    private var maChon: String? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        edtMaQuay.hint = "Mã quay"

        adapter = TheLuotAdapter(ds) { ma ->
            val t = ds.find { it.maThe_2240 == ma } ?: return@TheLuotAdapter
            maChon = t.maThe_2240
            txtChon.text = "Đang chọn: ${t.maThe_2240} - ${t.hoTen_2240} (${t.soLuot_2240} lượt)"
            AlertDialog.Builder(this)
                .setTitle("Chi tiết thẻ lượt")
                .setMessage(
                    "Mã thẻ: ${t.maThe_2240}\n" +
                            "Họ tên: ${t.hoTen_2240}\n" +
                            "Lượt gốc: ${t.soLuot_2240}\n" +
                            "Tên viết tắt: ${t.tenVietTat_2240}\n" +
                            "Nhóm phân loại: ${t.nhomPhanLoai_2240}"
                )
                .setPositiveButton("Đóng", null)
                .show()
        }
        findViewById<RecyclerView>(R.id.rvThe).apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = this@MainActivity.adapter
        }
        findViewById<Button>(R.id.btnThem).setOnClickListener { themThe_2240() }
    }
    fun themThe_2240() {
        val ten = edtHoTen.text.toString().chuanHoaTen_2240()
        val luot = edtSoLuot.text.toString().trim().toIntOrNull() ?: return
        val item = TheLuot(
            maThe_2240 = QuyTacThe_2240.taoMaThe_2240(++dem),
            hoTen_2240 = ten,
            soLuot_2240 = luot,
            tenVietTat_2240 = ten.vietTatTen_2240(),
            nhomPhanLoai_2240 = QuyTacThe_2240.phanLoai_2240(luot)
        )
        ds.add(item)
        adapter.notifyItemInserted(ds.lastIndex)

        edtHoTen.setText("")
        edtSoLuot.setText("")
    }
    fun themThe_2240() {
        edtHoTen.error = null
        edtSoLuot.error = null

        val ten = edtHoTen.text.toString().chuanHoaTen_2240()
        val luot = edtSoLuot.text.toString().trim().toIntOrNull()
        val okTen = ten.length in 2..40
        val okLuot = luot != null && luot in 1..9
        if (!okTen || !okLuot) {
            if (!okTen) edtHoTen.error = "Họ tên phải dài 2-40 ký tự"
            if (!okLuot) edtSoLuot.error = "Lượt gốc phải là số nguyên 1-9"
            return
        }
        val item = TheLuot(
            maThe_2240 = QuyTacThe_2240.taoMaThe_2240(++dem),
            hoTen_2240 = ten,
            soLuot_2240 = luot!!,
            tenVietTat_2240 = ten.vietTatTen_2240(),
            nhomPhanLoai_2240 = QuyTacThe_2240.phanLoai_2240(luot)
        )
        ds.add(item)
        adapter.notifyItemInserted(ds.lastIndex)
        edtHoTen.setText("")
        edtSoLuot.setText("")
        edtHoTen.error = null
        edtSoLuot.error = null
    }

}