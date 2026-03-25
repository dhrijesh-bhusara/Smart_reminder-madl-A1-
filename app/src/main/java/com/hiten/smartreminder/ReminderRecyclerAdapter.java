package com.hiten.smartreminder;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ReminderRecyclerAdapter extends RecyclerView.Adapter<ReminderRecyclerAdapter.ReminderViewHolder> {

    private List<ReminderModel> reminderList;
    private Context context;

    public ReminderRecyclerAdapter(List<ReminderModel> reminderList, Context context) {
        this.reminderList = reminderList;
        this.context = context;
    }

    @NonNull
    @Override
    public ReminderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_reminder, parent, false);
        return new ReminderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReminderViewHolder holder, int position) {
        ReminderModel reminder = reminderList.get(position);

        holder.tvTitle.setText(reminder.getTitle());
        holder.tvDescription.setText(reminder.getDescription());
        holder.tvTime.setText(reminder.getTime());
        holder.tvLocation.setText("📍 " + reminder.getLocation());
        holder.tvCategory.setText(reminder.getCategory().toUpperCase());
        holder.tvPriority.setText(reminder.getPriority().toUpperCase());

        // Dynamic Priority Coloring (UPS Feature)
        String priority = reminder.getPriority().toLowerCase();
        int priorityColor;
        if (priority.contains("high")) {
            priorityColor = ContextCompat.getColor(context, R.color.priority_high);
        } else if (priority.contains("med")) {
            priorityColor = ContextCompat.getColor(context, R.color.priority_medium);
        } else {
            priorityColor = ContextCompat.getColor(context, R.color.priority_low);
        }
        holder.priorityIndicator.setBackgroundTintList(ColorStateList.valueOf(priorityColor));

        // Refined Category Coloring
        String cat = reminder.getCategory().toLowerCase();
        int bgColor, textColor;

        if (cat.contains("work") || cat.contains("pro") || cat.contains("office")) {
            bgColor = ContextCompat.getColor(context, R.color.cat_work);
            textColor = ContextCompat.getColor(context, R.color.cat_work_text);
        } else if (cat.contains("pers") || cat.contains("home") || cat.contains("life")) {
            bgColor = ContextCompat.getColor(context, R.color.cat_personal);
            textColor = ContextCompat.getColor(context, R.color.cat_personal_text);
        } else {
            bgColor = ContextCompat.getColor(context, R.color.cat_other);
            textColor = ContextCompat.getColor(context, R.color.cat_other_text);
        }

        holder.tvCategory.setBackgroundTintList(ColorStateList.valueOf(bgColor));
        holder.tvCategory.setTextColor(textColor);
    }

    @Override
    public int getItemCount() {
        return reminderList.size();
    }

    public static class ReminderViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvDescription, tvTime, tvLocation, tvCategory, tvPriority;
        View priorityIndicator;

        public ReminderViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvTime = itemView.findViewById(R.id.tvTime);
            tvLocation = itemView.findViewById(R.id.tvLocation);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvPriority = itemView.findViewById(R.id.tvPriority);
            priorityIndicator = itemView.findViewById(R.id.priorityIndicator);
        }
    }
}
