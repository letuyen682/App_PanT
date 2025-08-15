package com.example.PandT.OrderApp.DTO;

public class BanAnDTO {
    private int MaBan;
    private String TenBan;

    public boolean isDuocChon() {
        return DuocChon;
    }

    public void setDuocChon(boolean duocChon) {
        DuocChon = duocChon;
    }

    private boolean DuocChon;
    public int getMaBan() {
        return MaBan;
    }

    public void setMaBan(int maBan) {
        MaBan = maBan;
    }

    public String getTenBan() {
        return TenBan;
    }

    public void setTenBan(String tenBan) {
        TenBan = tenBan;
    }



    public BanAnDTO() {
    }
}
