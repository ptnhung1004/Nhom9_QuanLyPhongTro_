package com.example.n9_quanlyphongtro_;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.ExpenseViewHolder> {

    private List<Expense> expenseList;
    private OnExpenseStatusChangeListener listener;

    public interface OnExpenseStatusChangeListener {
        void onStatusChanged();
    }

    public ExpenseAdapter(List<Expense> expenseList, OnExpenseStatusChangeListener listener) {
        this.expenseList = expenseList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ExpenseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_expense, parent, false);
        return new ExpenseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ExpenseViewHolder holder, int position) {
        Expense expense = expenseList.get(position);
        holder.tvTitle.setText(expense.getTitle());
        holder.tvDate.setText(expense.getDate());
        holder.tvCategory.setText(expense.getCategory());
        holder.tvAmount.setText(expense.getAmount() + " đ");

        if (expense.isValid()) {
            holder.tvStatus.setText("Hợp lệ");
            holder.tvStatus.setTextColor(Color.parseColor("#4CAF50"));
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_green);
            holder.ivStatusCheck.setImageResource(R.drawable.ic_check_circle);
            holder.ivStatusCheck.setColorFilter(Color.parseColor("#4CAF50"));
            
            holder.tvTitle.setTextColor(Color.BLACK);
            holder.tvDate.setTextColor(Color.parseColor("#9E9E9E"));
            holder.tvAmount.setAlpha(1.0f);
        } else {
            holder.tvStatus.setText("Không hợp lệ");
            holder.tvStatus.setTextColor(Color.parseColor("#757575"));
            holder.tvStatus.setBackgroundResource(R.drawable.bg_status_gray);
            holder.ivStatusCheck.setImageResource(R.drawable.ic_close_circle);
            holder.ivStatusCheck.setColorFilter(Color.parseColor("#757575"));

            holder.tvTitle.setTextColor(Color.GRAY);
            holder.tvDate.setTextColor(Color.GRAY);
            holder.tvAmount.setAlpha(0.5f);
        }

        // Sự kiện khi nhấn vào icon bút chì (Edit)
        holder.btnEdit.setOnClickListener(v -> {
            Context context = v.getContext();
            Intent intent = new Intent(context, UpdateExpenseActivity.class);
            intent.putExtra("title", expense.getTitle());
            intent.putExtra("amount", expense.getAmount());
            intent.putExtra("date", expense.getDate());
            intent.putExtra("category", expense.getCategory());
            intent.putExtra("isValid", expense.isValid());
            context.startActivity(intent);
        });

        holder.ivStatusCheck.setOnClickListener(v -> {
            expense.setValid(!expense.isValid());
            notifyItemChanged(position);
            if (listener != null) listener.onStatusChanged();
        });
    }

    @Override
    public int getItemCount() {
        return expenseList.size();
    }

    public static class ExpenseViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDate, tvCategory, tvStatus, tvAmount;
        ImageView ivStatusCheck, btnEdit;

        public ExpenseViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvExpenseTitle);
            tvDate = itemView.findViewById(R.id.tvExpenseDate);
            tvCategory = itemView.findViewById(R.id.tvExpenseCategory);
            tvStatus = itemView.findViewById(R.id.tvExpenseStatus);
            tvAmount = itemView.findViewById(R.id.tvExpenseAmount);
            ivStatusCheck = itemView.findViewById(R.id.ivStatusCheck);
            btnEdit = itemView.findViewById(R.id.btnEdit);
        }
    }
}
