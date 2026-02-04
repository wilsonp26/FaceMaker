package edu.up.facemaker;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    //create array for spinner values
    String[] hairStyles = {"Buzz Cut", "Ponytail", "Long Curls"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
      /*  EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        TODO figure out what this shit is*/
        //initialize hair styles spinner
        Spinner stylesSpinner = findViewById(R.id.hairStyle);
        ArrayAdapter<String> stylesAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, this.hairStyles);
        stylesSpinner.setAdapter(stylesAdapter);
    }
}