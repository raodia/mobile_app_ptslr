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

public class RegistrationActivity extends AppCompatActivity {

    Button reg_button;
    ImageButton back_button;

    EditText name, pass, passrep, email, phone;

    DatabaseHelper mydb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registration);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.reg_layout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        mydb = new DatabaseHelper(this);

        name = findViewById(R.id.username_input_reg);
        pass = findViewById(R.id.password_input_reg);
        passrep = findViewById(R.id.password_input_second_reg);
        email = findViewById(R.id.email_input_reg);
        phone = findViewById(R.id.phone_input_reg);

        View.OnClickListener click = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (v.getId() == R.id.regButt) {

                    String phoneRegex = "^((\\+7|7|8)+([0-9]){10})$";
                    Cursor db = mydb.showDataUser();


                    if ( name.getText().toString().trim().isEmpty() ||
                            pass.getText().toString().trim().isEmpty() ||
                            passrep.getText().toString().trim().isEmpty() ||
                            phone.getText().toString().trim().isEmpty() ||
                            email.getText().toString().trim().isEmpty()
                    )
                    {
                        Toast.makeText(RegistrationActivity.this, "Не оставляйте поля пустыми!", Toast.LENGTH_SHORT).show();
                    } else if ( !pass.getText().toString().trim().equals(passrep.getText().toString().trim()) ) {
                        Toast.makeText(RegistrationActivity.this, "Пароли не совпадают, попробуйте ещё раз. "+ pass.getText().toString().trim() + " " + passrep.getText().toString().trim() , Toast.LENGTH_SHORT).show();
                        pass.setText("");
                        passrep.setText("");
                    } else if ( email.getText().toString().split("@").length != 2 ||
                            email.getText().toString().split("@")[1].split(".").length == 1
                    ) {
                        Toast.makeText(RegistrationActivity.this, "Введён некорректный email", Toast.LENGTH_SHORT).show();

                    } else if ( !(String.join("", phone.getText().toString().split(" ")).matches( phoneRegex ) ) ) {
                        Toast.makeText(RegistrationActivity.this, "Введён некорректный номер телефона", Toast.LENGTH_SHORT).show();

                    }

                    else {

                        // else if ( name.getText().toString().trim() )
                        // TODO нужна проверка на то, существует ли такой пользователь в БД
                        // TODO проверить на наличие такого имейла в БД
                        Intent intent = new Intent( RegistrationActivity.this, MainScreenActivity.class );

                        int id = db.getCount();
                        boolean isInserted = mydb.insertUser( name.getText().toString(), pass.getText().toString(), email.getText().toString(), phone.getText().toString() );

                        if (isInserted) {
                            Toast.makeText(RegistrationActivity.this, "Данные отправлены", Toast.LENGTH_SHORT).show();

                            intent.putExtra( "id", id );

                            startActivity( intent );
                            db.close();
                        }
                        else {
                            Toast.makeText(RegistrationActivity.this, "Данные не отправлены", Toast.LENGTH_SHORT).show();
                        }

                    }

                } else if (v.getId() == R.id.back_butt_login) {
                    Intent intent = new Intent( RegistrationActivity.this, MainActivity.class );
                    startActivity( intent );

                }
            }
        };

        reg_button = findViewById( R.id.regButt );
        back_button = findViewById( R.id.back_butt_login );

        reg_button.setOnClickListener( click );
        back_button.setOnClickListener( click );

    }
}