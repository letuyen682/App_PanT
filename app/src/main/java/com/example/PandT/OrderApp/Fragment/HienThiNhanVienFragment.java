package com.example.PandT.OrderApp.Fragment;

import static com.example.PandT.OrderApp.R.layout.layout_hienthinhanvien;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.PandT.OrderApp.CustomAdapter.AdapterHienThiNhanVien;
import com.example.PandT.OrderApp.DAO.NhanVienDAO;
import com.example.PandT.OrderApp.DTO.NhanVienDTO;
import com.example.PandT.OrderApp.DangKyActivity;
import com.example.PandT.OrderApp.R;
import com.example.PandT.OrderApp.TrangChuActivity;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by Nhox on 4/13/2016.
 */
public class HienThiNhanVienFragment extends Fragment {

    ListView listNhanVien;
    NhanVienDAO nhanVienDAO;
    List<NhanVienDTO> nhanVienDTOList;
    int maquyen;
    SharedPreferences sharedPreferences;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        ((TrangChuActivity)getActivity()).getSupportActionBar().setTitle(R.string.nhanvien);
        View view = inflater.inflate(layout_hienthinhanvien, container, false);
        //fragment sẽ có menu
        setHasOptionsMenu(true);
        listNhanVien = view.findViewById(R.id.listNhanVien);
        nhanVienDAO = new NhanVienDAO(getActivity());

        HienThiDanhSachNhanVien();

        sharedPreferences = getActivity().getSharedPreferences("luuquyen", Context.MODE_PRIVATE);
        maquyen = sharedPreferences.getInt("maquyen",0);

        if(maquyen == 1 ){ //nếu là quản lý
            //đăng ký context menu cho grid view
            registerForContextMenu(listNhanVien);
        }


        return view;
    }

    private void HienThiDanhSachNhanVien(){
        nhanVienDAO = new NhanVienDAO(getActivity());
        nhanVienDTOList = nhanVienDAO.LayDanhSachNhanVien();

        // Tách riêng nhân viên có mã quyền 1 và 2
        List<NhanVienDTO> nhanVienDTOList0 = new ArrayList<>();
        List<NhanVienDTO> nhanVienDTOList1 = new ArrayList<>();

        for (NhanVienDTO nhanVien : nhanVienDTOList) {
            if (nhanVien.getMAQUYEN() == 1) {
                nhanVienDTOList0.add(nhanVien);
            } else if (nhanVien.getMAQUYEN() == 2) {
                nhanVienDTOList1.add(nhanVien);
            }
        }

        // Thêm danh sách nhân viên có mã quyền 1 vào danh sách nhân viên có mã quyền 0
        nhanVienDTOList0.addAll(nhanVienDTOList1);

        // Đổ vào adapter
        AdapterHienThiNhanVien adapterHienThiNhanVien = new AdapterHienThiNhanVien(getActivity(), R.layout.custom_layout_hienthinhanvien, nhanVienDTOList0);
        listNhanVien.setAdapter(adapterHienThiNhanVien);
        adapterHienThiNhanVien.notifyDataSetChanged();
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getActivity().getMenuInflater().inflate(R.menu.edit_context_menu,menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        int id = item.getItemId();
        //lấy thông tin adapter
        AdapterView.AdapterContextMenuInfo menuInfo = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        int vitri = menuInfo.position;
        int manhanvien = nhanVienDTOList.get(vitri).getMANV();

        switch (id){
            case R.id.itSua:
                Intent iDangKy = new Intent(getActivity(), DangKyActivity.class);
                iDangKy.putExtra("manv",manhanvien);
                startActivity(iDangKy);
                ;break;

            case R.id.itXoa:
                boolean kiemtra = nhanVienDAO.XoaNhanVien(manhanvien);
                if (kiemtra){
                    HienThiDanhSachNhanVien();
                    Toast.makeText(getActivity(),getActivity().getResources().getString(R.string.xoathanhcong),Toast.LENGTH_SHORT).show();
                }else{
                    Toast.makeText(getActivity(),getActivity().getResources().getString(R.string.loi),Toast.LENGTH_SHORT).show();
                }
                ;break;
        }
        return true;
    }

    @Override
    public void onCreateOptionsMenu(Menu menu, MenuInflater inflater) {
        super.onCreateOptionsMenu(menu, inflater);
        if(maquyen == 1){
            MenuItem itThemBanAn = menu.add(1,R.id.itThemNhanVien,1,R.string.themnhanvien);
            itThemBanAn.setIcon(R.drawable.themnhanvien);
            itThemBanAn.setShowAsAction(MenuItem.SHOW_AS_ACTION_IF_ROOM);
        }

    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        switch (id){
            case R.id.itThemNhanVien:
                Intent iDangKy = new Intent(getActivity(), DangKyActivity.class);
                startActivity(iDangKy);
                ;break;
        }
        return true;

    }
    //khi quay lại hienthinhanvienfrag thì sẽ tự load lại danh sách
    public void onResume() {
        super.onResume();
        HienThiDanhSachNhanVien();
    }
}
