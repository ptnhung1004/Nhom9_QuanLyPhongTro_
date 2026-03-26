package com.example.n9_quanlyphongtro_;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

import java.util.ArrayList;
import java.util.List;

public class RoomManagementActivity extends AppCompatActivity {

    private RecyclerView rvRooms;
    private RoomAdapter adapter;
    private List<Room> roomList;

    private EditText etSearch;
    private ImageButton btnBack, btnAdd;
    private CardView cardTotal, cardRented, cardEmpty;
    private TextView tvTotalCount, tvRentedCount, tvEmptyCount;

    private ActivityResultLauncher<Intent> addRoomLauncher;
    private ActivityResultLauncher<Intent> editRoomLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_room_management);

        addRoomLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Intent data = result.getData();
                        String name = data.getStringExtra("roomName");
                        String status = data.getStringExtra("roomStatus");
                        double price = data.getDoubleExtra("roomPrice", 0.0);
                        String id = String.valueOf(System.currentTimeMillis());

                        Room newRoom = new Room(id, name, status, price);
                        roomList.add(newRoom);
                        adapter.updateList(roomList);
                        updateStatistics();
                    }
                });

        editRoomLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Intent data = result.getData();
                        String roomId = data.getStringExtra("roomId");
                        String name = data.getStringExtra("roomName");
                        String status = data.getStringExtra("roomStatus");
                        double price = data.getDoubleExtra("roomPrice", 0.0);

                        for (int i = 0; i < roomList.size(); i++) {
                            if (roomList.get(i).getId().equals(roomId)) {
                                Room updatedRoom = roomList.get(i);
                                updatedRoom.setName(name);
                                updatedRoom.setStatus(status);
                                updatedRoom.setPrice(price);
                                break;
                            }
                        }
                        adapter.updateList(roomList);
                        updateStatistics();
                    }
                });

        initViews();
        setupRecyclerView();
        loadMockData();
        setupListeners();
    }

    private void initViews() {
        rvRooms = findViewById(R.id.rvRooms);
        etSearch = findViewById(R.id.etSearch);
        btnBack = findViewById(R.id.btnBack);
        btnAdd = findViewById(R.id.btnAdd);

        cardTotal = findViewById(R.id.cardTotal);
        cardRented = findViewById(R.id.cardRented);
        cardEmpty = findViewById(R.id.cardEmpty);

        tvTotalCount = findViewById(R.id.tvTotalCount);
        tvRentedCount = findViewById(R.id.tvRentedCount);
        tvEmptyCount = findViewById(R.id.tvEmptyCount);
    }

    private void setupRecyclerView() {
        roomList = new ArrayList<>();
        adapter = new RoomAdapter(this, roomList);
        adapter.setOnRoomDeleteListener(() -> {
            updateStatistics();
        });
        adapter.setOnRoomEditListener((room, position) -> {
            Intent intent = new Intent(RoomManagementActivity.this, EditRoomActivity.class);
            intent.putExtra("roomId", room.getId());
            intent.putExtra("roomName", room.getName());
            intent.putExtra("roomPrice", room.getPrice());
            intent.putExtra("roomStatus", room.getStatus());
            editRoomLauncher.launch(intent);
        });
        rvRooms.setLayoutManager(new LinearLayoutManager(this));
        rvRooms.setAdapter(adapter);
    }

    private void loadMockData() {
        roomList.add(new Room("1", "P101", "Đã thuê", 3000000));
        roomList.add(new Room("2", "P102", "Còn trống", 3500000));
        roomList.add(new Room("3", "P103", "Đã thuê", 3200000));
        roomList.add(new Room("4", "P104", "Còn trống", 3000000));

        adapter.updateList(roomList);
        updateStatistics();
    }

    private void updateStatistics() {
        int total = adapter.getRoomListFull().size();
        int rented = 0;
        int empty = 0;

        // In a real app we would use data from the full list instead of filtered list
        for (Room r : adapter.getRoomListFull()) {
            if (r.getStatus().equalsIgnoreCase("Đã thuê")) {
                rented++;
            } else {
                empty++;
            }
        }

        tvTotalCount.setText(String.valueOf(total));
        tvRentedCount.setText(String.valueOf(rented));
        tvEmptyCount.setText(String.valueOf(empty));
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());

        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(RoomManagementActivity.this, AddRoomActivity.class);
            addRoomLauncher.launch(intent);
        });

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.filter(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        cardTotal.setOnClickListener(v -> {
            resetCardBackgrounds();
            cardTotal.setCardBackgroundColor(ContextCompat.getColor(this, R.color.card_bg_chutro));
            adapter.filterByStatus("Tổng");
        });

        cardRented.setOnClickListener(v -> {
            resetCardBackgrounds();
            cardRented.setCardBackgroundColor(ContextCompat.getColor(this, R.color.card_bg_chutro));
            adapter.filterByStatus("Đã thuê");
        });

        cardEmpty.setOnClickListener(v -> {
            resetCardBackgrounds();
            cardEmpty.setCardBackgroundColor(ContextCompat.getColor(this, R.color.card_bg_chutro));
            adapter.filterByStatus("Còn trống");
        });
    }

    private void resetCardBackgrounds() {
        cardTotal.setCardBackgroundColor(ContextCompat.getColor(this, android.R.color.white));
        cardRented.setCardBackgroundColor(ContextCompat.getColor(this, android.R.color.white));
        cardEmpty.setCardBackgroundColor(ContextCompat.getColor(this, android.R.color.white));
    }
}
