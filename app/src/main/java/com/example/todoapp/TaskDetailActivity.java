package com.example.todoapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Экран редактирования задачи
 */
public class TaskDetailActivity extends AppCompatActivity {

    private EditText titleInput;
    private EditText descriptionInput;
    private Button updateButton;
    private Button cancelButton;
    private TaskDatabase database;
    private Task currentTask;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_detail);

        initializeUI();
        loadTaskData();
    }

    /**
     * Инициализация UI элементов
     */
    private void initializeUI() {
        titleInput = findViewById(R.id.titleInput);
        descriptionInput = findViewById(R.id.descriptionInput);
        updateButton = findViewById(R.id.updateButton);
        cancelButton = findViewById(R.id.cancelButton);

        database = new TaskDatabase(this);

        updateButton.setOnClickListener(v -> updateTask());
        cancelButton.setOnClickListener(v -> finish());
    }

    /**
     * Загрузить данные задачи
     */
    private void loadTaskData() {
        Intent intent = getIntent();
        currentTask = (Task) intent.getSerializableExtra("task");

        if (currentTask != null) {
            titleInput.setText(currentTask.getTitle());
            descriptionInput.setText(currentTask.getDescription());
            setTitle("Редактировать задачу");
        } else {
            setTitle("Новая задача");
        }
    }

    /**
     * Обновить задачу
     */
    private void updateTask() {
        String newTitle = titleInput.getText().toString().trim();
        String newDescription = descriptionInput.getText().toString().trim();

        if (!TaskUtils.isValidTaskTitle(newTitle)) {
            Toast.makeText(this, "Введите корректное название задачи", Toast.LENGTH_SHORT).show();
            return;
        }

        if (currentTask != null) {
            currentTask.setTitle(newTitle);
            currentTask.setDescription(newDescription);

            int result = database.updateTask(currentTask);
            if (result > 0) {
                Toast.makeText(this, "Задача о��новлена", Toast.LENGTH_SHORT).show();
                setResult(RESULT_OK);
                finish();
            } else {
                Toast.makeText(this, "Ошибка при обновлении", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
