package com.example.n9_quanlyphongtro_;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ContractManagementActivity extends AppCompatActivity implements ContractAdapter.OnContractClickListener {

    private ImageButton btnBack;
    private ImageButton btnAdd;
    private EditText etSearch;
    private TextView tvActiveCount;
    private TextView tvExpiredCount;
    private TextView tvWarning;
    private RecyclerView rvContracts;
    private ContractAdapter adapter;
    private List<Contract> allContracts;
    private List<Contract> filteredContracts;
    private androidx.cardview.widget.CardView cardActive;
    private androidx.cardview.widget.CardView cardExpired;
    private String currentFilter = "all"; // "all", "active", "expired"
    private AppDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contract_management);

        database = AppDatabase.getInstance(this);
        
        initViews();
        setupRecyclerView();
        setupListeners();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        btnAdd = findViewById(R.id.btnAdd);
        etSearch = findViewById(R.id.etSearch);
        tvActiveCount = findViewById(R.id.tvActiveCount);
        tvExpiredCount = findViewById(R.id.tvExpiredCount);
        tvWarning = findViewById(R.id.tvWarning);
        rvContracts = findViewById(R.id.rvContracts);
        cardActive = findViewById(R.id.cardActive);
        cardExpired = findViewById(R.id.cardExpired);
    }

    private void setupRecyclerView() {
        rvContracts.setLayoutManager(new LinearLayoutManager(this));
        filteredContracts = new ArrayList<>();
        adapter = new ContractAdapter(filteredContracts, this);
        rvContracts.setAdapter(adapter);
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());
        
        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(this, CreateContractActivity.class);
            startActivity(intent);
        });

        cardActive.setOnClickListener(v -> {
            currentFilter = "active";
            updateCardSelection();
            applyFilter();
        });

        cardExpired.setOnClickListener(v -> {
            currentFilter = "expired";
            updateCardSelection();
            applyFilter();
        });

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                applyFilter();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void updateCardSelection() {
        if (currentFilter.equals("active")) {
            cardActive.setCardBackgroundColor(0xFFE3F2FD); // Light blue
            cardExpired.setCardBackgroundColor(0xFFFFF3E0); // Original beige
        } else if (currentFilter.equals("expired")) {
            cardActive.setCardBackgroundColor(0xFFFFF3E0); // Original beige
            cardExpired.setCardBackgroundColor(0xFFE8F5E9); // Light green
        } else {
            cardActive.setCardBackgroundColor(0xFFFFF3E0);
            cardExpired.setCardBackgroundColor(0xFFFFF3E0);
        }
    }

    private void loadData() {
        new Thread(() -> {
            allContracts = new ArrayList<>();
            
            // Load from database
            List<ContractEntity> entities = database.contractDao().getAllContracts();
            
            for (ContractEntity entity : entities) {
                allContracts.add(new Contract(
                    String.valueOf(entity.getId()),
                    entity.getTenantName(),
                    entity.getRoomNumber(),
                    entity.getContractCode(),
                    entity.getStartDate(),
                    entity.getEndDate(),
                    entity.getRentPrice(),
                    entity.getTenantCount(),
                    entity.isActive(),
                    entity.getPhone(),
                    entity.getAddress(),
                    entity.getCccd(),
                    entity.getDeposit()
                ));
            }

            runOnUiThread(() -> {
                updateStatistics();
                currentFilter = "all";
                updateCardSelection();
                filteredContracts.clear();
                filteredContracts.addAll(allContracts);
                adapter.notifyDataSetChanged();
            });
        }).start();
    }

    private void updateStatistics() {
        int activeCount = 0;
        int expiredCount = 0;

        for (Contract contract : allContracts) {
            if (contract.isActive()) {
                activeCount++;
            } else {
                expiredCount++;
            }
        }

        tvActiveCount.setText(String.valueOf(activeCount));
        tvExpiredCount.setText(String.valueOf(expiredCount));
    }

    private void filterContracts(String query) {
        filteredContracts.clear();
        
        List<Contract> baseList = new ArrayList<>();
        
        // Apply status filter first
        if (currentFilter.equals("active")) {
            for (Contract contract : allContracts) {
                if (contract.isActive()) {
                    baseList.add(contract);
                }
            }
        } else if (currentFilter.equals("expired")) {
            for (Contract contract : allContracts) {
                if (!contract.isActive()) {
                    baseList.add(contract);
                }
            }
        } else {
            baseList.addAll(allContracts);
        }
        
        // Apply search filter
        if (query.isEmpty()) {
            filteredContracts.addAll(baseList);
        } else {
            String lowerQuery = query.toLowerCase();
            for (Contract contract : baseList) {
                if (contract.getTenantName().toLowerCase().contains(lowerQuery) ||
                    contract.getRoomNumber().toLowerCase().contains(lowerQuery) ||
                    contract.getContractCode().toLowerCase().contains(lowerQuery)) {
                    filteredContracts.add(contract);
                }
            }
        }
        
        adapter.notifyDataSetChanged();
    }

    private void applyFilter() {
        String searchQuery = etSearch.getText().toString();
        filterContracts(searchQuery);
    }

    @Override
    public void onEditClick(Contract contract) {
        Intent intent = new Intent(this, ContractDetailActivity.class);
        intent.putExtra("contract_id", contract.getId());
        intent.putExtra("is_active", contract.isActive());
        startActivity(intent);
    }

    @Override
    public void onItemClick(Contract contract) {
        Intent intent = new Intent(this, ContractDetailActivity.class);
        intent.putExtra("contract_id", contract.getId());
        intent.putExtra("is_active", contract.isActive());
        startActivity(intent);
    }
}
