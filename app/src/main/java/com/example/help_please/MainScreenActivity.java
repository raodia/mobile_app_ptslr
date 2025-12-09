package com.example.help_please;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainScreenActivity extends AppCompatActivity {

    ImageButton profile_button, menu_button, add_button;
    String id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_mainscreen);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_screen), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        profile_button = findViewById(R.id.profile_button);
        add_button = findViewById(R.id.add_butt);
        menu_button = findViewById(R.id.burger_menu_button);

        Intent getData = getIntent();
        id = getData.getStringExtra( "id" );


        View.OnClickListener click = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (v.getId() == R.id.burger_menu_button) {
                    return;
                }
                else if (v.getId() == R.id.profile_button) {
                    Intent intent = new Intent( MainScreenActivity.this, ProfileActivity.class );
                    Intent getData = getIntent();

                    intent.putExtra( "id", id );
                    startActivity( intent );
                } else if (v.getId() == R.id.add_butt) {
                    Intent intent = new Intent(MainScreenActivity.this, AddRecordActivity.class);
                    intent.putExtra("id", id );
                    startActivity(intent);
                }
            }
        };

        menu_button.setOnClickListener(click);
        profile_button.setOnClickListener(click);
        add_button.setOnClickListener(click);


    }

}