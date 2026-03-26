package com.example.n9_quanlyphongtro_;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class ExpenseManagementActivity extends AppCompatActivity {

    private RecyclerView rvExpenses;
    private ExpenseAdapter adapter;
    private List<Expense> expenseList;
    private TextView tvTotalExpense;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_expense_management);

        tvTotalExpense = findViewById(R.id.tvTotalExpense);
        ImageButton btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        // Nút thêm chi phí mới (+)
        ImageButton btnAddExpense = findViewById(R.id.btnAddExpense);
        btnAddExpense.setOnClickListener(v -> {
            Intent intent = new Intent(ExpenseManagementActivity.this, AddExpenseActivity.class);
            startActivity(intent);
        });

        rvExpenses = findViewById(R.id.rvExpenses);
        rvExpenses.setLayoutManager(new LinearLayoutManager(this));

        expenseList = new ArrayList<>();
        expenseList.add(new Expense("Mua sơn sửa tường", "20/01/2026", "Sửa chữa", "2.100.000", true));
        expenseList.add(new Expense("Sửa điện P101", "23/01/2026", "Bảo trì", "200.000", true));
        expenseList.add(new Expense("Mua kệ tủ", "24/01/2026", "Mua sắm", "600.000", true));
        expenseList.add(new Expense("Mua quạt thay thế", "05/02/2026", "Bảo trì", "680.000", true));

        adapter = new ExpenseAdapter(expenseList, this::calculateTotal);
        rvExpenses.setAdapter(adapter);
        
        calculateTotal();
    }

    private void calculateTotal() {
        long total = 0;
        for (Expense e : expenseList) {
            if (e.isValid()) {
                String amountStr = e.getAmount().replace(".", "").replace(" đ", "").trim();
                total += Long.parseLong(amountStr);
            }
        }
        DecimalFormat formatter = new DecimalFormat("#,###");
        tvTotalExpense.setText(formatter.format(total).replace(",", ".") + " đ");
    }
}
