package com.example.n9_quanlyphongtro_;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface ContractDao {
    
    @Insert
    long insert(ContractEntity contract);
    
    @Update
    void update(ContractEntity contract);
    
    @Delete
    void delete(ContractEntity contract);
    
    @Query("SELECT * FROM contracts ORDER BY id DESC")
    List<ContractEntity> getAllContracts();
    
    @Query("SELECT * FROM contracts WHERE isActive = 1 ORDER BY id DESC")
    List<ContractEntity> getActiveContracts();
    
    @Query("SELECT * FROM contracts WHERE isActive = 0 ORDER BY id DESC")
    List<ContractEntity> getExpiredContracts();
    
    @Query("SELECT * FROM contracts WHERE id = :contractId")
    ContractEntity getContractById(int contractId);
    
    @Query("UPDATE contracts SET isActive = 0 WHERE id = :contractId")
    void terminateContract(int contractId);
}
