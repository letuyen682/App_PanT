package com.example.PandT.OrderApp;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.icu.util.Calendar;
import android.os.Bundle;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.PandT.OrderApp.DAO.NhanVienDAO;
import com.example.PandT.OrderApp.DAO.QuyenDAO;
import com.example.PandT.OrderApp.DTO.NhanVienDTO;
import com.example.PandT.OrderApp.DTO.QuyenDTO;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

public class DangKyActivity extends AppCompatActivity implements View.OnClickListener{

    EditText edTenDangNhapDK, edMatKhauDK, edNgaySinhDK, edCMNDDK, edSDT, edNhapLaiMatKhauDK;
    Button btnDongYDK, btnThoatDK;
    CheckBox chkHienMatKhau;
    private boolean isPasswordVisible = false;
    RadioGroup rgGioiTinh;
    RadioButton rdNam,rdNu;
    TextView txtTieuDeDangKy;
    String sGioiTinh;
    Spinner spinQuyen;
    NhanVienDAO nhanVienDAO;
    QuyenDAO quyenDAO;
    int manv = 0;
    int landautien = 0;
    List<QuyenDTO> quyenDTOList;
    List<String> dataAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_dangky);

        edTenDangNhapDK = (EditText) findViewById(R.id.edTenDangNhapDK);
        edMatKhauDK = (EditText) findViewById(R.id.edMatKhauDK);
        edNhapLaiMatKhauDK = (EditText) findViewById(R.id.edNhapLaiMatKhauDN);
        edNgaySinhDK = (EditText) findViewById(R.id.edNgaySinhDK);
        txtTieuDeDangKy = (TextView) findViewById(R.id.txtTieuDeDangKy);
        rdNam = (RadioButton) findViewById(R.id.rdNam);
        rdNu = (RadioButton) findViewById(R.id.rdNu);
        edCMNDDK = (EditText) findViewById(R.id.edCMNDDK);
        btnDongYDK = (Button) findViewById(R.id.btnDongYDK);
        btnThoatDK = (Button) findViewById(R.id.btnThoatDK);
        rgGioiTinh = (RadioGroup) findViewById(R.id.rgGioiTinhDK);
        spinQuyen = (Spinner) findViewById(R.id.spinQuyen);

        btnDongYDK.setOnClickListener(this);
        btnThoatDK.setOnClickListener(this);
        edNgaySinhDK.setOnClickListener(this);
        edSDT = findViewById(R.id.edSDT);
        chkHienMatKhau = findViewById(R.id.chkHienMatKhau);
        chkHienMatKhau.setOnCheckedChangeListener((buttonView, isChecked) -> {
            togglePasswordVisibility();
        });

        nhanVienDAO = new NhanVienDAO(this);
        quyenDAO = new QuyenDAO(this);
