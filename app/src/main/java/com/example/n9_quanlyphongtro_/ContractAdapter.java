package com.example.n9_quanlyphongtro_;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ContractAdapter extends RecyclerView.Adapter<ContractAdapter.ContractViewHolder> {

    private List<Contract> contracts;
    private OnContractClickListener listener;

    public interface OnContractClickListener {
        void onEditClick(Contract contract);
        void onItemClick(Contract contract);
    }

    public ContractAdapter(List<Contract> contracts, OnContractClickListener listener) {
        this.contracts = contracts;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ContractViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_contract, parent, false);
        return new ContractViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContractViewHolder holder, int position) {
        Contract contract = contracts.get(position);
        holder.bind(contract, listener);
    }

    @Override
    public int getItemCount() {
        return contracts.size();
    }

    public void updateContracts(List<Contract> newContracts) {
        this.contracts = newContracts;
        notifyDataSetChanged();
    }

    static class ContractViewHolder extends RecyclerView.ViewHolder {
        TextView tvTenantName, tvRoomNumber, tvStatus, tvContractCode;
        TextView tvContractPeriod, tvRentPrice, tvTenantCount;
        ImageButton btnEdit;

        public ContractViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTenantName = itemView.findViewById(R.id.tvTenantName);
            tvRoomNumber = itemView.findViewById(R.id.tvRoomNumber);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            tvContractCode = itemView.findViewById(R.id.tvContractCode);
            tvContractPeriod = itemView.findViewById(R.id.tvContractPeriod);
            tvRentPrice = itemView.findViewById(R.id.tvRentPrice);
            tvTenantCount = itemView.findViewById(R.id.tvTenantCount);
            btnEdit = itemView.findViewById(R.id.btnEdit);
        }

        public void bind(Contract contract, OnContractClickListener listener) {
            tvTenantName.setText(contract.getTenantName());
            tvRoomNumber.setText("Phòng: " + contract.getRoomNumber());
            tvContractCode.setText("Mã hợp đồng: " + contract.getContractCode());
            tvContractPeriod.setText(contract.getStartDate() + " - " + contract.getEndDate());
            tvRentPrice.setText(contract.getRentPrice() + " đ/tháng");
            tvTenantCount.setText(contract.getTenantCount() + " người");

            if (contract.isActive()) {
                tvStatus.setText("Còn hiệu lực");
                tvStatus.setBackgroundResource(R.drawable.bg_status_active);
            } else {
                tvStatus.setText("Đã kết thúc");
                tvStatus.setBackgroundResource(R.drawable.bg_status_expired);
            }

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onItemClick(contract);
                }
            });

            btnEdit.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onEditClick(contract);
                }
            });
        }
    }
}
