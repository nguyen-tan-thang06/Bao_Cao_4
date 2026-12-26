package com.example.baocao_4_nguyentanthang

import android.os.Bundle
import android.os.PersistableBundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.ListAdapter
import com.example.baocao_4_nguyentanthang.databinding.ActivityMainBinding

class TimKiemActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTimKiemBinding
    private var dsGoc = listOf(
        "Giao trinh 1 | Danh muc: Sach",
        "May tinh | Danh muc: Dientu",
        "chuot logitech | Danh muc: Dientu",
        "Den hoc chong can | Danh muc: KTX"
    )
    private val dsHienThi = mutableListOf<Sring>()
    private lateinit var adapter: ArrayAdapter<String>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTimKiemBinding.inflate(layoutInflater)
        setcontentview(binding.root)

        dsHienThi.addAll(dsGoc)
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, dsHienThi)
        binding.lvKetQua.adapter = adapter
        binding.tvDem.text = "Tim thay ${dsHienThi.size} ket qua"
        binding.btnTim.setonClickListener {
            val key = binding.edtTuKhoa.text.toString().trim().lowercase()
            dsHienThi.clear()
            dsHienThi.addAll(
                if(key.isEmpty()) dsGoc else
                    dsGoc.filter { it.lowercase().contains(key) })
            adapter.notifyDataSetChanged()
            binding.tvDem.text = "Tim thay ${dsHienThi.size} ket qua"
        }

    }

}