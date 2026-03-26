package com.example.n9_quanlyphongtro_;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.card.MaterialCardView;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Nút Quản lý phòng
        MaterialCardView btnQuanLyPhong = findViewById(R.id.btnQuanLyPhong);
        btnQuanLyPhong.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, RoomManagementActivity.class);
                startActivity(intent);
            }
        });

        // 1. Nút Đăng xuất
        ImageView btnLogout = findViewById(R.id.btnLogout);
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Quay lại màn hình đăng nhập
                Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });

        // 2. Nút Quản lý tài khoản
        MaterialCardView btnAccountManagement = findViewById(R.id.btnAccountManagement);
        btnAccountManagement.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, AccountManagementActivity.class);
                startActivity(intent);
            }
        });

        // 3. Nút Quản lý hóa đơn
        MaterialCardView btnQuanLyHoaDon = findViewById(R.id.btnQuanLyHoaDon);
        btnQuanLyHoaDon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Gọi sang MainActivity nằm trong thư mục hoadon
                Intent intent = new Intent(HomeActivity.this, com.example.n9_quanlyphongtro_.hoadon.MainActivity.class);
                startActivity(intent);
            }
        });

        // 4. Nút Quản lý hợp đồng
        MaterialCardView btnContractManagement = findViewById(R.id.btnContractManagement);
        btnContractManagement.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, ContractManagementActivity.class);
                startActivity(intent);
            }
        });

        // 5. Nút Quản lý chi phí
        MaterialCardView btnQuanLyChiPhi = findViewById(R.id.btnQuanLyChiPhi);
        btnQuanLyChiPhi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, ExpenseManagementActivity.class);
                startActivity(intent);
            }
        });

        // 6. Nút Báo cáo thống kê
        MaterialCardView btnThongKe = findViewById(R.id.btnThongKe);
        btnThongKe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, ReportManagementActivity.class);
                startActivity(intent);
            }
        });
    }
}