//        quyenDAO.ThemQuyen("quản lý");
//        quyenDAO.ThemQuyen("nhân viên");

        quyenDTOList = quyenDAO.LayDanhSachQuyen();
        dataAdapter = new ArrayList<String>();

        for (int i=0; i<quyenDTOList.size();i++){
            String tenquyen = quyenDTOList.get(i).getTenQuyen();
            dataAdapter.add(tenquyen);
        }



        manv = getIntent().getIntExtra("manv",0); landautien = getIntent().getIntExtra("landautien",0);

        if(landautien == 0){
//            quyenDAO.ThemQuyen("quản lý");
//            quyenDAO.ThemQuyen("nhân viên");

            ArrayAdapter<String> adapter = new ArrayAdapter<String>(this,android.R.layout.simple_list_item_1,dataAdapter);
            spinQuyen.setAdapter(adapter);
            adapter.notifyDataSetChanged();
        }else{
            spinQuyen.setVisibility(View.GONE);
        }


        if(manv != 0){
            txtTieuDeDangKy.setText(getResources().getString(R.string.capnhatnhanvien));
            NhanVienDTO nhanVienDTO = nhanVienDAO.LayDanhSachNhanVienTheoMa(manv);
            int maQuyen = nhanVienDTO.getMAQUYEN();
            // Tìm vị trí của quyền trong danh sách quyền
            int vitri = -1;
            for (int i = 0; i < quyenDTOList.size(); i++) {
                if (quyenDTOList.get(i).getMaQuyen() == maQuyen) {
                    vitri = i;
                    break;
                }
            }
            // Nếu tìm thấy quyền, chọn quyền tương ứng trong Spinner
            if (vitri != -1) {
                spinQuyen.setSelection(vitri);
            }

            edTenDangNhapDK.setText(nhanVienDTO.getTENDANGNHAP());
            edMatKhauDK.setText(nhanVienDTO.getMATKHAU());
            edNgaySinhDK.setText(nhanVienDTO.getNGAYSINH());
            edCMNDDK.setText(String.valueOf(nhanVienDTO.getCMND()));
            edSDT.setText(String.valueOf(nhanVienDTO.getSDT()));


            String gioitinh = nhanVienDTO.getGIOITINH();
            if(gioitinh.equals("Nam")){
                rdNam.setChecked(true);
            }else{
                rdNu.setChecked(true);
            }

            edNgaySinhDK.setText(nhanVienDTO.getNGAYSINH());
            edCMNDDK.setText(String.valueOf(nhanVienDTO.getCMND()));
        }

    }

    private void DongYThemNhanVien(){
        String sTenDangNhap = edTenDangNhapDK.getText().toString();
        String sMatKhau = edMatKhauDK.getText().toString();
        String sMatKhauNL = edNhapLaiMatKhauDK.getText().toString();
        switch (rgGioiTinh.getCheckedRadioButtonId()){
            case R.id.rdNam:
                sGioiTinh = "Nam";
                break;

            case R.id.rdNu:
                sGioiTinh = "Nữ";
                break;
        }
        String sNgaySinh = edNgaySinhDK.getText().toString();
        String sCMND = edCMNDDK.getText().toString();
        String sSDT = edSDT.getText().toString();


        if(sTenDangNhap == null || sTenDangNhap.equals(""))
            Toast.makeText(DangKyActivity.this, getResources().getString(R.string.loitendangnhap), Toast.LENGTH_SHORT).show();

        else if(sMatKhau==null || sMatKhau.equals(""))
            Toast.makeText(DangKyActivity.this, getResources().getString(R.string.loinhapmatkhau), Toast.LENGTH_SHORT).show();
        else if(!sMatKhau.equals(sMatKhauNL)) {
            Toast.makeText(DangKyActivity.this, getResources().getString(R.string.matkhaukhongtrung), Toast.LENGTH_SHORT).show();
        }
        else if (nhanVienDAO.KiemTraNhanVienByCMND(sCMND)) {
            Toast.makeText(DangKyActivity.this, "Số CMND đã tồn tại", Toast.LENGTH_SHORT).show();
        }
        else if (nhanVienDAO.KiemTraNhanVienBySDT(sSDT)) {
            Toast.makeText(DangKyActivity.this, "Số điện thoại đã tồn tại", Toast.LENGTH_SHORT).show();
        }
        // Kiểm tra số CMND hoặc CCCD
        else if (!isValidCMND(sCMND)) {
            Toast.makeText(DangKyActivity.this, "Số CMND hoặc CCCD không đúng định dạng!", Toast.LENGTH_SHORT).show();
            return;
        }
        // Kiểm tra xem số điện thoại có đúng định dạng không
        else if (!isValidPhoneNumber(sSDT)) {
            Toast.makeText(DangKyActivity.this, "Số điện thoại không đúng định dạng!", Toast.LENGTH_SHORT).show();
            return;
        }else{
            NhanVienDTO nhanVienDTO = new NhanVienDTO();
            nhanVienDTO.setTENDANGNHAP(sTenDangNhap);
            nhanVienDTO.setMATKHAU(sMatKhau);
            nhanVienDTO.setCMND(String.valueOf(sCMND));
            nhanVienDTO.setNGAYSINH(sNgaySinh);
            nhanVienDTO.setGIOITINH(sGioiTinh);
            nhanVienDTO.setSDT(sSDT);
            if(landautien != 0){
                //gán mặc định quyền nhân viên là admin
                nhanVienDTO.setMAQUYEN(1);
            }else{
                //gán quyền bằng quyền mà admin chọn khi tạo nhân viên
                int vitri = spinQuyen.getSelectedItemPosition();
                int maquyen = quyenDTOList.get(vitri).getMaQuyen();
                nhanVienDTO.setMAQUYEN(maquyen);
            }

            long kiemtra = nhanVienDAO.ThemNV(nhanVienDTO);
            if(kiemtra != 0){
                Toast.makeText(DangKyActivity.this,getResources().getString(R.string.themthanhcong), Toast.LENGTH_SHORT).show();
                finish();
            }else{
                Toast.makeText(DangKyActivity.this,getResources().getString(R.string.themthatbai), Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void SuaNhanVien(){
        String sTenDangNhap = edTenDangNhapDK.getText().toString();
        String sMatKhau = edMatKhauDK.getText().toString();
        String sNgaySinh = edNgaySinhDK.getText().toString();
        String sCMND = edCMNDDK.getText().toString();
        String sSDT = edSDT.getText().toString();
        switch (rgGioiTinh.getCheckedRadioButtonId()){
            case R.id.rdNam:
                sGioiTinh = "Nam";
                break;

            case R.id.rdNu:
                sGioiTinh = "Nữ";
                break;
        }

        NhanVienDTO nhanVienDTO = new NhanVienDTO();
        nhanVienDTO.setMANV(manv);
        nhanVienDTO.setTENDANGNHAP(sTenDangNhap);
        nhanVienDTO.setMATKHAU(sMatKhau);
        nhanVienDTO.setCMND(String.valueOf(sCMND));
        nhanVienDTO.setNGAYSINH(sNgaySinh);
        nhanVienDTO.setGIOITINH(sGioiTinh);
        nhanVienDTO.setSDT(sSDT);
        //gán quyền bằng quyền mà admin chọn khi tạo nhân viên
        int vitri = spinQuyen.getSelectedItemPosition();
        int maquyen = quyenDTOList.get(vitri).getMaQuyen();
        nhanVienDTO.setMAQUYEN(maquyen);


        boolean kiemtra = nhanVienDAO.SuaNV(nhanVienDTO);
        if(kiemtra){
            Toast.makeText(DangKyActivity.this,getResources().getString(R.string.suathanhcong),Toast.LENGTH_SHORT).show();
        }else{
            Toast.makeText(DangKyActivity.this,getResources().getString(R.string.loi),Toast.LENGTH_SHORT).show();
        }

    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        switch (id){
            case R.id.edNgaySinhDK:
                ChooseDay();
                break;
            case R.id.chkHienMatKhau:
                togglePasswordVisibility();
                break;
            case R.id.btnDongYDK:
                if(manv != 0){
                    // Thực hiện code sữa nhân viên
                    SuaNhanVien();
                }else{
                    // Thực hiện thêm mới nhân viên
                    DongYThemNhanVien();
                }


                ;break;

            case R.id.btnThoatDK:
                finish();break;
        }
    }

    //kiểm tra cmnd
    private boolean isValidCMND(String CMND) {
        int length = CMND.length();
        if (length != 9 && length != 12) {
            return false;
        }
        String pattern = "\\d+";
        if (!CMND.matches(pattern)) {
            return false;
        }
        return true;
    }

    // Phương thức kiểm tra số điện thoại
    private boolean isValidPhoneNumber(String phoneNumber) {
        // Chuyển đổi số điện thoại thành chuỗi để kiểm tra độ dài
        String phoneNumberString = String.valueOf(phoneNumber);
        // Kiểm tra độ dài số điện thoại
        if (phoneNumberString.length() != 10) {
            return false;
        }
        // Kiểm tra mẫu số của số điện thoại
        String prefix = phoneNumberString.substring(0, 2);
        List<String> validPrefixes = Arrays.asList("03", "04", "05", "06", "07", "08", "09");
        if (!validPrefixes.contains(prefix)) {
            return false;
        }
        return true;
    }

    //Chọn ngày
    @SuppressLint({"NewApi", "LocalSuppress", "SimpleDateFormat"})
    public void ChooseDay(){
        Calendar cal = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        try {
            if (!edNgaySinhDK.getText().toString().equals(""))
                cal.setTime(sdf.parse(edNgaySinhDK.getText().toString()));
            else
                cal.getTime();

            int year = cal.get(Calendar.YEAR);
            int month = cal.get(Calendar.MONTH);
            int day = cal.get(Calendar.DAY_OF_MONTH);
            DatePickerDialog dialog = new DatePickerDialog(this, AlertDialog.THEME_DEVICE_DEFAULT_DARK, (datePicker, yearSelected, monthSelected, daySelected) -> {
                monthSelected = monthSelected + 1;
                Date date = StringToDate(daySelected + "/" + monthSelected + "/" + yearSelected, "dd/MM/yyyy");
                edNgaySinhDK.setText(new SimpleDateFormat("dd/MM/yyyy").format(date));
            }, year, month, day);

            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
//            dialog.setTitle("Chọn ngày sinh");

            dialog.show();
        } catch (ParseException e) {
            Toast.makeText(this, "Lỗi: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void togglePasswordVisibility() {
        if (isPasswordVisible) {
            edMatKhauDK.setTransformationMethod(new PasswordTransformationMethod());
            isPasswordVisible = false;
        } else {
            edMatKhauDK.setTransformationMethod(null);
            isPasswordVisible = true;
        }

    }
    @SuppressLint("SimpleDateFormat")
    public Date StringToDate(String dob, String format){
        SimpleDateFormat formatter = new SimpleDateFormat(format);
        try {
            return formatter.parse(dob);
        } catch (ParseException e) {
            Toast.makeText(this, "Lỗi: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
        return null;
    }

}
