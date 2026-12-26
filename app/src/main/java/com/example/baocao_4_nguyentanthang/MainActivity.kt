package com.example.baocao_4_nguyentanthang

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.baocao_4_nguyentanthang.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var trangThai = "Con"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSV01.setOnClickListener { moManHinh("KiemTraTinActivity") }
        binding.btnSV02.setOnClickListener { moManHinh("TimKiemActivity") }

        binding.btnCon.setOnClickListener { capNhatTrangThai("Con") }
        binding.btnDaTraoDoi.setOnClickListener { capNhatTrangThai("Da trao doi") }
        binding.btnDaChoTang.setOnClickListener { capNhatTrangThai("Da cho tang") }
    }

    private fun capNhatTrangThai(moi: String) {
        trangThai = moi
        binding.tvMonDo.text = "Mon do: Chuot Logitech M185\nTrang thai: $trangThai"
        Toast.makeText(this, "Da cap nhat: $trangThai", Toast.LENGTH_SHORT).show()
    }

    private fun moManHinh(tenClass: String) {
        try {
            startActivity(Intent().setClassName(this, "$packageName.$tenClass"))
        } catch (_: Exception) {
            Toast.makeText(this, "Se mo $tenClass sau khi gop exam-integration", Toast.LENGTH_SHORT).show()
        }
    }
}
