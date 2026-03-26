package com.example.n9_quanlyphongtro_.hoadon;

import android.app.AlertDialog;
import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.n9_quanlyphongtro_.R;

public class CreateInvoiceActivity extends AppCompatActivity {

    private Spinner spinnerContract;
    private Button btnCreate;
    private TextView edtMonth;
    private ImageView btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_invoice);

        spinnerContract = findViewById(R.id.spinnerContract);
        btnCreate = findViewById(R.id.btnCreate);
        edtMonth = findViewById(R.id.edtMonth);
        btnBack = findViewById(R.id.btnBack);

        // Xử lý nút quay lại
        btnBack.setOnClickListener(v -> finish());

        // 1. Xử lý Spinner Hợp đồng
        String[] contracts = {"Chọn hợp đồng", "HD000005", "HD000006", "HD000007"};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, contracts);
        spinnerContract.setAdapter(spinnerAdapter);

        // 2. Xử lý chọn Tháng
        edtMonth.setOnClickListener(v -> showGridMonthPicker());

        // 3. Xử lý nút Tạo hoá đơn
        btnCreate.setOnClickListener(v -> {
            if (spinnerContract.getSelectedItemPosition() == 0) {
                Toast.makeText(this, "Vui lòng chọn hợp đồng!", Toast.LENGTH_SHORT).show();
                return;
            }
            if (edtMonth.getText().toString().equals("-- -- --") || edtMonth.getText().toString().isEmpty()) {
                Toast.makeText(this, "Vui lòng chọn tháng!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Khóa nút để tránh bấm 2 lần
            btnCreate.setEnabled(false);

            // MỚI: Gọi Dialog thông báo thành công thay vì dùng Toast
            showSuccessDialog("Tạo hoá đơn thành công", () -> {
                // Đoạn code này sẽ chạy sau khi dialog tự động tắt
                setResult(RESULT_OK);
                finish();
            });
        });
    }

    // --- MỚI: HÀM HIỂN THỊ DIALOG THÀNH CÔNG TỰ ĐỘNG TẮT ---
    private void showSuccessDialog(String message, Runnable onDismiss) {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);

        // LƯU Ý: Đảm bảo file XML thông báo thành công của bạn có tên là layout_success.xml
        dialog.setContentView(R.layout.dialog_success);

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog.getWindow().setLayout(WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT);
        }

        TextView tvMessage = dialog.findViewById(R.id.tvMessage);
        if (tvMessage != null) {
            tvMessage.setText(message); // Đổi chữ theo ý muốn
        }

        dialog.setCancelable(false); // Không cho bấm ra ngoài tắt để tránh lỗi luồng
        dialog.show();

        // Lên lịch tự động đóng Dialog sau 1.5 giây (1500 milliseconds)
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (dialog.isShowing()) {
                dialog.dismiss();
            }
            // Chạy lệnh chuyển trang được truyền vào
            if (onDismiss != null) {
                onDismiss.run();
            }
        }, 1500);
    }

    // Hàm tự động vẽ Bảng chọn Tháng dạng Lưới
    private void showGridMonthPicker() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Chọn tháng (Năm 2026)");

        GridLayout gridLayout = new GridLayout(this);
        gridLayout.setColumnCount(4);
        gridLayout.setPadding(24, 24, 24, 24);

        AlertDialog dialog = builder.create();

        for (int i = 1; i <= 12; i++) {
            TextView tvMonth = new TextView(this);
            tvMonth.setText("Th " + i);
            tvMonth.setGravity(Gravity.CENTER);
            tvMonth.setPadding(16, 32, 16, 32);
            tvMonth.setTextSize(16);
            tvMonth.setTextColor(Color.BLACK);
            tvMonth.setBackgroundResource(R.drawable.bg_rounded_white_border);

            GridLayout.LayoutParams params = new GridLayout.LayoutParams();
            params.width = 0;
            params.height = GridLayout.LayoutParams.WRAP_CONTENT;
            params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
            params.setMargins(12, 12, 12, 12);
            tvMonth.setLayoutParams(params);

            final int month = i;
            tvMonth.setOnClickListener(v -> {
                edtMonth.setText("Tháng 2026 - " + month);
                dialog.dismiss();
            });

            gridLayout.addView(tvMonth);
        }

        dialog.setView(gridLayout);
        dialog.show();
    }
}
