package com.example.PandT.OrderApp.DAO;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.PandT.OrderApp.DTO.BanAnDTO;
import com.example.PandT.OrderApp.Database.CreateDatabase;

import java.util.ArrayList;
import java.util.List;

public class BanAnDAO {
    SQLiteDatabase database;
    public BanAnDAO (Context context) {
        CreateDatabase createDatabase = new CreateDatabase(context);
        database = createDatabase.open();
    }
    public boolean thembanan (String tenban){
        //SQLite nhận vào 1 contentValues
        ContentValues contentValues = new ContentValues();
        //put các trường dữ liệu
        contentValues.put(CreateDatabase.TB_BANAN_TENBAN, "Bàn "+tenban);
        contentValues.put(CreateDatabase.TB_BANAN_TINHTRANG, "false");

        long kiemtra = database.insert(CreateDatabase.TB_BANAN, null,contentValues);
//        return kiemtra != 0;
        if (kiemtra != 0){
            return true;
        }
        else {
            return false;
        }

    }

    public List<BanAnDTO> LayTatCaBanAn() {
        List<BanAnDTO> banAnDTOList = new ArrayList<>();
        String truyvan= "SELECT * FROM " + CreateDatabase.TB_BANAN;
        Cursor cursor = database.rawQuery(truyvan, null); //con trỏ cursor
        //di chuyển con trỏ tới vị trí đầu tiên
        cursor.moveToFirst();
        while (!cursor.isAfterLast()) //khi con trỏ chưa ở vị trí cuối cùng
        {
            //lấy dữ liệu
            BanAnDTO banAnDTO = new BanAnDTO();
            // Kiểm tra nếu tên cột tồn tại thì mới lấy giá trị
            int maBanIndex = cursor.getColumnIndex(CreateDatabase.TB_BANAN_MABAN);
            if (maBanIndex >= 0) {
                banAnDTO.setMaBan(cursor.getInt(maBanIndex));
            }
            int tenBanIndex = cursor.getColumnIndex(CreateDatabase.TB_BANAN_TENBAN);
            if (tenBanIndex >= 0) {
                banAnDTO.setTenBan(cursor.getString(tenBanIndex));
            }
            //add vào danh sách
            banAnDTOList.add(banAnDTO);

            //chuyển con trỏ tới dòng tiếp  theo
            cursor.moveToNext();

        }

        return banAnDTOList;
    }
    public boolean XoaBanAn (int maban){
        long kiemtra = database.delete(CreateDatabase.TB_BANAN, CreateDatabase.TB_BANAN_MABAN + "=" + maban, null);
        if (kiemtra != 0){
            return true;
        }
        else {
            return false;
        }

    }

    public boolean CapNhatTenBan (int maban, String tenban){
        if (kiemTraTenBanTonTai(tenban)) {
            // Tên bàn đã tồn tại, không cập nhật
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(CreateDatabase.TB_BANAN_TENBAN, "Bàn " + tenban);

        long kiemtra = database.update(CreateDatabase.TB_BANAN, contentValues, CreateDatabase.TB_BANAN_MABAN + " = '" + maban + "'", null);
        if (kiemtra != 0){
            return true;
        }
        else {
            return false;
        }

    }
    public boolean kiemTraTenBanTonTai(String tenban) {
        String truyvan = "SELECT * FROM " + CreateDatabase.TB_BANAN + " WHERE " + CreateDatabase.TB_BANAN_TENBAN + " = 'Bàn " + tenban + "'";
        Cursor cursor = database.rawQuery(truyvan, null);
        if (cursor.getCount() > 0) {
            cursor.close();
            return true;
        } else {
            cursor.close();
            return false;
        }
    }
    public String LayTinhTrangBan(int maban){
        String tinhtrang = "";
        String truyvan = "SELECT * FROM " + CreateDatabase.TB_BANAN + " WHERE " + CreateDatabase.TB_BANAN_MABAN + " = '" + maban + "'";
        Cursor cursor = database.rawQuery(truyvan, null);
        cursor.moveToFirst();
        while (!cursor.isAfterLast()){
            tinhtrang = cursor.getString(cursor.getColumnIndex(CreateDatabase.TB_BANAN_TINHTRANG));
            cursor.moveToNext();
        }
        return tinhtrang;
    }
    public boolean CapNhatTinhTrangBan(int maban, String tinhtrang){
        ContentValues contentValues = new ContentValues();
        contentValues.put(CreateDatabase.TB_BANAN_TINHTRANG, tinhtrang);

        long kiemtra = database.update(CreateDatabase.TB_BANAN, contentValues, CreateDatabase.TB_BANAN_MABAN + " = '" + maban + "'", null);
        return kiemtra != 0;
    }


}
