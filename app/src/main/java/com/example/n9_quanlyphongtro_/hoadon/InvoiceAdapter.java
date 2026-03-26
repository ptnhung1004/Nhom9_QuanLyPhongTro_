package com.example.n9_quanlyphongtro_.hoadon;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.n9_quanlyphongtro_.R;

import java.text.DecimalFormat;
import java.util.List;

public class InvoiceAdapter extends RecyclerView.Adapter<InvoiceAdapter.ViewHolder> {

    private List<Invoice> invoiceList;
    private OnItemActionListener listener;

    public interface OnItemActionListener {
        void onTickClick(int position, Invoice invoice);
        void onTrashClick(int position, Invoice invoice);
    }

    public InvoiceAdapter(List<Invoice> invoiceList, OnItemActionListener listener) {
        this.invoiceList = invoiceList;
        this.listener = listener;
    }

    public void updateList(List<Invoice> newList) {
        this.invoiceList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_invoice, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Invoice invoice = invoiceList.get(position);

        // ĐỔ DỮ LIỆU THẬT VÀO GIAO DIỆN
        holder.tvCustomerName.setText(invoice.getCustomerName());
        holder.tvRoomInfo.setText("Phòng: " + invoice.getRoom() + "   " + invoice.getMonthYear());

        // Định dạng tiền tệ (VD: 3400000 -> 3.400.000)
        DecimalFormat formatter = new DecimalFormat("###,###,###");
        holder.tvTotalAmount.setText(formatter.format(invoice.getTotalAmount()) + " đ");

        // Đổi trạng thái hiển thị
        if (invoice.getStatus() == 0) { // Chưa thanh toán
            holder.tvStatus.setText("Chưa thanh toán");
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_unpaid);
            holder.btnTick.setVisibility(View.VISIBLE);
            holder.btnTrash.setVisibility(View.VISIBLE);
        } else if (invoice.getStatus() == 1) { // Đã thanh toán
            holder.tvStatus.setText("Đã thanh toán");
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_paid);
            // Ẩn nút tick và thùng rác
            holder.btnTick.setVisibility(View.GONE);
            holder.btnTrash.setVisibility(View.GONE);
        }

        // Bắt sự kiện click
        holder.btnTick.setOnClickListener(v -> listener.onTickClick(position, invoice));
        holder.btnTrash.setOnClickListener(v -> listener.onTrashClick(position, invoice));
    }

    @Override
    public int getItemCount() { return invoiceList.size(); }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvCustomerName, tvRoomInfo, tvStatus, tvTotalAmount;
        ImageView btnTick, btnTrash;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            // Ánh xạ ID từ item_invoice.xml
            tvCustomerName = itemView.findViewById(R.id.tvCustomerName);
            tvRoomInfo = itemView.findViewById(R.id.tvRoomInfo);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            tvTotalAmount = itemView.findViewById(R.id.tvTotalAmount);
            btnTick = itemView.findViewById(R.id.btnTick);
            btnTrash = itemView.findViewById(R.id.btnTrash);
        }
    }
}
