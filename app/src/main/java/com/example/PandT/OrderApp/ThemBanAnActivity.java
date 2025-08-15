package com.example.PandT.OrderApp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.PandT.OrderApp.DAO.BanAnDAO;

public class ThemBanAnActivity extends AppCompatActivity implements View.OnClickListener{
    EditText edTenThemBanAn;
    Button btnDongYThemBanAn;
    BanAnDAO banAnDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_thembanan);

        edTenThemBanAn = findViewById(R.id.edTenThemBanAn);
        btnDongYThemBanAn = findViewById(R.id.btnDongYThemBanAn);

        banAnDAO = new BanAnDAO(this);
        btnDongYThemBanAn.setOnClickListener(this);


    }

    @Override
    public void onClick(View v) {
        String sTenBanAn = edTenThemBanAn.getText().toString();
        if ((sTenBanAn!= null) || (!sTenBanAn.equals(""))) {
            if (banAnDAO.kiemTraTenBanTonTai(sTenBanAn)) {
                Toast.makeText(this,"Tên bàn đã tồn tại!",Toast.LENGTH_LONG).show();
            }
            else {
                // Tên bàn đã tồn tại, xử lý theo ý muốn của bạn
                boolean kiemtra = banAnDAO.thembanan(sTenBanAn);
                //truyển dữ liệu
                Intent intent = new Intent();
                //đính kèm dữ liệu , key là ketquathem, dữ liệu là kiem tra
                intent.putExtra("ketquathem", kiemtra);
                setResult(Activity.RESULT_OK, intent);
                //tắt  popup và trả về hienthibananfrag
                finish();
            }

        }

    }
}