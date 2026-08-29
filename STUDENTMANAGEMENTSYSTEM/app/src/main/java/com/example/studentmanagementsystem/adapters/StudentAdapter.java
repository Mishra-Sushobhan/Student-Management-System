package com.example.studentmanagementsystem.adapters;

import android.content.Context;
import android.view.*;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.example.studentmanagementsystem.R;
import com.example.studentmanagementsystem.models.StudentModel;

import java.util.List;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.ViewHolder> {

    Context context;
    List<StudentModel> list;

    public StudentAdapter(Context context, List<StudentModel> list) {
        this.context = context;
        this.list = list;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, rollNo, cgpa, attendance;

        public ViewHolder(View view) {
            super(view);
            name = view.findViewById(R.id.name);
            rollNo = view.findViewById(R.id.rollNo);
            cgpa = view.findViewById(R.id.cgpa);
            attendance = view.findViewById(R.id.attendance);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.student_item, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        StudentModel s = list.get(position);

        holder.name.setText(s.getName());
        holder.rollNo.setText("Roll: " + s.getRollNo());
        holder.cgpa.setText("CGPA: " + s.getCgpa());
        holder.attendance.setText("Attendance: " + s.getAttendance() + "%");
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}