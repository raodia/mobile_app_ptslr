package com.example.help_please;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class AddRecordActivity extends AppCompatActivity {

    ImageButton return_butt;
    Button save_record_butt;
    EditText header, description;
    DatabaseHelper dbh = new DatabaseHelper(this);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_record);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.adding_wrap), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        return_butt = findViewById(R.id.back_butt_login);
        header = findViewById(R.id.header_edit);
        description = findViewById(R.id.main_text_edit);
        save_record_butt = findViewById(R.id.save_record_button);

        View.OnClickListener click = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (v.getId() == R.id.back_butt_login) {
                    Intent intent = new Intent(AddRecordActivity.this, MainScreenActivity.class);
                    startActivity(intent);
                }
                else if (v.getId() == R.id.save_record_button) {
                    if (header.getText().toString().trim().isEmpty() || description.getText().toString().trim().isEmpty() ) {
                        Toast.makeText(AddRecordActivity.this, "Пожалуйста, введите текст", Toast.LENGTH_SHORT).show();
                    } else {
                        String get_data = getIntent().getStringExtra("id");
                        dbh.insertRecord(get_data, header.getText().toString(), description.getText().toString());
                        Intent intent = new Intent(AddRecordActivity.this, MainScreenActivity.class);
                        intent.putExtra("id", get_data);
                        startActivity(intent);
                    }
                }
            }
        };

        return_butt.setOnClickListener(click);
        save_record_butt.setOnClickListener(click);

    }
}
