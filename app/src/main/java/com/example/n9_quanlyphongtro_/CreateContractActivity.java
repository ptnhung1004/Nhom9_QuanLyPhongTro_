package com.example.n9_quanlyphongtro_;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.Calendar;
import java.util.Calendar;

public class CreateContractActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private Spinner spinnerRoom;
    private EditText etTenantName;
    private EditText etPhone;
    private EditText etAddress;
    private EditText etCCCD;
    private LinearLayout btnUploadFront;
    private LinearLayout btnUploadBack;
    private EditText etTenantCount;
    private EditText etStartDate;
    private EditText etEndDate;
    private EditText etMonthlyRent;
    private EditText etDeposit;
    private Button btnCreate;

    private ActivityResultLauncher<Intent> cameraLauncher;
    private ActivityResultLauncher<Intent> galleryLauncher;
    private boolean isUploadingFront = true;
    private AppDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_contract);

        database = AppDatabase.getInstance(this);
        
        initViews();
        setupActivityLaunchers();
        setupRoomSpinner();
        setupListeners();
    }

    private void setupActivityLaunchers() {
        cameraLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK) {
                        Toast.makeText(this, "Đã chụp ảnh thành công", Toast.LENGTH_SHORT).show();
                        // TODO: Handle captured image
                    }
                });

        galleryLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Uri imageUri = result.getData().getData();
                        Toast.makeText(this, "Đã chọn ảnh thành công", Toast.LENGTH_SHORT).show();
                        // TODO: Handle selected image
                    }
                });
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        spinnerRoom = findViewById(R.id.spinnerRoom);
        etTenantName = findViewById(R.id.etTenantName);
        etPhone = findViewById(R.id.etPhone);
        etAddress = findViewById(R.id.etAddress);
        etCCCD = findViewById(R.id.etCCCD);
        btnUploadFront = findViewById(R.id.btnUploadFront);
        btnUploadBack = findViewById(R.id.btnUploadBack);
        etTenantCount = findViewById(R.id.etTenantCount);
        etStartDate = findViewById(R.id.etStartDate);
        etEndDate = findViewById(R.id.etEndDate);
        etMonthlyRent = findViewById(R.id.etMonthlyRent);
        etDeposit = findViewById(R.id.etDeposit);
        btnCreate = findViewById(R.id.btnCreate);
    }

    private void setupRoomSpinner() {
        String[] rooms = {"Chọn phòng trống", "P101", "P102", "P103", "P104", "P105"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, rooms);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerRoom.setAdapter(adapter);
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());

        etStartDate.setOnClickListener(v -> showDatePicker(etStartDate));
        etEndDate.setOnClickListener(v -> showDatePicker(etEndDate));

        btnUploadFront.setOnClickListener(v -> {
            isUploadingFront = true;
            showImagePickerDialog("Chọn ảnh mặt trước CCCD");
        });

        btnUploadBack.setOnClickListener(v -> {
            isUploadingFront = false;
            showImagePickerDialog("Chọn ảnh mặt sau CCCD");
        });

        btnCreate.setOnClickListener(v -> createContract());
    }

    private void showDatePicker(EditText editText) {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    String date = selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear;
                    editText.setText(date);
                }, year, month, day);
        datePickerDialog.show();
    }

    private void createContract() {
        // Validate inputs
        if (spinnerRoom.getSelectedItemPosition() == 0) {
            Toast.makeText(this, "Vui lòng chọn phòng", Toast.LENGTH_SHORT).show();
            return;
        }

        String tenantName = etTenantName.getText().toString().trim();
        if (tenantName.isEmpty()) {
            etTenantName.setError("Vui lòng nhập tên người thuê");
            return;
        }

        String phone = etPhone.getText().toString().trim();
        if (phone.isEmpty()) {
            etPhone.setError("Vui lòng nhập số điện thoại");
            return;
        }

        String address = etAddress.getText().toString().trim();
        if (address.isEmpty()) {
            etAddress.setError("Vui lòng nhập địa chỉ");
            return;
        }

        String cccd = etCCCD.getText().toString().trim();
        if (cccd.isEmpty()) {
            etCCCD.setError("Vui lòng nhập số CCCD");
            return;
        }

        String tenantCount = etTenantCount.getText().toString().trim();
        if (tenantCount.isEmpty()) {
            etTenantCount.setError("Vui lòng nhập số người ở");
            return;
        }

        String startDate = etStartDate.getText().toString().trim();
        if (startDate.isEmpty()) {
            Toast.makeText(this, "Vui lòng chọn ngày bắt đầu", Toast.LENGTH_SHORT).show();
            return;
        }

        String endDate = etEndDate.getText().toString().trim();
        if (endDate.isEmpty()) {
            Toast.makeText(this, "Vui lòng chọn ngày kết thúc", Toast.LENGTH_SHORT).show();
            return;
        }

        String monthlyRent = etMonthlyRent.getText().toString().trim();
        if (monthlyRent.isEmpty()) {
            etMonthlyRent.setError("Vui lòng nhập tiền thuê");
            return;
        }

        String deposit = etDeposit.getText().toString().trim();
        if (deposit.isEmpty()) {
            etDeposit.setError("Vui lòng nhập tiền cọc");
            return;
        }

        // Generate contract code
        String contractCode = "HD" + String.format("%06d", System.currentTimeMillis() % 1000000);
        String selectedRoom = spinnerRoom.getSelectedItem().toString();

        // Save to database in background thread
        ContractEntity newContract = new ContractEntity(
                tenantName,
                selectedRoom,
                contractCode,
                startDate,
                endDate,
                monthlyRent,
                Integer.parseInt(tenantCount),
                true, // New contracts are always active
                phone,
                address,
                cccd,
                deposit
        );
        
        new Thread(() -> {
            database.contractDao().insert(newContract);
            runOnUiThread(() -> {
                Toast.makeText(this, "Tạo hợp đồng thành công!", Toast.LENGTH_SHORT).show();
                finish();
            });
        }).start();
    }

    private void showImagePickerDialog(String title) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(this);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_image_picker, null);
        bottomSheetDialog.setContentView(dialogView);

        TextView tvTitle = dialogView.findViewById(R.id.tvTitle);
        LinearLayout btnTakePhoto = dialogView.findViewById(R.id.btnTakePhoto);
        LinearLayout btnChooseGallery = dialogView.findViewById(R.id.btnChooseGallery);
        LinearLayout btnClose = dialogView.findViewById(R.id.btnClose);

        tvTitle.setText(title);

        btnTakePhoto.setOnClickListener(v -> {
            bottomSheetDialog.dismiss();
            openCamera();
        });

        btnChooseGallery.setOnClickListener(v -> {
            bottomSheetDialog.dismiss();
            openGallery();
        });

        btnClose.setOnClickListener(v -> bottomSheetDialog.dismiss());

        bottomSheetDialog.show();
    }

    private void openCamera() {
        Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        if (cameraIntent.resolveActivity(getPackageManager()) != null) {
            cameraLauncher.launch(cameraIntent);
        } else {
            Toast.makeText(this, "Không tìm thấy ứng dụng camera", Toast.LENGTH_SHORT).show();
        }
    }

    private void openGallery() {
        Intent galleryIntent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        galleryLauncher.launch(galleryIntent);
    }
}
