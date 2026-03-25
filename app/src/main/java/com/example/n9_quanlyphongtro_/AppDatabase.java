package com.example.n9_quanlyphongtro_;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {ContractEntity.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    
    private static AppDatabase instance;
    
    public abstract ContractDao contractDao();
    
    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    "room_rental_db")
                    .allowMainThreadQueries() // For simplicity, in production use background threads
                    .build();
            
            // Insert sample data if database is empty
            if (instance.contractDao().getAllContracts().isEmpty()) {
                insertSampleData(instance);
            }
        }
        return instance;
    }
    
    private static void insertSampleData(AppDatabase db) {
        ContractDao dao = db.contractDao();
        
        dao.insert(new ContractEntity("Nguyễn Thị Ny", "P101", "HD000001",
                "1/2/2025", "31/1/2026", "3.200.000", 1, true,
                "0901234567", "123 Đường ABC, Quận 1, TP.HCM", "001234567890", "6.400.000"));
        
        dao.insert(new ContractEntity("Phan Thị Nhung", "P102", "HD000002",
                "1/1/2026", "31/12/2027", "3.000.000", 2, true,
                "0838362871", "19 Tôn Thất Thiệp, Ngũ Hành Sơn, Đà Nẵng", "00123453456", "6.000.000"));
        
        dao.insert(new ContractEntity("Lê Thị Hoài Thương", "P104", "HD000005",
                "1/2/2025", "31/1/2026", "3.200.000", 1, false,
                "0912345678", "456 Đường XYZ, Quận 3, TP.HCM", "001234567891", "6.400.000"));
        
        dao.insert(new ContractEntity("Trần Văn An", "P105", "HD000006",
                "1/1/2025", "31/12/2025", "3.000.000", 2, false,
                "0923456789", "789 Đường DEF, Quận 5, TP.HCM", "001234567892", "6.000.000"));
    }
}
