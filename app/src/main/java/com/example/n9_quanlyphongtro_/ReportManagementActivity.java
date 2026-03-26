package com.example.n9_quanlyphongtro_;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.tabs.TabLayout;

public class ReportManagementActivity extends AppCompatActivity {

    private LinearLayout llOverviewCards, llDetailReport;
    private LinearLayout llThuContent, llChiContent, llLoiNhuanContent;
    private TextView btnFilterThisMonth, btnFilterLastMonth, tvOverviewTitle;
    private TabLayout tabLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report_management);

        llOverviewCards = findViewById(R.id.llOverviewCards);
        llDetailReport = findViewById(R.id.llDetailReport);
        llThuContent = findViewById(R.id.llThuContent);
        llChiContent = findViewById(R.id.llChiContent);
        llLoiNhuanContent = findViewById(R.id.llLoiNhuanContent);
        
        btnFilterThisMonth = findViewById(R.id.btnFilterThisMonth);
        btnFilterLastMonth = findViewById(R.id.btnFilterLastMonth);
        tvOverviewTitle = findViewById(R.id.tvOverviewTitle);
        tabLayout = findViewById(R.id.tabLayout);

        ImageButton btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> {
            if (llDetailReport.getVisibility() == View.VISIBLE) {
                showOverview();
            } else {
                finish();
            }
        });

        // Xử lý khi bấm vào "Tháng Này"
        btnFilterThisMonth.setOnClickListener(v -> {
            showDetail();
            btnFilterThisMonth.setBackgroundResource(R.drawable.bg_report_filter_selected);
            btnFilterLastMonth.setBackgroundResource(R.drawable.bg_report_filter);
        });

        // Xử lý khi bấm vào "Tháng Trước"
        btnFilterLastMonth.setOnClickListener(v -> {
            showOverview();
            btnFilterLastMonth.setBackgroundResource(R.drawable.bg_report_filter_selected);
            btnFilterThisMonth.setBackgroundResource(R.drawable.bg_report_filter);
        });

        // Xử lý chuyển đổi Tab THU - CHI - LỢI NHUẬN
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                int position = tab.getPosition();
                if (position == 0) { // THU
                    llThuContent.setVisibility(View.VISIBLE);
                    llChiContent.setVisibility(View.GONE);
                    llLoiNhuanContent.setVisibility(View.GONE);
                } else if (position == 1) { // CHI
                    llThuContent.setVisibility(View.GONE);
                    llChiContent.setVisibility(View.VISIBLE);
                    llLoiNhuanContent.setVisibility(View.GONE);
                } else if (position == 2) { // LỢI NHUẬN
                    llThuContent.setVisibility(View.GONE);
                    llChiContent.setVisibility(View.GONE);
                    llLoiNhuanContent.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });
    }

    private void showDetail() {
        llOverviewCards.setVisibility(View.GONE);
        tvOverviewTitle.setVisibility(View.GONE);
        llDetailReport.setVisibility(View.VISIBLE);
    }

    private void showOverview() {
        llDetailReport.setVisibility(View.GONE);
        llOverviewCards.setVisibility(View.VISIBLE);
        tvOverviewTitle.setVisibility(View.VISIBLE);
    }

    @Override
    public void onBackPressed() {
        if (llDetailReport.getVisibility() == View.VISIBLE) {
            showOverview();
            btnFilterThisMonth.setBackgroundResource(R.drawable.bg_report_filter);
        } else {
            super.onBackPressed();
        }
    }
}
