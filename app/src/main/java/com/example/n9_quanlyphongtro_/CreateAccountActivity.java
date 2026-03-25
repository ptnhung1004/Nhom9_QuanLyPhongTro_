package com.example.n9_quanlyphongtro_;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class CreateAccountActivity extends AppCompatActivity {

    private android.widget.EditText edtUsername, edtPassword, edtFullName, edtPhone, edtCCCD;
    private Spinner spinnerRole, spinnerRoom;
    private LinearLayout layoutRoom;
    private AppCompatButton btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_account);

        initViews();
        setupSpinners();

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        btnSave.setOnClickListener(v -> {
            // In a real app, you would validate fields here
            showSuccessDialog();
        });
    }

    private void initViews() {
        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        edtFullName = findViewById(R.id.edtFullName);
        edtPhone = findViewById(R.id.edtPhone);
        edtCCCD = findViewById(R.id.edtCCCD);
        spinnerRole = findViewById(R.id.spinnerRole);
        spinnerRoom = findViewById(R.id.spinnerRoom);
        layoutRoom = findViewById(R.id.layoutRoom);
        btnSave = findViewById(R.id.btnSave);
    }

    private void setupSpinners() {
        String[] roles = {"Chọn vai trò", "Chủ trọ", "Người thuê (chỉ xem)"};
        ArrayAdapter<String> roleAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, roles);
        spinnerRole.setAdapter(roleAdapter);

        spinnerRole.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 2) { // Người thuê
                    layoutRoom.setVisibility(View.VISIBLE);
                } else {
                    layoutRoom.setVisibility(View.GONE);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        String[] rooms = {"Chọn phòng", "P101", "P102", "P103", "P104", "P105"};
        ArrayAdapter<String> roomAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, rooms);
        spinnerRoom.setAdapter(roomAdapter);
    }

    private void showSuccessDialog() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_success);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }
        dialog.show();

        // Đợi 1 giây (1000ms) sau đó quay về màn hình ban đầu
        new Handler().postDelayed(() -> {
            dialog.dismiss();
            
            Intent resultIntent = new Intent();
            resultIntent.putExtra("name", edtFullName.getText().toString());
            resultIntent.putExtra("username", "@" + edtUsername.getText().toString());
            resultIntent.putExtra("phone", edtPhone.getText().toString());
            resultIntent.putExtra("role", spinnerRole.getSelectedItemPosition() == 1 ? "CHU_TRO" : "NGUOI_THUE");
            
            setResult(RESULT_OK, resultIntent);
            finish();
        }, 1000);
    }
}
