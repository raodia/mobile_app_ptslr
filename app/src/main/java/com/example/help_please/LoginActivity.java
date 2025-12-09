package com.example.help_please;

import android.content.Intent;
import android.database.Cursor;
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

public class LoginActivity extends AppCompatActivity {

    ImageButton backButt;
    Button loginButt;
    EditText login, password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.login_wrap), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        DatabaseHelper mydb = DatabaseHelper.getInstance(this);

        backButt = findViewById(R.id.back_butt_login);
        loginButt = findViewById(R.id.loginButt);

        login = findViewById(R.id.login_username_input);
        password = findViewById(R.id.login_password_input);

        //Cursor cursor = mydb.showDataUser();

        View.OnClickListener click = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (v.getId() == R.id.back_butt_login) {
                    Intent intent = new Intent( LoginActivity.this, MainActivity.class );
                    startActivity( intent );
                } else if (v.getId() == R.id.loginButt) {

                    Cursor cursor1 = mydb.showDataUser();

                        while (cursor1.moveToNext()) {
                            if (login.getText().toString().equals(cursor1.getString(1))) {
                                if (password.getText().toString().equals(cursor1.getString(2))) {
                                    Intent intent = new Intent(LoginActivity.this, MainScreenActivity.class);
                                    intent.putExtra("id", cursor1.getString(0));

                                    startActivity(intent);
                                    cursor1.close();
                                    return;

                                } else {
                                    Toast.makeText(LoginActivity.this, "Введён неверный пароль", Toast.LENGTH_SHORT).show();
                                    return;
                                    //cursor1.close();
                                    //return;

                                }
                            }

                        }

                        Toast.makeText(LoginActivity.this, "Такого пользователя не существует", Toast.LENGTH_SHORT).show();
                    }
                }
        };

        backButt.setOnClickListener( click );
        loginButt.setOnClickListener( click );

    }
}