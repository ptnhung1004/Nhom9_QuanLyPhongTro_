package com.example.n9_quanlyphongtro_;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

public class ChangePasswordActivity extends AppCompatActivity {

    private EditText edtUsername, edtCurrentPassword, edtNewPassword, edtConfirmPassword;
    private AppCompatButton btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_password);

        initViews();
        loadData();

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        btnSave.setOnClickListener(v -> {
            // In a real app, you would validate password match here
            showSuccessDialog();
        });
    }

    private void initViews() {
        edtUsername = findViewById(R.id.edtUsername);
        edtCurrentPassword = findViewById(R.id.edtCurrentPassword);
        edtNewPassword = findViewById(R.id.edtNewPassword);
        edtConfirmPassword = findViewById(R.id.edtConfirmPassword);
        btnSave = findViewById(R.id.btnSave);
    }

    private void loadData() {
        Intent intent = getIntent();
        if (intent != null) {
            String username = intent.getStringExtra("username");
            edtUsername.setText(username != null ? username.replace("@", "") : "");
        }
    }

    private void showSuccessDialog() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_success);
        
        TextView tvMessage = dialog.findViewById(R.id.tvMessage);
        tvMessage.setText("Thay đổi mật khẩu thành công");

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }
        dialog.show();

        new Handler().postDelayed(() -> {
            dialog.dismiss();
            finish();
        }, 2000);
    }
}
