package com.example.PandT.OrderApp.DAO;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.PandT.OrderApp.DTO.NhanVienDTO;
import com.example.PandT.OrderApp.Database.CreateDatabase;

import java.util.ArrayList;
import java.util.List;

public class NhanVienDAO {
    SQLiteDatabase database;
    public NhanVienDAO (Context context) {
        CreateDatabase createDatabase = new CreateDatabase(context);
        database = createDatabase.open();
    }

    public long ThemNV(NhanVienDTO nhanVienDTO){ //do các trường manv, hoten, v.v là đối tượng của nhanvien mà đối tượng nhân viên đã khai báo trong NHANVIENDTO
        //SQLite nhận vào 1 contentValues
        ContentValues contentValues = new ContentValues();

        //put các trường dữ liệu
        contentValues.put(CreateDatabase.TB_NHANVIEN_TEDN, nhanVienDTO.getTENDANGNHAP());
        contentValues.put(CreateDatabase.TB_NHANVIEN_CMND, nhanVienDTO.getCMND());
        contentValues.put(CreateDatabase.TB_NHANVIEN_GIOITINH, nhanVienDTO.getGIOITINH());
        contentValues.put(CreateDatabase.TB_NHANVIEN_MATKHAU, nhanVienDTO.getMATKHAU());
        contentValues.put(CreateDatabase.TB_NHANVIEN_NGAYSINH, nhanVienDTO.getNGAYSINH());
        contentValues.put(CreateDatabase.TB_NHANVIEN_SDT, nhanVienDTO.getSDT());
        contentValues.put(CreateDatabase.TB_NHANVIEN_MAQUYEN, nhanVienDTO.getMAQUYEN());

        // thêm nhân vien
        long kiemtra = database.insert(CreateDatabase.TB_NHANVIEN, null,contentValues);
        return kiemtra;
    }
    public boolean KiemTraNhanVien(){
        String truyvan = "SELECT * FROM " + CreateDatabase.TB_NHANVIEN;
        Cursor cursor = database.rawQuery(truyvan, null);
        if (cursor.getCount() != 0){
            return true;
        }else {
            return false;
        }
    }
    public int KiemTraDangNhap(String tendangnhap, String matkhau){
        String truyvan = " SELECT * FROM " + CreateDatabase.TB_NHANVIEN + " WHERE " + CreateDatabase.TB_NHANVIEN_TEDN + " = '" + tendangnhap + "' AND " + CreateDatabase.TB_NHANVIEN_MATKHAU + " = '" + matkhau + "'";
        int manhanvien = 0;
        Cursor cursor = database.rawQuery(truyvan, null);
        cursor.moveToFirst();
        while (!cursor.isAfterLast()) {
            manhanvien = cursor.getInt(cursor.getColumnIndex(CreateDatabase.TB_NHANVIEN_MANV));
            cursor.moveToNext();
        }
        return manhanvien;
    }
    public boolean KiemTraNhanVienByCMND(String cmnd) {
        String truyvan = "SELECT * FROM " + CreateDatabase.TB_NHANVIEN + " WHERE " + CreateDatabase.TB_NHANVIEN_CMND + " = " + cmnd;
        Cursor cursor = database.rawQuery(truyvan, null);
        if (cursor.getCount() != 0) {
            return true;
        } else {
            return false;
        }
    }
    public boolean KiemTraNhanVienBySDT(String sdt) {
        String truyvan = "SELECT * FROM " + CreateDatabase.TB_NHANVIEN + " WHERE " + CreateDatabase.TB_NHANVIEN_SDT + " = " + sdt;
        Cursor cursor = database.rawQuery(truyvan, null);
        if (cursor.getCount() != 0) {
            return true;
        } else {
            return false;
        }
    }

    public List<NhanVienDTO> LayDanhSachNhanVien() {
        List<NhanVienDTO> nhanVienDTOList = new ArrayList<NhanVienDTO>();
        String truyvan = "SELECT * FROM " + CreateDatabase.TB_NHANVIEN;
        Cursor cursor =database.rawQuery(truyvan, null);
        //di chuyển con trỏ tới vị trí đầu tiên
        cursor.moveToFirst();
        while (!cursor.isAfterLast()) { //khi con trỏ ch ở vị trí cuối cùng
            //lấy dữ liệu
            NhanVienDTO nhanVienDTO = new NhanVienDTO();
            int maNVIndex = cursor.getColumnIndex(CreateDatabase.TB_NHANVIEN_MANV);
            if (maNVIndex >= 0) {
                nhanVienDTO.setMANV(cursor.getInt(maNVIndex));
            }
            int tenNVindex = cursor.getColumnIndex(CreateDatabase.TB_NHANVIEN_TEDN);
            if (tenNVindex >= 0) {
                nhanVienDTO.setTENDANGNHAP(cursor.getString(tenNVindex));
            }
            int mkNVindex = cursor.getColumnIndex(CreateDatabase.TB_NHANVIEN_MATKHAU);
            if (mkNVindex >= 0) {
                nhanVienDTO.setMATKHAU(cursor.getString(mkNVindex));
            }
            int gtNVindex = cursor.getColumnIndex(CreateDatabase.TB_NHANVIEN_GIOITINH);
            if (gtNVindex >= 0) {
                nhanVienDTO.setGIOITINH(cursor.getString(gtNVindex));
            }
            int nsNVindex = cursor.getColumnIndex(CreateDatabase.TB_NHANVIEN_NGAYSINH);
            if (nsNVindex >= 0) {
                nhanVienDTO.setNGAYSINH(cursor.getString(nsNVindex));
            }
            int sdtNVindex = cursor.getColumnIndex(CreateDatabase.TB_NHANVIEN_SDT);
            if (sdtNVindex >= 0) {
                nhanVienDTO.setSDT(cursor.getString(sdtNVindex));
            }
            int cmndNVindex = cursor.getColumnIndex(CreateDatabase.TB_NHANVIEN_CMND);
            if (cmndNVindex >= 0) {
                nhanVienDTO.setCMND(cursor.getString(cmndNVindex));
            }
            int quyenNVindex = cursor.getColumnIndex(CreateDatabase.TB_NHANVIEN_MAQUYEN);
            if (quyenNVindex >= 0) {
                nhanVienDTO.setMAQUYEN(cursor.getInt(quyenNVindex));
            }
            //add vào danh sách
            nhanVienDTOList.add(nhanVienDTO);

            //chuyển con trỏ tới dòng tiếp theo
            cursor.moveToNext();
        }
        return nhanVienDTOList;
    }
    public boolean XoaNhanVien(int manhanvien){
        long kiemtra = database.delete(CreateDatabase.TB_NHANVIEN, CreateDatabase.TB_NHANVIEN_MANV + " = " + manhanvien, null);
        if (kiemtra != 0){
            return true;
        }
        else {
            return false;
        }
    }

