package com.example.PandT.OrderApp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.PandT.OrderApp.Fragment.HienThiBanAnFragment;
import com.example.PandT.OrderApp.Fragment.HienThiNhanVienFragment;
import com.example.PandT.OrderApp.Fragment.HienThiThucDonFragment;
import com.google.android.material.navigation.NavigationView;

public class TrangChuActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    DrawerLayout drawerLayout;
    NavigationView navigationView;
    Toolbar toolbar;
    TextView txtTenNhanVien_Navigation;
    ImageView imgDangXuat;

    FragmentManager fragmentManager;
    @SuppressLint("RestrictedApi")
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_trangchu);

        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationview_trangchu);
        toolbar = findViewById(R.id.toolbar);
        imgDangXuat = findViewById(R.id.imgDangXuat);

        View view = navigationView.inflateHeaderView(R.layout.layout_header_navigation_trangchu);
        txtTenNhanVien_Navigation = (TextView) view.findViewById(R.id.txtTenNhanVienNavigation);

        setSupportActionBar(toolbar);
        getSupportActionBar().setDefaultDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        ActionBarDrawerToggle drawerToggle = new ActionBarDrawerToggle(this,drawerLayout,toolbar,R.string.mo,R.string.dong){
            @Override
            public void onDrawerOpened(View drawerView) {
                super.onDrawerOpened(drawerView);
            }

            @Override
            public void onDrawerClosed(View drawerView) {
                super.onDrawerClosed(drawerView);
            }
        };

        drawerLayout.setDrawerListener(drawerToggle);
        drawerToggle.syncState();

        navigationView.setItemIconTintList(null);

        //set sự kiện click navigation view
        navigationView.setNavigationItemSelectedListener(this);


        Intent intent = getIntent();
        String tendn =intent.getStringExtra("tendn");
//        Log.d("dulieu",tendn);
        txtTenNhanVien_Navigation.setText(tendn);

        fragmentManager = getSupportFragmentManager(); //vì sử dụng thư viện ver4 //add hien thi ban an fragment vào frame layout trang chủ, có id là content
        //mặc định đăng nhập thành công là trang bàn ăn
        FragmentTransaction tranHienThiBanAn = fragmentManager.beginTransaction();
        HienThiBanAnFragment hienThiBanAnFragment = new HienThiBanAnFragment();
        //replace(): thay thế layout_trang chủ = hienthibananfragment tại id content
        tranHienThiBanAn.setCustomAnimations(R.anim.hieuung_activity_vao, R.anim.hieuung_activity_ra);
        tranHienThiBanAn.replace(R.id.content, hienThiBanAnFragment);
        tranHienThiBanAn.commit();

        setupLogoutButton();


    }

    @Override
    //sự kiện xảy ra khi imtem của navigation đc click

    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        //kiểm tra click = cách kiểm tra id
        int id = item.getItemId();
        switch (id) {
            case R.id.itTrangChu:
                //add hien thi ban an fragment vào frame layout trang chủ, có id là content
                FragmentTransaction tranHienThiBanAn = fragmentManager.beginTransaction();
                HienThiBanAnFragment hienThiBanAnFragment = new HienThiBanAnFragment();
                //replace(): thay thế layout_trang chủ = hienthibananfragment tại id content
                tranHienThiBanAn.replace(R.id.content, hienThiBanAnFragment);
                tranHienThiBanAn.replace(R.id.content, hienThiBanAnFragment);
                tranHienThiBanAn.commit();

                break;
            case R.id.itThucDon:
                FragmentTransaction tranHienThiThucDon = fragmentManager.beginTransaction();
                HienThiThucDonFragment hienThiThucDonFragment = new HienThiThucDonFragment();
                tranHienThiThucDon.setCustomAnimations(R.anim.hieuung_activity_vao, R.anim.hieuung_activity_ra);
                tranHienThiThucDon.replace(R.id.content, hienThiThucDonFragment);
                tranHienThiThucDon.commit();
                break;
            case  R.id.itNhanVien:
                //add hiển thị nhan vien frag vào frame layout trang chủ
                FragmentTransaction tranNhanVien = fragmentManager.beginTransaction();
                HienThiNhanVienFragment hienThiNhanVienFragment = new HienThiNhanVienFragment();
                //replace(): thay thế layout_trang chủ tại id conten
//                tranNhanVien.setCustomAnimations(R.anim.hieuung_activity_vao, R.anim.hieuung_activity_ra);
                tranNhanVien.setCustomAnimations(R.anim.hieuung_activity_vao, R.anim.hieuung_activity_ra);
                tranNhanVien.replace(R.id.content, hienThiNhanVienFragment);
                tranNhanVien.commit();

                break;
        }
        // Huỷ đánh dấu cho item đang được chọn trước đó
        navigationView.getMenu().findItem(id).setChecked(false);

        // Đánh dấu item mới được chọn
        item.setChecked(true);

        drawerLayout.closeDrawers();
        return true;

    }
    private void setupLogoutButton() {
        imgDangXuat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Xử lý sự kiện khi nút "Đăng xuất" được nhấn
                // Ví dụ: Chuyển đến màn hình đăng nhập
                Intent intent = new Intent(TrangChuActivity.this, DangNhapActivity.class);
                startActivity(intent);
                finish(); // Kết thúc TrangChuActivity để ngăn người dùng quay lại màn hình trước đó
            }
        });
    }

}

