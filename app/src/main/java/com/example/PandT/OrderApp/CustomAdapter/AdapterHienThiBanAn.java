package com.example.PandT.OrderApp.CustomAdapter;

import android.content.Context;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.PandT.OrderApp.DAO.BanAnDAO;
import com.example.PandT.OrderApp.DAO.GoiMonDAO;
import com.example.PandT.OrderApp.DAO.LoaiMonAnDAO;
import com.example.PandT.OrderApp.DTO.BanAnDTO;
import com.example.PandT.OrderApp.DTO.GoiMonDTO;
import com.example.PandT.OrderApp.DTO.LoaiMonAnDTO;
import com.example.PandT.OrderApp.DTO.ThanhToanDTO;
import com.example.PandT.OrderApp.Fragment.HienThiThucDonFragment;
import com.example.PandT.OrderApp.R;
import com.example.PandT.OrderApp.ThanhToanActivity;
import com.example.PandT.OrderApp.TrangChuActivity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;

public class AdapterHienThiBanAn extends BaseAdapter implements View.OnClickListener {
    Context context;
    int layout;
    List<BanAnDTO> banAnDTOList;
    ViewHolderBanAn viewHolderBanAn;
    BanAnDAO banAnDAO;
    GoiMonDAO goiMonDAO;
   LoaiMonAnDAO loaiMonAnDAO;
    FragmentManager fragmentManager;
    public  AdapterHienThiBanAn (Context context, int layout, List<BanAnDTO> banAnDTOList) { //activity gọi adapter này,
        this.context = context;
        this.layout = layout;
        this.banAnDTOList = banAnDTOList;
        banAnDAO = new BanAnDAO(context);
        goiMonDAO = new GoiMonDAO(context);
        loaiMonAnDAO = new LoaiMonAnDAO(context);
        fragmentManager = ((TrangChuActivity)context).getSupportFragmentManager();
    }

    @Override
    public int getCount() {
        return banAnDTOList.size();
    }

    @Override
    public Object getItem(int position) {
        return banAnDTOList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return banAnDTOList.get(position).getMaBan();
    }



    //sử dụng viewholder lưu trữ
    public class ViewHolderBanAn{
        ImageView imBanAn, imGoiMon, imThanhToan, imAnButton;
        TextView txtTenBanAn;
    }
//    Nếu convertView là null, tức là khi GridView không có view để tái sử dụng,
    //    một view mới được khởi tạo bằng cách sử dụng LayoutInflater và được gán vào viewHolderBanAn.
//    Các thành phần của viewHolderBanAn (các ImageView và TextView) được ánh xạ từ các phần tử trong layout custom_layout_hienthibanan.xml và được lưu trữ trong tag của view.
//
//    Nếu convertView không null, viewHolderBanAn được lấy từ tag của view để tái sử dụng.
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        //convertview là những cái item ở giữa
        View view = convertView;
        if (view == null) { //khi gridview trống
            //khởi tạo layout
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            viewHolderBanAn = new ViewHolderBanAn();
            //truyền vào file layout
            view = inflater.inflate(R.layout.custom_layout_hienthibanan, parent, false);
            viewHolderBanAn.imBanAn = view.findViewById(R.id.imBanAn);
            viewHolderBanAn.imGoiMon = view.findViewById(R.id.imGoiMon);
            viewHolderBanAn.imThanhToan = view.findViewById(R.id.imThanhToan);
            viewHolderBanAn.imAnButton = view.findViewById(R.id.imAnButton);
            viewHolderBanAn.txtTenBanAn = view.findViewById(R.id.txtTenBanAn);
            //lưu trữ viewholder trong convertview
            view.setTag(viewHolderBanAn);
        }
        else {
            viewHolderBanAn = (ViewHolderBanAn) view.getTag();
        }
        //kiểm tra xem bàn có đc chọn k
        if(banAnDTOList.get(position).isDuocChon() == true){
            HienThiButton();
        }
        else {
            AnButton(false);
        }

        //gán vs list
        BanAnDTO banAnDTO = banAnDTOList.get(position);

        //kiểm tra trạng thái bàn để hiển thị màu
        String kttinhtrang = banAnDAO.LayTinhTrangBan(banAnDTO.getMaBan());
        if (kttinhtrang.equals("true")){
            viewHolderBanAn.imBanAn.setImageResource(R.drawable.banantrue);
        }
        else {
            viewHolderBanAn.imBanAn.setImageResource(R.drawable.banan);
        }
        viewHolderBanAn.txtTenBanAn.setText(banAnDTO.getTenBan());

        //lưu vị trí
        viewHolderBanAn.imBanAn.setTag(position);
        //xử lý hiện các button khi nhấn vào ảnh bàn
        viewHolderBanAn.imBanAn.setOnClickListener(this);
        viewHolderBanAn.imGoiMon.setOnClickListener(this);
        viewHolderBanAn.imThanhToan.setOnClickListener(this);
        viewHolderBanAn.imAnButton.setOnClickListener(this);


        return view;
    }