    public NhanVienDTO LayDanhSachNhanVienTheoMa(int manhanvien){
        NhanVienDTO nhanVienDTO = new NhanVienDTO();
        String truyvan = "SELECT * FROM " + CreateDatabase.TB_NHANVIEN + " WHERE " + CreateDatabase.TB_NHANVIEN_MANV + " = " + manhanvien;
        Cursor cursor = database.rawQuery(truyvan, null);
        cursor.moveToFirst();
        while (!cursor.isAfterLast()){
            int maNVIndex = cursor.getColumnIndex(CreateDatabase.TB_NHANVIEN_MANV);
            if (maNVIndex >= 0) {
                nhanVienDTO.setMANV(cursor.getInt(maNVIndex));
            }
            int tenNVindex = cursor.getColumnIndex(CreateDatabase.TB_NHANVIEN_TEDN);
            if (tenNVindex >= 0) {
                nhanVienDTO.setTENDANGNHAP(cursor.getString(tenNVindex));
            }
            int mkNVindex = cursor.getColumnIndex(CreateDatabase.TB_NHANVIEN_MATKHAU);
            if (mkNVindex >= 0) {
                nhanVienDTO.setMATKHAU(cursor.getString(mkNVindex));
            }
            int gtNVindex = cursor.getColumnIndex(CreateDatabase.TB_NHANVIEN_GIOITINH);
            if (gtNVindex >= 0) {
                nhanVienDTO.setGIOITINH(cursor.getString(gtNVindex));
            }
            int nsNVindex = cursor.getColumnIndex(CreateDatabase.TB_NHANVIEN_NGAYSINH);
            if (nsNVindex >= 0) {
                nhanVienDTO.setNGAYSINH(cursor.getString(nsNVindex));
            }
            int sdtNVindex = cursor.getColumnIndex(CreateDatabase.TB_NHANVIEN_SDT);
            if (sdtNVindex >= 0) {
                nhanVienDTO.setSDT(cursor.getString(sdtNVindex));
            }
            int cmndNVindex = cursor.getColumnIndex(CreateDatabase.TB_NHANVIEN_CMND);
            if (cmndNVindex >= 0) {
                nhanVienDTO.setCMND(cursor.getString(cmndNVindex));
            }
            int quyenNVindex = cursor.getColumnIndex(CreateDatabase.TB_NHANVIEN_MAQUYEN);
            if (quyenNVindex >= 0) {
                nhanVienDTO.setMAQUYEN(cursor.getInt(quyenNVindex));
            }
            cursor.moveToNext();
        }
        return nhanVienDTO;
    }


    public boolean SuaNV(NhanVienDTO nhanVienDTO){
        ContentValues contentValues = new ContentValues();
        contentValues.put(CreateDatabase.TB_NHANVIEN_TEDN, nhanVienDTO.getTENDANGNHAP());
        contentValues.put(CreateDatabase.TB_NHANVIEN_CMND, nhanVienDTO.getCMND());
        contentValues.put(CreateDatabase.TB_NHANVIEN_GIOITINH, nhanVienDTO.getGIOITINH());
        contentValues.put(CreateDatabase.TB_NHANVIEN_MATKHAU, nhanVienDTO.getMATKHAU());
        contentValues.put(CreateDatabase.TB_NHANVIEN_NGAYSINH, nhanVienDTO.getNGAYSINH());
        contentValues.put(CreateDatabase.TB_NHANVIEN_SDT, nhanVienDTO.getSDT());
        contentValues.put(CreateDatabase.TB_NHANVIEN_MAQUYEN, nhanVienDTO.getMAQUYEN());


        long kiemtra = database.update(CreateDatabase.TB_NHANVIEN, contentValues, CreateDatabase.TB_NHANVIEN_MANV + " = " + nhanVienDTO.getMANV(), null);
        if (kiemtra != 0){
            return true;
        }
        else {
            return false;
        }
    }
    public int LayQuyenNhanVien(int manv){
        int maquyen = 0;
        String truyvan = "SELECT * FROM " + CreateDatabase.TB_NHANVIEN + " WHERE " + CreateDatabase.TB_NHANVIEN_MANV + " = " + manv;
        Cursor cursor = database.rawQuery(truyvan,null);
        cursor.moveToFirst();
        while (!cursor.isAfterLast()){
            maquyen = cursor.getInt(cursor.getColumnIndex(CreateDatabase.TB_NHANVIEN_MAQUYEN));
            cursor.moveToNext();
        }

        return maquyen;
    }

}
