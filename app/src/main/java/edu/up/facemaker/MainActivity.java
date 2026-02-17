/**
 * @author Paloma Wilson
 */

package edu.up.facemaker;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    //create array for spinner values
    String[] hairStyles = {"Bald", "Buzz Cut", "Mohawk", "Long Straight"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Face fv = findViewById(R.id.surfaceview2);
        FaceController myCtrl = new FaceController(fv, this);


        //register radio buttons
        //todo: include external citation
        RadioGroup features = findViewById(R.id.radioGroup);
        features.setOnCheckedChangeListener(myCtrl);
        //set eyes as default
        features.check(R.id.eyes);


        //register controller as spinner listener

        Spinner stylesSpinner = findViewById(R.id.hairStyle);
        stylesSpinner.setOnItemSelectedListener(myCtrl);

        //initialize hair styles spinner
        ArrayAdapter<String> stylesAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, this.hairStyles);
        stylesSpinner.setAdapter(stylesAdapter);

        //register controller as random button listener
        Button randomFace = findViewById(R.id.randface);
        randomFace.setOnClickListener(myCtrl);

        //register controller as red seekbar listener
        SeekBar redSeek = findViewById(R.id.redSeek);
        redSeek.setOnSeekBarChangeListener(myCtrl);

        //register controller as green seekbar listener
        SeekBar greenSeek = findViewById(R.id.greenSeek);
        greenSeek.setOnSeekBarChangeListener(myCtrl);

        //register controller as blue seekbar listener
        SeekBar blueSeek = findViewById(R.id.blueSeek);
        blueSeek.setOnSeekBarChangeListener(myCtrl);

    }
}