package com.example.PandT.OrderApp.CustomAdapter;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.PandT.OrderApp.DTO.NhanVienDTO;
import com.example.PandT.OrderApp.R;

import java.util.List;

public class AdapterHienThiNhanVien extends BaseAdapter {

    Context context;
    int layout;
    List<NhanVienDTO> nhanVienDTOList;
    ViewHolderNhanVien viewHolderNhanVien;
    //1 phương thức khởi tạo
    public AdapterHienThiNhanVien (Context context, int layout, List<NhanVienDTO> nhanVienDTOlist) {
        this.context = context;
        this.layout = layout;
        this.nhanVienDTOList = nhanVienDTOlist;
    }

    //4 phương thức bắt buộc
    @Override
    public int getCount() {
        return nhanVienDTOList.size();
    }

    @Override
    public Object getItem(int position) {
        return nhanVienDTOList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return nhanVienDTOList.get(position).getMANV();
    }

    //tạo viewholder
    public class ViewHolderNhanVien {
        ImageView imHinhNhanVien;
        TextView txtTenNhanVien, txtSDT;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = convertView;
        if (view == null) { //khi gridview trống
            //khởi tạo layout
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            viewHolderNhanVien = new ViewHolderNhanVien();

            //truyền vào file layout
            view = inflater.inflate(R.layout.custom_layout_hienthinhanvien, parent, false);
            viewHolderNhanVien.imHinhNhanVien = view.findViewById(R.id.imHinhNhanVien);
            viewHolderNhanVien.txtTenNhanVien = view.findViewById(R.id.txtTenNhanVien);
            viewHolderNhanVien.txtSDT = view.findViewById(R.id.txtSDT);

            //lưu trữ viewholder trong convertview
            view.setTag(viewHolderNhanVien);
        }
        else {
            viewHolderNhanVien = (ViewHolderNhanVien) view.getTag();
        }
        //gán vs list
        NhanVienDTO nhanVienDTO = nhanVienDTOList.get(position);
        Log.d("NhanVienData", "TenDangNhap: " + nhanVienDTO.getTENDANGNHAP() + ", SDT: " + nhanVienDTO.getSDT() + ", MaQuyen: " + nhanVienDTO.getMAQUYEN());

        viewHolderNhanVien.txtTenNhanVien.setText(nhanVienDTO.getTENDANGNHAP());
        viewHolderNhanVien.txtSDT.setText(nhanVienDTO.getSDT());

        // Kiểm tra mã quyền và hiển thị hình ảnh tương ứng
        if (nhanVienDTO.getMAQUYEN() == 2) {
            viewHolderNhanVien.imHinhNhanVien.setImageResource(R.drawable.nhanvien);
        } else if (nhanVienDTO.getMAQUYEN() == 1) {
            viewHolderNhanVien.imHinhNhanVien.setImageResource(R.drawable.quanly);
        } else {
            // Đặt hình ảnh mặc định nếu không phù hợp với bất kỳ giá trị nào khác
            viewHolderNhanVien.imHinhNhanVien.setImageResource(R.drawable.nhanvien);
        }
        return view;
    }

}
