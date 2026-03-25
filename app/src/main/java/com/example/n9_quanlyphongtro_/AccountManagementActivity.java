package com.example.n9_quanlyphongtro_;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.google.android.material.card.MaterialCardView;
import java.util.ArrayList;
import java.util.List;

public class AccountManagementActivity extends AppCompatActivity {

    private LinearLayout layoutAccountList;
    private MaterialCardView cardChuTro, cardNguoiThue;
    private TextView tvCountChuTro, tvCountNguoiThue;
    private List<Account> allAccounts = new ArrayList<>();
    private String currentFilter = "ALL";

    private final ActivityResultLauncher<Intent> createAccountLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Intent data = result.getData();
                    String name = data.getStringExtra("name");
                    String username = data.getStringExtra("username");
                    String phone = data.getStringExtra("phone");
                    String role = data.getStringExtra("role");
                    
                    allAccounts.add(0, new Account(name, username, phone, role, false));
                    updateCounts();
                    renderAccounts();
                }
            }
    );

    private final ActivityResultLauncher<Intent> editAccountLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Intent data = result.getData();
                    int position = data.getIntExtra("position", -1);
                    if (position != -1) {
                        Account account = allAccounts.get(position);
                        account.name = data.getStringExtra("name");
                        account.username = data.getStringExtra("username");
                        account.phone = data.getStringExtra("phone");
                        account.role = data.getStringExtra("role");
                        
                        updateCounts();
                        renderAccounts();
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_account_management);

        initViews();
        setupData();
        renderAccounts();

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        findViewById(R.id.btnAddAccount).setOnClickListener(v -> {
            Intent intent = new Intent(this, CreateAccountActivity.class);
            createAccountLauncher.launch(intent);
        });

        cardChuTro.setOnClickListener(v -> toggleFilter("CHU_TRO"));
        cardNguoiThue.setOnClickListener(v -> toggleFilter("NGUOI_THUE"));
    }

    private void initViews() {
        layoutAccountList = findViewById(R.id.layoutAccountList);
        cardChuTro = findViewById(R.id.cardChuTro);
        cardNguoiThue = findViewById(R.id.cardNguoiThue);
        tvCountChuTro = findViewById(R.id.tvCountChuTro);
        tvCountNguoiThue = findViewById(R.id.tvCountNguoiThue);
    }

    private void setupData() {
        allAccounts.add(new Account("Nguyễn Văn Anh", "@admin1", "0788624518", "CHU_TRO", true));
        allAccounts.add(new Account("Nguyễn Thị Diễm My", "@admin2", "0369476180", "CHU_TRO", false));
        allAccounts.add(new Account("Nguyễn Thị Ny", "@nguoithue1", "0344424518", "NGUOI_THUE", false));
        allAccounts.add(new Account("Mai Thị Ánh Loan", "@nguoithue2", "0908476180", "NGUOI_THUE", false));
        allAccounts.add(new Account("Lê Thị Hoài Thương", "@nguoithue3", "0344424518", "NGUOI_THUE", false));
        allAccounts.add(new Account("Huỳnh Thị Mỹ Linh", "@nguoithue4", "0704424518", "NGUOI_THUE", false));
        updateCounts();
    }

    private void updateCounts() {
        long chuTroCount = 0;
        long nguoiThueCount = 0;
        for (Account a : allAccounts) {
            if ("CHU_TRO".equals(a.role)) chuTroCount++;
            else if ("NGUOI_THUE".equals(a.role)) nguoiThueCount++;
        }
        tvCountChuTro.setText(String.valueOf(chuTroCount));
        tvCountNguoiThue.setText(String.valueOf(nguoiThueCount));
    }

    private void toggleFilter(String filter) {
        if (currentFilter.equals(filter)) {
            currentFilter = "ALL";
            resetCardStyles();
        } else {
            currentFilter = filter;
            updateCardStyles(filter);
        }
        renderAccounts();
    }

    private void resetCardStyles() {
        cardChuTro.setCardBackgroundColor(ContextCompat.getColor(this, R.color.white));
        cardChuTro.setStrokeColor(ContextCompat.getColor(this, R.color.white));
        cardNguoiThue.setCardBackgroundColor(ContextCompat.getColor(this, R.color.white));
        cardNguoiThue.setStrokeColor(ContextCompat.getColor(this, R.color.white));
    }

    private void updateCardStyles(String filter) {
        resetCardStyles();
        if (filter.equals("CHU_TRO")) {
            cardChuTro.setCardBackgroundColor(ContextCompat.getColor(this, R.color.card_bg_chutro));
            cardChuTro.setStrokeColor(ContextCompat.getColor(this, R.color.orange_light));
        } else if (filter.equals("NGUOI_THUE")) {
            cardNguoiThue.setCardBackgroundColor(ContextCompat.getColor(this, R.color.green_status));
            cardNguoiThue.setStrokeColor(ContextCompat.getColor(this, R.color.green_text));
        }
    }

    private void renderAccounts() {
        layoutAccountList.removeAllViews();
        LayoutInflater inflater = LayoutInflater.from(this);

        for (int i = 0; i < allAccounts.size(); i++) {
            final int position = i;
            Account account = allAccounts.get(i);
            if (currentFilter.equals("ALL") || account.role.equals(currentFilter)) {
                View itemView = inflater.inflate(R.layout.item_account, layoutAccountList, false);

                TextView tvName = itemView.findViewById(R.id.tvName);
                TextView tvUser = itemView.findViewById(R.id.tvUser);
                TextView tvPhone = itemView.findViewById(R.id.tvPhone);
                TextView tvBadgeMe = itemView.findViewById(R.id.tvBadgeMe);
                TextView tvStatus = itemView.findViewById(R.id.tvStatus);
                ImageView imgKey = itemView.findViewById(R.id.imgKey);
                ImageView imgEdit = itemView.findViewById(R.id.imgEdit);
                ImageView imgDelete = itemView.findViewById(R.id.imgDelete);

                tvName.setText(account.name);
                tvUser.setText(account.username);
                tvPhone.setText(account.phone);
                tvBadgeMe.setVisibility(account.isMe ? View.VISIBLE : View.GONE);
                imgKey.setAlpha(0.4f);

                if (account.isActive) {
                    tvStatus.setText("Hoạt động");
                    tvStatus.setTextColor(ContextCompat.getColor(this, R.color.green_text));
                    tvStatus.setBackgroundResource(R.drawable.bg_icon_green);
                    tvStatus.getBackground().setTint(ContextCompat.getColor(this, R.color.green_status));
                } else {
                    tvStatus.setText("Ngừng hoạt động");
                    tvStatus.setTextColor(Color.parseColor("#757575"));
                    tvStatus.setBackgroundResource(R.drawable.bg_icon_green);
                    tvStatus.getBackground().setTint(Color.parseColor("#EEEEEE"));
                }

                imgEdit.setOnClickListener(v -> {
                    Intent intent = new Intent(this, EditAccountActivity.class);
                    intent.putExtra("position", position);
                    intent.putExtra("name", account.name);
                    intent.putExtra("username", account.username);
                    intent.putExtra("phone", account.phone);
                    intent.putExtra("role", account.role);
                    editAccountLauncher.launch(intent);
                });

                imgKey.setOnClickListener(v -> {
                    Intent intent = new Intent(this, ChangePasswordActivity.class);
                    intent.putExtra("username", account.username);
                    startActivity(intent);
                });

                imgDelete.setOnClickListener(v -> showConfirmDisableDialog(position));

                layoutAccountList.addView(itemView);
            }
        }
    }

    private void showConfirmDisableDialog(int position) {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_confirm_disable);
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }

        dialog.findViewById(R.id.btnCancel).setOnClickListener(v -> dialog.dismiss());
        dialog.findViewById(R.id.btnConfirm).setOnClickListener(v -> {
            dialog.dismiss();
            allAccounts.get(position).isActive = false;
            renderAccounts();
            showSuccessNotification("Vô hiệu hóa tài khoản thành công");
        });

        dialog.show();
    }

    private void showSuccessNotification(String message) {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_success);
        
        TextView tvMessage = dialog.findViewById(R.id.tvMessage);
        tvMessage.setText(message);

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog.getWindow().setDimAmount(0.2f);
        }
        dialog.show();

        // Giảm xuống còn 1 giây (1000ms)
        new Handler().postDelayed(dialog::dismiss, 1000);
    }

    private static class Account {
        String name, username, phone, role;
        boolean isMe;
        boolean isActive = true;

        Account(String name, String username, String phone, String role, boolean isMe) {
            this.name = name;
            this.username = username;
            this.phone = phone;
            this.role = role;
            this.isMe = isMe;
        }
    }
}
