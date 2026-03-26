package com.example.n9_quanlyphongtro_;

import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

public class RoomAdapter extends RecyclerView.Adapter<RoomAdapter.RoomViewHolder> {

    public interface OnRoomDeleteListener {
        void onRoomDeleted();
    }

    public interface OnRoomEditListener {
        void onRoomEdit(Room room, int position);
    }

    private Context context;
    private List<Room> roomList;
    private List<Room> roomListFull; // For filtering
    private OnRoomDeleteListener deleteListener;
    private OnRoomEditListener editListener;

    public void setOnRoomEditListener(OnRoomEditListener listener) {
        this.editListener = listener;
    }

    public void setOnRoomDeleteListener(OnRoomDeleteListener listener) {
        this.deleteListener = listener;
    }

    public RoomAdapter(Context context, List<Room> roomList) {
        this.context = context;
        this.roomList = roomList;
        this.roomListFull = new ArrayList<>(roomList);
    }

    @NonNull
    @Override
    public RoomViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_room, parent, false);
        return new RoomViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RoomViewHolder holder, int position) {
        Room room = roomList.get(position);
        holder.tvRoomName.setText(room.getName());
        holder.tvRoomStatus.setText(room.getStatus());

        DecimalFormat formatter = new DecimalFormat("#,###");
        String formattedPrice = "$ " + formatter.format(room.getPrice()) + " đ/tháng";
        holder.tvRoomPrice.setText(formattedPrice);

        if (room.getStatus().equalsIgnoreCase("Đã thuê")) {
            holder.tvRoomStatus.setBackgroundResource(R.drawable.bg_status_green);
            holder.tvRoomStatus.setTextColor(ContextCompat.getColor(context, R.color.green_text));
            // Disable delete action
            holder.btnDelete.setEnabled(false);
            holder.btnDelete.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.gray_text)));
        } else {
            holder.tvRoomStatus.setBackgroundResource(R.drawable.bg_status_yellow);
            holder.tvRoomStatus.setTextColor(Color.parseColor("#B77B00")); // Dark yellow/brown text
            // Enable delete action
            holder.btnDelete.setEnabled(true);
            holder.btnDelete.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.red_icon)));
        }

        holder.btnEdit.setOnClickListener(v -> {
            if (editListener != null) {
                // Actually holder.getAdapterPosition() should be used instead of position 
                // but position is passed to onBindViewHolder.
                editListener.onRoomEdit(room, holder.getAdapterPosition());
            }
        });

        holder.btnDelete.setOnClickListener(v -> {
            showDeleteConfirmDialog(room);
        });
    }

    private void showDeleteConfirmDialog(Room room) {
        Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_confirm_delete);
        
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog.getWindow().setLayout(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );
        }

        TextView btnCancel = dialog.findViewById(R.id.btnCancel);
        TextView btnConfirm = dialog.findViewById(R.id.btnConfirm);

        btnCancel.setOnClickListener(v -> dialog.dismiss());
        btnConfirm.setOnClickListener(v -> {
            dialog.dismiss();
            showSuccessDialog();
            
            // Xóa phần tử khỏi danh sách và cập nhật UI
            roomList.remove(room);
            roomListFull.remove(room);
            notifyDataSetChanged();

            if (deleteListener != null) {
                deleteListener.onRoomDeleted();
            }
        });

        dialog.show();
    }

    private void showSuccessDialog() {
        Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_success_delete);

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            dialog.getWindow().setLayout(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );
        }

        dialog.show();

        // Auto dismiss after 1.5 seconds
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(() -> {
            if (dialog.isShowing()) {
                dialog.dismiss();
            }
        }, 1500);
    }

    @Override
    public int getItemCount() {
        return roomList.size();
    }

    // Filter by text search
    public void filter(String text) {
        roomList.clear();
        if (text.isEmpty()) {
            roomList.addAll(roomListFull);
        } else {
            text = text.toLowerCase();
            for (Room item : roomListFull) {
                if (item.getName().toLowerCase().contains(text)) {
                    roomList.add(item);
                }
            }
        }
        notifyDataSetChanged();
    }

    // Filter by status (Tổng, Đã thuê, Trống)
    public void filterByStatus(String statusText) {
        roomList.clear();
        if (statusText.equals("Tổng")) {
            roomList.addAll(roomListFull);
        } else {
            for (Room item : roomListFull) {
                if (item.getStatus().equalsIgnoreCase(statusText)) {
                    roomList.add(item);
                }
            }
        }
        notifyDataSetChanged();
    }

    public List<Room> getRoomListFull() {
        return roomListFull;
    }

    public void updateList(List<Room> newList) {
        roomListFull.clear();
        roomListFull.addAll(newList);
        roomList.clear();
        roomList.addAll(roomListFull);
        notifyDataSetChanged();
    }

    public static class RoomViewHolder extends RecyclerView.ViewHolder {
        TextView tvRoomName, tvRoomStatus, tvRoomPrice;
        ImageButton btnEdit, btnDelete;

        public RoomViewHolder(@NonNull View itemView) {
            super(itemView);
            tvRoomName = itemView.findViewById(R.id.tvRoomName);
            tvRoomStatus = itemView.findViewById(R.id.tvRoomStatus);
            tvRoomPrice = itemView.findViewById(R.id.tvRoomPrice);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