//    Nếu convertView là null, tức là khi GridView không có view để tái sử dụng,
//    một view mới được khởi tạo bằng cách sử dụng LayoutInflater và được gán vào viewHolderBanAn.
//    Các thành phần của viewHolderBanAn (các ImageView và TextView) được ánh xạ từ các phần tử trong layout custom_layout_hienthibanan.xml và được lưu trữ trong tag của view.
//
//    Nếu convertView không null, viewHolderBanAn được lấy từ tag của view để tái sử dụng.


    @Override
    public void onClick(View v) {
        int id = v.getId();
        //lấy ra ViewHolderBanAn từ parent của view
        viewHolderBanAn = (ViewHolderBanAn) ((View)v.getParent()).getTag();
        int vitri1 = (int) viewHolderBanAn.imBanAn.getTag();
        //lấy mã nhân viên từ trangchuac
        int maban = banAnDTOList.get(vitri1).getMaBan();
        switch (id) {
            case R.id.imBanAn:
                //lấy vị trí ra
                int vitri = (int) v.getTag();
                banAnDTOList.get(vitri).setDuocChon(true);
                HienThiButton();
                break;
            case R.id.imGoiMon:
                //kiểm tra xem có danh sách món chưa
                List<LoaiMonAnDTO> loaiMonAnDTOs = loaiMonAnDAO.LayDanhSachLoaiMonAn();
                if (loaiMonAnDTOs.size() > 0){
                    Intent LayiTrangChu = ((TrangChuActivity)context).getIntent();
                    //lấy mã nhân viên từ trangchuactivity
                    int manhanvien = LayiTrangChu.getIntExtra("manhanvien", 0);
                    //khi click vào thì sẽ lấy viewholder của bàn
                    //lấy vị trí từ imbanan



                    String tinhtrang = banAnDAO.LayTinhTrangBan(maban);
                    if (tinhtrang.equals("false")) {
                        //thêm bảng gọi món và cập nhật tình trạng bàn
                        //lây ngày gọi
                        Calendar calendar = Calendar.getInstance();
                        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yy");
                        String ngaythanhtoan = dateFormat.format(calendar.getTime());

                        //thêm bảng gọi món
                        GoiMonDTO goiMonDTO = new GoiMonDTO();
                        goiMonDTO.setMaBan(maban);
                        goiMonDTO.setNgayGoi(ngaythanhtoan);
                        goiMonDTO.setMaNhanVien(manhanvien);
                        goiMonDTO.setTinhTrang("false");
                        long kiemtra = goiMonDAO.ThemGoiMon(goiMonDTO);
                        //cập nhật lại trạng thái bàn
                        banAnDAO.CapNhatTinhTrangBan(maban,"true");
                        if (kiemtra ==0) {
                            Toast.makeText(context, context.getResources().getString(R.string.themthatbai), Toast.LENGTH_SHORT).show();
                        }
                    }
                    FragmentTransaction tranThucDonTransaction = fragmentManager.beginTransaction();
                    HienThiThucDonFragment hienThiThucDonFragment = new HienThiThucDonFragment();

                    //tạo bundle để gửi mã bàn
                    Bundle bDuLieuThucDon = new Bundle();
                    bDuLieuThucDon.putInt("maban", maban);

                    hienThiThucDonFragment.setArguments(bDuLieuThucDon);

                    tranThucDonTransaction.replace(R.id.content, hienThiThucDonFragment).addToBackStack("hienthibanan");
                    tranThucDonTransaction.commit();
                }
                else {
                    Toast.makeText(context, "Chưa có danh sách món!", Toast.LENGTH_SHORT).show();
                }

                break;
            case R.id.imThanhToan:
                //kiểm tra xem bàn gọi món ch
                int magoimon = (int) goiMonDAO.LayMaGoiMonTheoMaBan(maban, "false");
                List<ThanhToanDTO> thanhToanDTOS = goiMonDAO.LayDanhSachMonAnTheoMaGoiMon(magoimon);
                if (thanhToanDTOS.size() > 0){
                    //nếu gọi món r
                    Intent iThanhToan = new Intent(context, ThanhToanActivity.class);
                    iThanhToan.putExtra("maban", maban);
                    context.startActivity(iThanhToan);
                }
                else {
                    Toast.makeText(context, "Bàn chưa gọi món!", Toast.LENGTH_SHORT).show();
                }
                break;
            case R.id.imAnButton:
                AnButton(true);
                break;
        }

    }
    private void HienThiButton () {
        viewHolderBanAn.imGoiMon.setVisibility(View.VISIBLE);
        viewHolderBanAn.imThanhToan.setVisibility(View.VISIBLE);
        viewHolderBanAn.imAnButton.setVisibility(View.VISIBLE);

        Animation animation = AnimationUtils.loadAnimation(context, R.anim.hieuung_hienthi_button_banan);
        viewHolderBanAn.imGoiMon.startAnimation(animation);
        viewHolderBanAn.imThanhToan.startAnimation(animation);
        viewHolderBanAn.imAnButton.startAnimation(animation);
    }
    private void AnButton(boolean hieuung) {
        if (hieuung) {
            Animation animation = AnimationUtils.loadAnimation(context, R.anim.hieuung_anbutton_banan);
            viewHolderBanAn.imGoiMon.startAnimation(animation);
            viewHolderBanAn.imThanhToan.startAnimation(animation);
            viewHolderBanAn.imAnButton.startAnimation(animation);
        }

        viewHolderBanAn.imGoiMon.setVisibility(View.INVISIBLE);
        viewHolderBanAn.imThanhToan.setVisibility(View.INVISIBLE);
        viewHolderBanAn.imAnButton.setVisibility(View.INVISIBLE);
    }

}
