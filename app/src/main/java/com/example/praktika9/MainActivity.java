
package com.example.praktika9;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    DatabaseHelper dbHelper;
    TaskAdapter adapter;
    List<Task> taskList;
    EditText editTitle, editDeadline, editCategory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);
        taskList = dbHelper.getAllTasks();

        editTitle = findViewById(R.id.editTextTitle);
        editDeadline = findViewById(R.id.editTextDeadline);
        editCategory = findViewById(R.id.editTextCategory);
        Button buttonAdd = findViewById(R.id.buttonAdd);
        ListView listView = findViewById(R.id.listViewTasks);

        adapter = new TaskAdapter(this, taskList);
        listView.setAdapter(adapter);

        // Открытие календаря при клике на поле "Дедлайн"
        editDeadline.setOnClickListener(v -> showDatePicker());

        buttonAdd.setOnClickListener(v -> {
            dbHelper.addTask(editTitle.getText().toString(), editDeadline.getText().toString(), editCategory.getText().toString());
            taskList.clear();
            taskList.addAll(dbHelper.getAllTasks());
            adapter.notifyDataSetChanged();

            // Очищаем поля ввода
            editTitle.setText("");
            editDeadline.setText("");
            editCategory.setText("");
        });

        // Обработчик нажатия на элемент списка для редактирования
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Task taskToEdit = taskList.get(position);
            editTitle.setText(taskToEdit.getTitle());
            editDeadline.setText(taskToEdit.getDeadline());
            editCategory.setText(taskToEdit.getCategory());

            // Изменяем кнопку для обновления задачи
            buttonAdd.setText("Обновить");
            buttonAdd.setOnClickListener(v -> {
                taskToEdit.setTitle(editTitle.getText().toString());
                taskToEdit.setDeadline(editDeadline.getText().toString());
                taskToEdit.setCategory(editCategory.getText().toString());

                // Обновляем задачу в базе данных
                dbHelper.updateTask(taskToEdit);

                // Обновляем список задач
                taskList.clear();
                taskList.addAll(dbHelper.getAllTasks());
                adapter.notifyDataSetChanged();

                // Очищаем поля ввода и возвращаем текст на "Добавить"
                editTitle.setText("");
                editDeadline.setText("");
                editCategory.setText("");
                buttonAdd.setText("Добавить");
            });
        });
    }


    private void showDatePicker() {
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, selectedYear, selectedMonth, selectedDay) -> {
                    // Форматируем дату в "ДД.ММ.ГГГГ"
                    String selectedDate = String.format("%02d.%02d.%d", selectedDay, selectedMonth + 1, selectedYear);
                    editDeadline.setText(selectedDate);

                    // Показываем TimePicker после выбора даты
                    showTimePicker(selectedYear, selectedMonth, selectedDay);
                },
                year, month, day
        );
        datePickerDialog.show();
    }

    private void showTimePicker(int year, int month, int day) {
        final Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(
                this,
                (view, selectedHour, selectedMinute) -> {
                    // Форматируем время в "ЧЧ:ММ"
                    String selectedTime = String.format("%02d:%02d", selectedHour, selectedMinute);
                    String selectedDateTime = editDeadline.getText().toString() + " " + selectedTime;
                    editDeadline.setText(selectedDateTime);
                },
                hour, minute, true
        );
        timePickerDialog.show();
    }
}
