package com.example.help_please;

import android.app.AlertDialog;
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

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ProfileActivity extends AppCompatActivity {

    EditText profile_name, profile_pass, profile_email, profile_phone, profile_regdate;
    Button save_button, signout_button;
    ImageButton return_button;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.profile_wrap), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent import_id = getIntent();
        String id = import_id.getStringExtra("id");

        DatabaseHelper dbh = new DatabaseHelper(this);
        Cursor cursor = dbh.showDataUser();

        AlertDialog.Builder builderUsers = new AlertDialog.Builder(this);
        builderUsers.setTitle("Подтверждение");
        builderUsers.setMessage("Вы уверены, что хотите удалить ваш аккаунт?");

        builderUsers.setPositiveButton("Да", (dialog, which) -> {
            dbh.deleteUser( id );
            cursor.close();
            dbh.close();
            Intent intent = new Intent( ProfileActivity.this, MainActivity.class );
            startActivity(intent);
        });

        builderUsers.setNegativeButton("Нет", (dialog, which) -> {
            dialog.dismiss();
            Toast.makeText(this, "Отменено", Toast.LENGTH_SHORT).show();
        });


        return_button = findViewById(R.id.back_butt_login);
        save_button = findViewById(R.id.delete_account_button);
        signout_button = findViewById(R.id.signout_button);

        profile_name = findViewById(R.id.profile_username);
        profile_email = findViewById(R.id.profile_email);
        profile_phone = findViewById(R.id.profile_phone);
        profile_regdate = findViewById(R.id.profile_regdate);



        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Подтверждение");
        builder.setMessage("Вы уверены, что хотите выйти из аккаунта?");

        builder.setPositiveButton("Да", (dialog, which) -> {
            Intent intent = new Intent( ProfileActivity.this, MainActivity.class );
            startActivity(intent);
        });

        builder.setNegativeButton("Нет", (dialog, which) -> {
            dialog.dismiss();
            Toast.makeText(this, "Отменено", Toast.LENGTH_SHORT).show();
        });




        View.OnClickListener click = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (v.getId() == R.id.back_butt_login) {
                    Intent intent = new Intent( ProfileActivity.this, MainScreenActivity.class );
                    cursor.close();
                    dbh.close();
                    intent.putExtra( "id", id );
                    startActivity( intent );
                }
                else if (v.getId() == R.id.delete_account_button) {

                    AlertDialog dialog = builderUsers.create();
                    dialog.show();

                }
                else if (v.getId() == R.id.signout_button ) {
//                    Intent intent = new Intent( ProfileActivity.this, MainScreenActivity.class );

                    AlertDialog dialog1 = builder.create();
                    dialog1.show();

//                    startActivity( intent );
                }
            }
        };

        save_button.setOnClickListener(click);
        return_button.setOnClickListener(click);
        signout_button.setOnClickListener(click);


        if ( cursor.getCount() == 0 ) {
            profile_name.setText("ты лох");
            return;
        }

        while (cursor.moveToNext()) {

//            profile_name.setText( cursor.getCount() );
            if (cursor.getString(0).equals(id)) {

                String username = cursor.getString( 1 );
                profile_name.setText( username );
                profile_email.setText( cursor.getString(3) );
                profile_phone.setText( cursor.getString(4) );

//                String date1 = SimpleDateFormat( "HH:mm dd.MM.yyyy", cursor.getString(5) ) ;
                try {
                    SimpleDateFormat inputFormat = new SimpleDateFormat(
                    "EEE MMM dd HH:mm:ss zzz yyyy",
                    Locale.ENGLISH // Важно: английская локаль для английских названий дней/месяцев
                );

                // Парсим строку
                Date date = inputFormat.parse(cursor.getString(5));

                // Форматируем в нужный вид
                SimpleDateFormat outputFormat = new SimpleDateFormat(
                        "HH:mm dd.MM.yyyy",
                        Locale.getDefault()
                );

                    profile_regdate.setText( outputFormat.format(date) );
                } catch (Exception e) {
                    e.printStackTrace();
                    profile_regdate.setText( cursor.getString(5) );

                }

                break;
            }

            //

        }

    }
}