package com.example.todoapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.snackbar.Snackbar;

import java.util.List;

/**
 * Главный экран приложения - список задач
 */
public class MainActivity extends AppCompatActivity implements TaskAdapter.TaskAdapterListener {

    private RecyclerView recyclerView;
    private TaskAdapter adapter;
    private TaskDatabase database;
    private List<Task> taskList;
    private EditText taskInput;
    private Button addButton;

    private static final int REQUEST_CODE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initializeUI();
        loadTasks();
    }

    /**
     * Инициализация UI элементов
     */
    private void initializeUI() {
        recyclerView = findViewById(R.id.recyclerView);
        taskInput = findViewById(R.id.taskInput);
        addButton = findViewById(R.id.addButton);

        database = new TaskDatabase(this);
        taskList = database.getAllTasks();

        adapter = new TaskAdapter(taskList, this, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        addButton.setOnClickListener(v -> addTask());
    }

    /**
     * Добавить новую задачу
     */
    private void addTask() {
        String taskTitle = taskInput.getText().toString().trim();

        if (!TaskUtils.isValidTaskTitle(taskTitle)) {
            Toast.makeText(this, "Введите корректное название задачи", Toast.LENGTH_SHORT).show();
            return;
        }

        Task newTask = new Task(taskTitle);
        long id = database.addTask(newTask);

        if (id != -1) {
            newTask.setId((int) id);
            taskList.add(0, newTask);
            adapter.notifyItemInserted(0);
            taskInput.setText("");
            showSnackbar("Задача добавлена");
        } else {
            Toast.makeText(this, "Ошибка при добавлении задачи", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Загрузить все задачи из БД
     */
    private void loadTasks() {
        taskList = database.getAllTasks();
        if (adapter != null) {
            adapter.updateList(taskList);
        }
    }

    @Override
    public void onTaskClick(Task task) {
        Intent intent = new Intent(this, TaskDetailActivity.class);
        intent.putExtra("task", task);
        startActivityForResult(intent, REQUEST_CODE);
    }

    @Override
    public void onTaskDelete(Task task) {
        showDeleteConfirmation(task);
    }

    /**
     * Показать диалог подтверждения удаления
     */
    private void showDeleteConfirmation(Task task) {
        new AlertDialog.Builder(this)
                .setTitle("Удалить задачу?")
                .setMessage("Вы уверены, что хотите удалить: " + task.getTitle() + "?")
                .setPositiveButton("Удалить", (dialog, which) -> {
                    database.deleteTask(task.getId());
                    taskList.remove(task);
                    adapter.notifyDataSetChanged();
                    showSnackbar("Задача удалена");
                })
                .setNegativeButton("Отмена", null)
                .show();
    }

    /**
     * Показать Snackbar сообщение
     */
    private void showSnackbar(String message) {
        Snackbar.make(recyclerView, message, Snackbar.LENGTH_SHORT).show();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CODE && resultCode == RESULT_OK) {
            loadTasks();
            showSnackbar("Задача обновлена");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTasks();
    }
}
