package com.example.n9_quanlyphongtro_.hoadon;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
// import android.widget.Toast; // Không cần dùng Toast nữa nên có thể bỏ đi

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.n9_quanlyphongtro_.R;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private View tabChuaThanhToan, tabDaThanhToan;
    private TextView tvCountUnpaid, tvCountPaid;
    private InvoiceAdapter adapter;
    private List<Invoice> allInvoices = new ArrayList<>();
    private List<Invoice> currentDisplayList = new ArrayList<>();

    // -1: Hiển thị tất cả, 0: Chưa thanh toán, 1: Đã thanh toán
    private int currentTab = -1;

    // Lắng nghe kết quả khi tạo hóa đơn mới
    private final ActivityResultLauncher<Intent> createInvoiceLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK) {
                    Invoice newInvoice = new Invoice("HD_NEW", "Lê Thị Hoài Thương", "P103", "Tháng 2026 - 2", 5000000, 0);
                    allInvoices.add(0, newInvoice);
                    filterList(currentTab); // Giữ nguyên tab hiện tại
                    recyclerView.scrollToPosition(0);
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_invoice);

        // Xử lý nút quay lại trang chủ
        View btnBack = findViewById(R.id.btnBack);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        // Ánh xạ UI
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        tabChuaThanhToan = findViewById(R.id.tabChuaThanhToan);
        tabDaThanhToan = findViewById(R.id.tabDaThanhToan);
        tvCountUnpaid = findViewById(R.id.tvCountUnpaid);
        tvCountPaid = findViewById(R.id.tvCountPaid);

        // Nút thêm hóa đơn
        findViewById(R.id.btnAdd).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CreateInvoiceActivity.class);
            createInvoiceLauncher.launch(intent);
        });

        // Xử lý khi nhấn vào 2 Tab thống kê (Nhấn 2 lần để bỏ lọc)
        tabChuaThanhToan.setOnClickListener(v -> {
            if (currentTab == 0) {
                filterList(-1);
            } else {
                filterList(0);
            }
        });

        tabDaThanhToan.setOnClickListener(v -> {
            if (currentTab == 1) {
                filterList(-1);
            } else {
                filterList(1);
            }
        });

        // Khởi tạo RecyclerView và Load dữ liệu mẫu
        setupRecyclerView();
        loadDummyData();
    }

    private void loadDummyData() {
        allInvoices.add(new Invoice("1", "Phan Thị Nhung", "P102", "Tháng 2026 - 2", 3400000, 0));
        allInvoices.add(new Invoice("2", "Huỳnh Thị Mỹ Linh", "P102", "Tháng 2026 - 2", 3400000, 0));
        allInvoices.add(new Invoice("3", "Nguyễn Thị Ny", "P101", "Tháng 2026 - 2", 3450000, 1));

        filterList(-1);
    }

    private void updateCounters() {
        int countUnpaid = 0;
        int countPaid = 0;
        for (Invoice inv : allInvoices) {
            if (inv.getStatus() == 0) countUnpaid++;
            else if (inv.getStatus() == 1) countPaid++;
        }
        if (tvCountUnpaid != null) tvCountUnpaid.setText(String.valueOf(countUnpaid));
        if (tvCountPaid != null) tvCountPaid.setText(String.valueOf(countPaid));
    }

    private void filterList(int status) {
        currentTab = status;
        currentDisplayList.clear();
        updateCounters();

        for (Invoice inv : allInvoices) {
            if (status == -1 || inv.getStatus() == status) {
                if (inv.getStatus() != 2) {
                    currentDisplayList.add(inv);
                }
            }
        }

        if (adapter != null) {
            adapter.updateList(currentDisplayList);
        }

        if (tabChuaThanhToan != null && tabDaThanhToan != null) {
            if (status == 0) {
                tabChuaThanhToan.setBackgroundResource(R.drawable.bg_tab_selected);
                tabDaThanhToan.setBackgroundResource(R.drawable.bg_tab_unselected);
            } else if (status == 1) {
                tabChuaThanhToan.setBackgroundResource(R.drawable.bg_tab_unselected);
                tabDaThanhToan.setBackgroundResource(R.drawable.bg_tab_selected);
            } else {
                tabChuaThanhToan.setBackgroundResource(R.drawable.bg_tab_unselected);
                tabDaThanhToan.setBackgroundResource(R.drawable.bg_tab_unselected);
            }
        }
    }

    private void setupRecyclerView() {
        adapter = new InvoiceAdapter(currentDisplayList, new InvoiceAdapter.OnItemActionListener() {
            @Override
            public void onTickClick(int position, Invoice invoice) {
                showCustomConfirmDialog("Xác nhận cập nhật\nthanh toán?", "Cập nhật", () -> {
                    invoice.setStatus(1);
                    filterList(currentTab);

                    // --- ĐÃ THAY THẾ TOAST BẰNG DIALOG THÀNH CÔNG ---
                    showSuccessDialog("Cập nhật thanh toán thành công");
                });
            }

            @Override
            public void onTrashClick(int position, Invoice invoice) {
                showCustomConfirmDialog("Xác nhận hủy\nhóa đơn này?", "Đồng ý", () -> {
                    invoice.setStatus(2);
                    filterList(currentTab);

                    // --- ĐÃ THAY THẾ TOAST BẰNG DIALOG THÀNH CÔNG ---
                    showSuccessDialog("Hủy hóa đơn thành công");
                });
            }
        });
        recyclerView.setAdapter(adapter);
    }

    // Hàm Dialog xác nhận (Hỏi trước khi làm)
    private void showCustomConfirmDialog(String title, String confirmText, Runnable onConfirm) {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_confirm_disable);

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog.getWindow().setLayout(WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT);
        }

        TextView tvTitle = dialog.findViewById(R.id.tvDialogTitle);
        TextView btnCancel = dialog.findViewById(R.id.btnCancel);
        TextView btnConfirm = dialog.findViewById(R.id.btnConfirm);

        if (tvTitle != null) tvTitle.setText(title);
        if (btnConfirm != null) btnConfirm.setText(confirmText);

        if (btnCancel != null) btnCancel.setOnClickListener(v -> dialog.dismiss());
        if (btnConfirm != null) {
            btnConfirm.setOnClickListener(v -> {
                onConfirm.run();
                dialog.dismiss();
            });
        }

        dialog.setCancelable(false);
        dialog.show();
    }

    // --- MỚI THÊM: HÀM DIALOG THÔNG BÁO THÀNH CÔNG (TỰ ĐỘNG TẮT) ---
    private void showSuccessDialog(String message) {
        Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);

        // Đảm bảo tên file này khớp với tên file XML bạn đã tạo
        dialog.setContentView(R.layout.dialog_success);

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog.getWindow().setLayout(WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT);
        }

        TextView tvMessage = dialog.findViewById(R.id.tvMessage);
        if (tvMessage != null) {
            tvMessage.setText(message);
        }

        dialog.setCancelable(false);
        dialog.show();

        // Tự động tắt sau 1.5 giây
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (dialog.isShowing()) {
                dialog.dismiss();
            }
        }, 1500);
    }
}
