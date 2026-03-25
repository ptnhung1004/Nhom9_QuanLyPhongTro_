package com.example.n9_quanlyphongtro_;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class EditAccountActivity extends AppCompatActivity {

    private EditText edtUsername, edtFullName, edtPhone, edtCCCD;
    private Spinner spinnerRole;
    private AppCompatButton btnUpdate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_account);

        initViews();
        setupSpinner();
        loadData();

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        btnUpdate.setOnClickListener(v -> showSuccessDialog());
    }

    private void initViews() {
        edtUsername = findViewById(R.id.edtUsername);
        edtFullName = findViewById(R.id.edtFullName);
        edtPhone = findViewById(R.id.edtPhone);
        edtCCCD = findViewById(R.id.edtCCCD);
        spinnerRole = findViewById(R.id.spinnerRole);
        btnUpdate = findViewById(R.id.btnUpdate);
    }

    private void setupSpinner() {
        String[] roles = {"Chủ trọ", "Người thuê (chỉ xem)"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, roles);
        spinnerRole.setAdapter(adapter);
    }

    private void loadData() {
        Intent intent = getIntent();
        if (intent != null) {
            String name = intent.getStringExtra("name");
            String username = intent.getStringExtra("username");
            String phone = intent.getStringExtra("phone");
            String role = intent.getStringExtra("role");

            edtFullName.setText(name);
            // Remove @ if present for the edit field
            edtUsername.setText(username != null ? username.replace("@", "") : "");
            edtPhone.setText(phone);
            
            if ("CHU_TRO".equals(role)) {
                spinnerRole.setSelection(0);
            } else {
                spinnerRole.setSelection(1);
            }
            
            // Placeholder for CCCD as it's not in the list data yet
            edtCCCD.setText("046305008999"); 
        }
    }

    private void showSuccessDialog() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_success);
        
        TextView tvMessage = dialog.findViewById(R.id.tvMessage);
        tvMessage.setText("Cập nhật tài khoản thành công");

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }
        dialog.show();

        new Handler().postDelayed(() -> {
            dialog.dismiss();
            
            Intent resultIntent = new Intent();
            resultIntent.putExtra("name", edtFullName.getText().toString());
            resultIntent.putExtra("username", "@" + edtUsername.getText().toString());
            resultIntent.putExtra("phone", edtPhone.getText().toString());
            resultIntent.putExtra("role", spinnerRole.getSelectedItemPosition() == 0 ? "CHU_TRO" : "NGUOI_THUE");
            resultIntent.putExtra("position", getIntent().getIntExtra("position", -1));
            
            setResult(RESULT_OK, resultIntent);
            finish();
        }, 2000);
    }
}
