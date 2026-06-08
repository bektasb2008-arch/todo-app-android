package com.example.todoapp;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Утилиты для работы с задачами
 */
public class TaskUtils {

    /**
     * Проверить валидность названия задачи
     */
    public static boolean isValidTaskTitle(String title) {
        return title != null && !title.trim().isEmpty() && title.length() <= 500;
    }

    /**
     * Форматировать дату в строку
     */
    public static String formatDate(long timestamp) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault());
        return sdf.format(new Date(timestamp));
    }

    /**
     * Получить количество дней с момента создания задачи
     */
    public static int getDaysSinceCreation(long createdDate) {
        long diff = System.currentTimeMillis() - createdDate;
        return (int) (diff / (1000 * 60 * 60 * 24));
    }

    /**
     * Получить статус задачи в виде строки
     */
    public static String getTaskStatus(boolean isCompleted) {
        return isCompleted ? "Завершено" : "В процессе";
    }

    /**
     * Обрезать длинный текст
     */
    public static String truncateText(String text, int maxLength) {
        if (text == null || text.length() <= maxLength) {
            return text;
        }
        return text.substring(0, maxLength) + "...";
    }
}
