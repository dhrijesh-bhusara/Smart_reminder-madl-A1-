package com.student.assignmentplanner;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.hiten.smartreminder.R;
import java.util.List;

public class AssignmentRosterAdapter extends RecyclerView.Adapter<AssignmentRosterAdapter.AssignmentViewHolder> {

    private List<AssignmentEntity> rosterList;
    private Context context;

    public AssignmentRosterAdapter(List<AssignmentEntity> rosterList, Context context) {
        this.rosterList = rosterList;
        this.context = context;
    }

    @NonNull
    @Override
    public AssignmentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_assignment, parent, false);
        return new AssignmentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AssignmentViewHolder holder, int position) {
        AssignmentEntity assignment = rosterList.get(position);

        holder.tvSubjectName.setText(assignment.getSubjectName().toUpperCase());
        holder.tvAssignmentDesc.setText(assignment.getAssignmentDesc());
        holder.tvDueTime.setText(assignment.getDueTime());
        holder.tvStudyLoc.setText("LOC_ID: " + assignment.getStudyLocationPin());
        holder.tvCategoryTag.setText("#" + assignment.getCategory().toLowerCase());
    }

    @Override
    public int getItemCount() {
        return rosterList.size();
    }

    public static class AssignmentViewHolder extends RecyclerView.ViewHolder {
        TextView tvSubjectName, tvAssignmentDesc, tvDueTime, tvStudyLoc, tvCategoryTag;

        public AssignmentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSubjectName = itemView.findViewById(R.id.tvSubjectName);
            tvAssignmentDesc = itemView.findViewById(R.id.tvAssignmentDesc);
            tvDueTime = itemView.findViewById(R.id.tvDueTime);
            tvStudyLoc = itemView.findViewById(R.id.tvStudyLoc);
            tvCategoryTag = itemView.findViewById(R.id.tvCategoryTag);
        }
    }
}
