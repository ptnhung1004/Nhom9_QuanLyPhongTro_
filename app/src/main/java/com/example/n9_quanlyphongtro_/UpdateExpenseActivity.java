package com.example.n9_quanlyphongtro_;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class UpdateExpenseActivity extends AppCompatActivity {

    private EditText etDescription, etAmount, etDate;
    private Spinner spCategory, spStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_expense);

        etDescription = findViewById(R.id.etDescription);
        etAmount = findViewById(R.id.etAmount);
        etDate = findViewById(R.id.etDate);
        spCategory = findViewById(R.id.spCategory);
        spStatus = findViewById(R.id.spStatus);

        ImageButton btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        etDate.setOnClickListener(v -> showDatePicker());

        // Setup Spinners
        String[] categories = {"Sửa chữa", "Bảo trì", "Mua sắm", "Điện nước", "Khác"};
        spCategory.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, categories));

        String[] statuses = {"Hợp lệ", "Không hợp lệ"};
        spStatus.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, statuses));

        // Lấy dữ liệu từ Intent
        String title = getIntent().getStringExtra("title");
        String amount = getIntent().getStringExtra("amount");
        String date = getIntent().getStringExtra("date");
        String category = getIntent().getStringExtra("category");
        boolean isValid = getIntent().getBooleanExtra("isValid", true);

        // Đổ dữ liệu vào view
        etDescription.setText(title);
        etAmount.setText(amount != null ? amount.replace(".", "").replace(" đ", "") : "");
        etDate.setText(date);
        
        for (int i = 0; i < categories.length; i++) {
            if (categories[i].equals(category)) {
                spCategory.setSelection(i);
                break;
            }
        }
        spStatus.setSelection(isValid ? 0 : 1);

        Button btnUpdate = findViewById(R.id.btnUpdate);
        btnUpdate.setOnClickListener(v -> {
            showSuccessDialog();
        });
    }

    private void showSuccessDialog() {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_success);
        
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }

        TextView tvMessage = dialog.findViewById(R.id.tvMessage);
        tvMessage.setText("Cập nhật chi phí thành công");
        
        dialog.show();

        new Handler().postDelayed(() -> {
            if (dialog.isShowing()) {
                dialog.dismiss();
            }
            finish();
        }, 2000);
    }

    private void showDatePicker() {
        final Calendar c = Calendar.getInstance();
        int year = c.get(Calendar.YEAR);
        int month = c.get(Calendar.MONTH);
        int day = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year1, monthOfYear, dayOfMonth) -> etDate.setText(dayOfMonth + "/" + (monthOfYear + 1) + "/" + year1),
                year, month, day);
        datePickerDialog.show();
    }
}
