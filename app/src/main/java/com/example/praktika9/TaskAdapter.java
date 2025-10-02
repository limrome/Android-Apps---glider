package com.example.praktika9;

import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.BaseAdapter;
import java.util.List;

public class TaskAdapter extends BaseAdapter {
    private Context context;
    private List<Task> taskList;
    private DatabaseHelper dbHelper;

    public TaskAdapter(Context context, List<Task> taskList) {
        this.context = context;
        this.taskList = taskList;
        dbHelper = new DatabaseHelper(context);
    }

    @Override
    public int getCount() {
        return taskList.size();
    }

    @Override
    public Task getItem(int position) {
        return taskList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = convertView != null ? convertView : LayoutInflater.from(context).inflate(R.layout.item_task, parent, false);
        Task task = getItem(position);

        TextView taskTitle = view.findViewById(R.id.taskTitle);
        TextView taskDeadline = view.findViewById(R.id.taskDeadline);
        TextView taskCategory = view.findViewById(R.id.taskCategory);
        CheckBox taskComplete = view.findViewById(R.id.taskComplete);  // Здесь получаем CheckBox с id taskComplete

        taskTitle.setText(task.getTitle());
        taskDeadline.setText(task.getDeadline());
        taskCategory.setText(task.getCategory());
        taskComplete.setChecked(task.isCompleted());

        // Отмечаем задачу как завершенную
        taskComplete.setOnCheckedChangeListener((buttonView, isChecked) -> {
            task.setCompleted(isChecked);
            dbHelper.updateTask(task);
            notifyDataSetChanged();
        });

        // Если задача завершена, вычеркнуть ее
        if (task.isCompleted()) {
            taskTitle.setPaintFlags(taskTitle.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            taskTitle.setPaintFlags(taskTitle.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
        }

        return view;
    }

}
