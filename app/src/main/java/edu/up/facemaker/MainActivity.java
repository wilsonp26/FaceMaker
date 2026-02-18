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

/**
 * @author Paloma Wilson
 * class initializes and links controller to controls on GUI
 */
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
        RadioGroup features = findViewById(R.id.radioGroup);
        features.setOnCheckedChangeListener(myCtrl);
        /**
         * External Citation
         * Date: 12 Feb 2026
         * Problem: Didn't know how to set a radio button to be selected on app start-up
         * Source: https://stackoverflow.com/questions/9175635/how-to-set-radio-button-checked-as-default-in-radiogroup
         * Solution: copied code from first response
         */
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