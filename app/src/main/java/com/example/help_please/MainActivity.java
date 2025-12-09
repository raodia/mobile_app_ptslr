package com.example.help_please;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button signupButt, signinButt;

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

        signinButt = findViewById(R.id.signin_button);
        signupButt = findViewById(R.id.signup_button);

        View.OnClickListener click = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if ( v.getId() == R.id.signup_button ) {
                    Intent intent = new Intent( MainActivity.this, RegistrationActivity.class );
                    startActivity( intent );
                } else if ( v.getId() == R.id.signin_button) {
                    Intent intent = new Intent( MainActivity.this, LoginActivity.class );
                    startActivity( intent );
                }
            }
        };

        signupButt.setOnClickListener(click);
        signinButt.setOnClickListener(click);

    }
}