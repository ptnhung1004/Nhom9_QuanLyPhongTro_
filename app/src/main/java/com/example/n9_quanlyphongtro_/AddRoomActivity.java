package com.example.n9_quanlyphongtro_;

import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddRoomActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private EditText etRoomName, etRoomPrice, etDescription;
    private Spinner spinnerStatus;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_room);

        initViews();
        setupSpinner();
        setupListeners();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        etRoomName = findViewById(R.id.etRoomName);
        etRoomPrice = findViewById(R.id.etRoomPrice);
        etDescription = findViewById(R.id.etDescription);
        spinnerStatus = findViewById(R.id.spinnerStatus);
        btnSave = findViewById(R.id.btnSave);
    }

    private void setupSpinner() {
        String[] statuses = {"Đã thuê", "Còn trống"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, R.layout.item_spinner, R.id.tvSpinnerText, statuses);
        adapter.setDropDownViewResource(R.layout.item_spinner_dropdown);
        spinnerStatus.setAdapter(adapter);
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());

        btnSave.setOnClickListener(v -> {
            String name = etRoomName.getText().toString().trim();
            String priceStr = etRoomPrice.getText().toString().trim();
            String status = spinnerStatus.getSelectedItem().toString();

            if (name.isEmpty() || priceStr.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập tên và giá phòng", Toast.LENGTH_SHORT).show();
            } else {
                double price = 0;
                try {
                    price = Double.parseDouble(priceStr);
                } catch (NumberFormatException e) {
                    Toast.makeText(this, "Giá phòng không hợp lệ", Toast.LENGTH_SHORT).show();
                    return;
                }

                android.content.Intent resultIntent = new android.content.Intent();
                resultIntent.putExtra("roomName", name);
                resultIntent.putExtra("roomPrice", price);
                resultIntent.putExtra("roomStatus", status);
                setResult(RESULT_OK, resultIntent);

                showSuccessDialog();
            }
        });
    }

    private void showSuccessDialog() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_success);
        
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog.getWindow().setLayout(
                    android.view.ViewGroup.LayoutParams.WRAP_CONTENT,
                    android.view.ViewGroup.LayoutParams.WRAP_CONTENT
            );
        }

        TextView tvMessage = dialog.findViewById(R.id.tvMessage);
        if (tvMessage != null) {
            tvMessage.setText("Lưu thông tin thành công");
        }

        dialog.show();

        // Tự động đóng dialog và màn hình sau 1.5 giây
        new android.os.Handler().postDelayed(() -> {
            if (dialog.isShowing()) {
                dialog.dismiss();
            }
            finish();
        }, 1500);
    }
}
