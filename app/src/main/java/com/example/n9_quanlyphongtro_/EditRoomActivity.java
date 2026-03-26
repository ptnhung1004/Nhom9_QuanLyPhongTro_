package com.example.n9_quanlyphongtro_;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditRoomActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private EditText etRoomName, etRoomPrice, etDescription;
    private Spinner spinnerStatus;
    private Button btnSave;

    private String roomId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_room);

        initViews();
        setupSpinner();
        loadInitialData();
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

    private void loadInitialData() {
        Intent intent = getIntent();
        if (intent != null) {
            roomId = intent.getStringExtra("roomId");
            String roomName = intent.getStringExtra("roomName");
            double roomPrice = intent.getDoubleExtra("roomPrice", 0);
            String roomStatus = intent.getStringExtra("roomStatus");
            String roomDescription = intent.getStringExtra("roomDescription");

            if (roomName != null) etRoomName.setText(roomName);
            if (roomPrice > 0) {
                // remove decimal formatting just raw number for easy editing
                etRoomPrice.setText(String.valueOf((long)roomPrice));
            }
            if (roomDescription != null) etDescription.setText(roomDescription);

            if (roomStatus != null) {
                if (roomStatus.equalsIgnoreCase("Còn trống")) {
                    spinnerStatus.setSelection(1);
                } else {
                    spinnerStatus.setSelection(0);
                }
            }
        }
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());

        btnSave.setOnClickListener(v -> {
            String name = etRoomName.getText().toString().trim();
            String priceStr = etRoomPrice.getText().toString().trim();
            String status = spinnerStatus.getSelectedItem().toString();
            String description = etDescription.getText().toString().trim();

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

                Intent resultIntent = new Intent();
                resultIntent.putExtra("roomId", roomId);
                resultIntent.putExtra("roomName", name);
                resultIntent.putExtra("roomPrice", price);
                resultIntent.putExtra("roomStatus", status);
                resultIntent.putExtra("roomDescription", description);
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
