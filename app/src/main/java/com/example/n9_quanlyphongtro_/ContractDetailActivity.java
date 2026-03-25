package com.example.n9_quanlyphongtro_;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class ContractDetailActivity extends AppCompatActivity {

    private ImageButton btnBack;
    private TextView tvRoom;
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
    private Button btnTerminate;
    private Button btnUpdate;

    private String contractId;
    private boolean isActive;
    private ActivityResultLauncher<Intent> cameraLauncher;
    private ActivityResultLauncher<Intent> galleryLauncher;
    private boolean isUploadingFront = true;
    private AppDatabase database;
    private ContractEntity currentContract;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contract_detail);

        contractId = getIntent().getStringExtra("contract_id");
        isActive = getIntent().getBooleanExtra("is_active", true);

        database = AppDatabase.getInstance(this);
        
        initViews();
        setupActivityLaunchers();
        setupListeners();
        loadContractData();
        
        // Hide buttons if contract is expired
        if (!isActive) {
            btnTerminate.setVisibility(View.GONE);
            btnUpdate.setVisibility(View.GONE);
            findViewById(R.id.bottomButtons).setVisibility(View.GONE);
            
            // Disable editing for expired contracts
            etTenantName.setEnabled(false);
            etPhone.setEnabled(false);
            etAddress.setEnabled(false);
            etCCCD.setEnabled(false);
            etTenantCount.setEnabled(false);
            etStartDate.setEnabled(false);
            etEndDate.setEnabled(false);
            etMonthlyRent.setEnabled(false);
            etDeposit.setEnabled(false);
            btnUploadFront.setEnabled(false);
            btnUploadBack.setEnabled(false);
        }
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
        tvRoom = findViewById(R.id.tvRoom);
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
        btnTerminate = findViewById(R.id.btnTerminate);
        btnUpdate = findViewById(R.id.btnUpdate);
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());

        tvRoom.setOnClickListener(v -> {
            // TODO: Show room selection dialog
            Toast.makeText(this, "Chọn phòng", Toast.LENGTH_SHORT).show();
        });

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

        btnTerminate.setOnClickListener(v -> showTerminateDialog());
        btnUpdate.setOnClickListener(v -> updateContract());
    }

    private void loadContractData() {
        int id = Integer.parseInt(contractId);
        new Thread(() -> {
            currentContract = database.contractDao().getContractById(id);
            
            if (currentContract != null) {
                runOnUiThread(() -> {
                    tvRoom.setText("Phòng " + currentContract.getRoomNumber());
                    etTenantName.setText(currentContract.getTenantName());
                    etPhone.setText(currentContract.getPhone());
                    etAddress.setText(currentContract.getAddress());
                    etCCCD.setText(currentContract.getCccd());
                    etTenantCount.setText(String.valueOf(currentContract.getTenantCount()));
                    etStartDate.setText(currentContract.getStartDate());
                    etEndDate.setText(currentContract.getEndDate());
                    etMonthlyRent.setText(currentContract.getRentPrice());
                    etDeposit.setText(currentContract.getDeposit());
                });
            }
        }).start();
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

    private void showTerminateDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        android.view.LayoutInflater inflater = getLayoutInflater();
        android.view.View dialogView = inflater.inflate(R.layout.dialog_confirm_terminate, null);
        builder.setView(dialogView);

        AlertDialog dialog = builder.create();
        dialog.getWindow().setBackgroundDrawableResource(R.drawable.bg_dialog_rounded);

        Button btnCancel = dialogView.findViewById(R.id.btnCancel);
        Button btnConfirm = dialogView.findViewById(R.id.btnConfirm);

        btnCancel.setOnClickListener(v -> dialog.dismiss());

        btnConfirm.setOnClickListener(v -> {
            dialog.dismiss();
            // Terminate contract in database
            new Thread(() -> {
                database.contractDao().terminateContract(currentContract.getId());
                runOnUiThread(() -> showSuccessDialog());
            }).start();
        });

        dialog.show();
    }

    private void showSuccessDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        android.view.LayoutInflater inflater = getLayoutInflater();
        android.view.View dialogView = inflater.inflate(R.layout.dialog_success, null);
        builder.setView(dialogView);

        AlertDialog dialog = builder.create();
        dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        dialog.setCancelable(false);
        dialog.show();

        // Auto dismiss after 2 seconds
        dialogView.postDelayed(() -> {
            dialog.dismiss();
            finish();
        }, 2000);
    }

    private void updateContract() {
        // Validate inputs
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

        // Update contract in database
        currentContract.setTenantName(tenantName);
        currentContract.setPhone(phone);
        currentContract.setAddress(address);
        currentContract.setCccd(cccd);
        currentContract.setTenantCount(Integer.parseInt(tenantCount));
        currentContract.setMonthlyRent(monthlyRent);
        currentContract.setDeposit(deposit);
        
        new Thread(() -> {
            database.contractDao().update(currentContract);
            runOnUiThread(() -> {
                Toast.makeText(this, "Cập nhật hợp đồng thành công!", Toast.LENGTH_SHORT).show();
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
