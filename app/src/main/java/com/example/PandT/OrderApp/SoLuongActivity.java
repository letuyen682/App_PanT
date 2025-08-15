package com.example.PandT.OrderApp;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.PandT.OrderApp.DAO.GoiMonDAO;
import com.example.PandT.OrderApp.DTO.ChiTietGoiMonDTO;

public class SoLuongActivity extends AppCompatActivity implements View.OnClickListener {

    int maban, mamonan,magoimon;
    Button btnDongYThemSoLuong;
    EditText edSoLuong;
    GoiMonDAO goiMonDAO;
//
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_themsoluong);

        //nhận mã bàn từ hienthidsmonanfrag
        Intent intent = getIntent();
        maban = intent.getIntExtra("maban",0);
        mamonan = intent.getIntExtra("mamonan",0);
        Log.d("mabansoluong", maban +"," + mamonan);
//
        btnDongYThemSoLuong = findViewById(R.id.btnDongYThemSoLuong);
        edSoLuong = findViewById(R.id.edSoLuongMonAn);
//
        goiMonDAO = new GoiMonDAO(this);

        //lấy mã gọi món bàn ch thanh toán
        magoimon = (int) goiMonDAO.LayMaGoiMonTheoMaBan(maban, "false");
        //kiểm tra trong bảng goimon, món ăn đã có chưa
        boolean kiemtra = goiMonDAO.KiemTraMonAnDaTonTai(magoimon, mamonan);
        if (kiemtra) {
            int soluongcu= goiMonDAO.LaySoLuongMonAnTheoMaGoiMon(magoimon, mamonan);
            edSoLuong.setText(String.valueOf(soluongcu));

        }
//
//        Intent intent = getIntent();
//        maban = intent.getIntExtra("maban", 0);
//        mamonan = intent.getIntExtra("mamonan", 0);
//
        btnDongYThemSoLuong.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        //kiểm tra trong bảng goimon, món ăn đã có chưa
        boolean kiemtra = goiMonDAO.KiemTraMonAnDaTonTai(magoimon, mamonan);
        if (kiemtra) {
            int soluonggoi = Integer.parseInt(edSoLuong.getText().toString());
            ChiTietGoiMonDTO chiTietGoiMonDTO = new ChiTietGoiMonDTO();
            chiTietGoiMonDTO.setMaGoiMon(magoimon);
            chiTietGoiMonDTO.setMaMonAn(mamonan);
            chiTietGoiMonDTO.setSoLuong(soluonggoi);
            boolean kiemtracapnhat = goiMonDAO.CapNhatSoLuong(chiTietGoiMonDTO);
            if (kiemtracapnhat)
                Toast.makeText(this, getResources().getString(R.string.capnhatthanhcong), Toast.LENGTH_SHORT).show();
            else
                Toast.makeText(this, getResources().getString(R.string.capnhatthatbai), Toast.LENGTH_SHORT).show();
        }
        else {
            //thêm món ăn vào chi tiết gọi món
            int soluonggoi = Integer.parseInt(edSoLuong.getText().toString());
            ChiTietGoiMonDTO chiTietGoiMonDTO = new ChiTietGoiMonDTO();
            chiTietGoiMonDTO.setMaGoiMon(magoimon);
            chiTietGoiMonDTO.setMaMonAn(mamonan);
            chiTietGoiMonDTO.setSoLuong(soluonggoi);

            boolean kiemtrathem = goiMonDAO.ThemChiTietGoiMon(chiTietGoiMonDTO);
            if (kiemtrathem)
                Toast.makeText(this, getResources().getString(R.string.themthanhcong), Toast.LENGTH_SHORT).show();
            else
                Toast.makeText(this, getResources().getString(R.string.themthatbai), Toast.LENGTH_SHORT).show();
        }
        finish();

    }
//
//    @Override
//    public void onClick(View v) {
//        int magoimon = (int) goiMonDAO.LayMaGoiMonTheoMaBan(maban, "false");
//        boolean kiemtra = goiMonDAO.KiemTraMonAnDaTonTai(magoimon, mamonan);
//        if (kiemtra){
//            //tiến hành cập nhật món đã tồn tại
//            int soluongcu = goiMonDAO.LaySoLuongMonAnTheoMaGoiMon(magoimon, mamonan);
//            int soluongmoi = Integer.parseInt(edSoLuong.getText().toString());
//
//            int tongsoluong = soluongcu + soluongmoi;
//
//            ChiTietGoiMonDTO chiTietGoiMonDTO = new ChiTietGoiMonDTO();
//            chiTietGoiMonDTO.setMaGoiMon(magoimon);
//            chiTietGoiMonDTO.setMaMonAn(mamonan);
//            chiTietGoiMonDTO.setSoLuong(tongsoluong);
//
//            boolean kiemtracapnhat = goiMonDAO.CapNhatSoLuong(chiTietGoiMonDTO);
//            if (kiemtracapnhat)
//                Toast.makeText(this, getResources().getString(R.string.themthanhcong), Toast.LENGTH_SHORT).show();
//            else
//                Toast.makeText(this, getResources().getString(R.string.themthatbai), Toast.LENGTH_SHORT).show();
//        }else {
//            //thêm món ăn
//            int soluonggoi = Integer.parseInt(edSoLuong.getText().toString());
//
//            ChiTietGoiMonDTO chiTietGoiMonDTO = new ChiTietGoiMonDTO();
//            chiTietGoiMonDTO.setMaGoiMon(magoimon);
//            chiTietGoiMonDTO.setMaMonAn(mamonan);
//            chiTietGoiMonDTO.setSoLuong(soluonggoi);
//
//            boolean kiemtrathem = goiMonDAO.ThemChiTietGoiMon(chiTietGoiMonDTO);
//            if (kiemtrathem)
//                Toast.makeText(this, getResources().getString(R.string.themthanhcong), Toast.LENGTH_SHORT).show();
//            else
//                Toast.makeText(this, getResources().getString(R.string.themthatbai), Toast.LENGTH_SHORT).show();
//        }
//
//        finish();
//    }
}
