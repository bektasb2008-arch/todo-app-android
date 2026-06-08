# 📱 Todo App - Android Приложение

**Список задач** - мобильное приложение для управления повседневными задачами

## 🎯 Функциональность

✅ Создание новых задач  
✅ Редактирование существующих задач  
✅ Удаление задач  
✅ Сохранение данных в SQLite  
✅ Валидация пользовательского ввода  
✅ Уведомления через Toast и Snackbar  
✅ Навигация между экранами через Intent  
✅ RecyclerView для отображения списка  
✅ Сохранение данных после перезапуска  

## 📋 Требования

- Android Studio 4.0 или выше
- Java 8 или выше
- Android SDK 24 (API уровень минимум)
- Gradle 7.0 или выше

## 🚀 Установка и запуск

1. Клонируйте репозиторий:
```bash
git clone https://github.com/bektasb2008-arch/todo-app-android.git
cd todo-app-android
```

2. Откройте проект в Android Studio

3. Синхронизируйте Gradle файлы

4. Запустите приложение на эмуляторе или физическом устройстве

## 📁 Структура проекта

```
app/src/main/
├── java/com/example/todoapp/
│   ├── Task.java                 # Модель данных
│   ├── TaskDatabase.java         # Работа с БД
│   ├── MainActivity.java          # Главный экран
│   ├── TaskDetailActivity.java   # Редактирование
│   ├── TaskAdapter.java          # Адаптер RecyclerView
│   └── TaskUtils.java            # Утилиты
├── res/
│   ├── layout/
│   │   ├── activity_main.xml
│   │   ├── activity_task_detail.xml
│   │   └── item_task.xml
│   ├── values/
│   │   ├── strings.xml
│   │   ├── colors.xml
│   │   └── dimens.xml
│   └── AndroidManifest.xml
```

## 🎨 Особенности реализации

### Компоненты:
- **EditText** - для ввода задач
- **Button** - для добавления и редактирования
- **TextView** - для отображения текста
- **RecyclerView** - для списка задач

### Хранилище:
- **SQLite** - локальное хранилище данных
- **SharedPreferences** - для небольших настроек

### Архитектура:
- **Model** - Task.java
- **Database** - TaskDatabase.java
- **UI** - MainActivity, TaskDetailActivity
- **Adapter** - TaskAdapter.java

## 📝 Использование

### Добавление задачи:
1. Нажмите кнопку "Добавить задачу"
2. Введите текст задачи
3. Нажмите "Сохранить"

### Редактирование:
1. Нажмите на задачу в списке
2. Измените текст
3. Нажмите "Обновить"

### Удаление:
1. Свайп влево/вправо по задаче
2. Или нажмите кнопку удаления

## 🧪 Тестирование

Приложение протестировано на:
- Android 6.0 (API 24)
- Android 10 (API 29)
- Android 14 (API 34)

## 📧 Автор

bektasb2008-arch

## 📄 Лицензия

MIT License
