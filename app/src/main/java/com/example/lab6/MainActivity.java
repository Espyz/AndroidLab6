package com.example.lab6;

import android.app.Dialog;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        SQLiteDatabase db = getBaseContext().openOrCreateDatabase("app.db", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS foods (id INTEGER, value TEXT, description TEXT, price REAL, UNIQUE(id))");
        db.execSQL("INSERT OR IGNORE INTO foods VALUES (1, 'Персик', 'Сладкий фрукт, цена за кг', 249.99), (2, 'Картофель', 'Овощ, цена за кг', 49.99), (3, 'Хлеб', 'Хлебное изделие, цена за 1 шт', 37.99);");
        db.execSQL("CREATE TABLE IF NOT EXISTS clothes (id INTEGER, value TEXT, description TEXT, price REAL, UNIQUE(id))");
        db.execSQL("INSERT OR IGNORE INTO clothes VALUES (1, 'Платье', 'Красное шелковое платье', 4499.99), (2, 'Кепка', 'Синяя кепка с надписью \"Bulls\"', 1449.99), (3, 'Кроссовки', 'Кроссовки Nike', 13499.99);");
        db.execSQL("CREATE TABLE IF NOT EXISTS toys (id INTEGER, value TEXT, description TEXT, price REAL, UNIQUE(id))");
        db.execSQL("INSERT OR IGNORE INTO toys VALUES (1, 'Автомобиль', 'Пластиковая машинка, 10см', 549.99), (2, 'Пистолет', 'Игрушечный пистолет, пульки в комплект не входят', 849.99), (3, 'Пульки', 'Патроны для пластикового пистолета', 37.99);");

        Button foodButton = findViewById(R.id.food);

        final Dialog foodsDialog = new Dialog(MainActivity.this);
        foodsDialog.setContentView(R.layout.foods_layout);

        foodButton.setOnClickListener(v -> {
            SQLiteDatabase db1 = getBaseContext().openOrCreateDatabase("app.db", MODE_PRIVATE, null);
            Cursor query = db1.rawQuery("SELECT * FROM foods;", null);
            TextView textView = foodsDialog.findViewById(R.id.textView);
            textView.setText("");
            while (query.moveToNext()) {
                String value = query.getString(1);
                String description = query.getString(2);
                float price = query.getFloat(3);
                textView.append(" Товар: " + value + "\n Описание: " + description + "\n Цена: " + price + "\n\n\n");
            }

            query.close();
            db1.close();

            foodsDialog.show();
        });

        Button clothesButton = findViewById(R.id.clothes);

        final Dialog clothesDialog = new Dialog(MainActivity.this);
        clothesDialog.setContentView(R.layout.clothes_layout);

        clothesButton.setOnClickListener(v -> {
            SQLiteDatabase db1 = getBaseContext().openOrCreateDatabase("app.db", MODE_PRIVATE, null);
            Cursor query = db1.rawQuery("SELECT * FROM clothes;", null);
            TextView textView = clothesDialog.findViewById(R.id.textView);
            textView.setText("");
            while (query.moveToNext()) {
                String value = query.getString(1);
                String description = query.getString(2);
                float price = query.getFloat(3);
                textView.append(" Товар: " + value + "\n Описание: " + description + "\n Цена: " + price + "\n\n\n");
            }

            query.close();
            db1.close();

            clothesDialog.show();
        });

        Button toysButton = findViewById(R.id.toy);

        final Dialog toysDialog = new Dialog(MainActivity.this);
        toysDialog.setContentView(R.layout.foods_layout);

        toysButton.setOnClickListener(v -> {
            SQLiteDatabase db1 = getBaseContext().openOrCreateDatabase("app.db", MODE_PRIVATE, null);
            Cursor query = db1.rawQuery("SELECT * FROM toys;", null);
            TextView textView = toysDialog.findViewById(R.id.textView);
            textView.setText("");
            while (query.moveToNext()) {
                String value = query.getString(1);
                String description = query.getString(2);
                float price = query.getFloat(3);
                textView.append(" Товар: " + value + "\n Описание: " + description + "\n Цена: " + price + "\n\n\n");
            }

            query.close();
            db1.close();

            toysDialog.show();
        });

        db.close();
    }
}