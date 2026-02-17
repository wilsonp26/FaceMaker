package edu.up.facemaker;

import android.graphics.Color;
import android.util.Log;
import android.view.SurfaceView;
import android.view.View;
import android.widget.AdapterView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Spinner;

import java.util.Random;


public class FaceController implements View.OnClickListener, SeekBar.OnSeekBarChangeListener,
        AdapterView.OnItemSelectedListener, RadioGroup.OnCheckedChangeListener {

    private Face face;
    private MainActivity act;

    public FaceController(Face face, MainActivity act){
        this.face = face;
        this.act = act;

        RadioGroup features = act.findViewById(R.id.radioGroup);
        int currentStyle = features.getCheckedRadioButtonId();
        onCheckedChanged(features, currentStyle);


    }


    @Override
    public void onClick(View v) {
       this.face.randomize();

       RadioGroup features = act.findViewById(R.id.radioGroup);
       int currentStyle = features.getCheckedRadioButtonId();
       onCheckedChanged(features, currentStyle);

       //set spinner to match random style
        Spinner hairSpin = act.findViewById(R.id.hairStyle);
        hairSpin.setSelection(face.hairStyle);


       this.face.invalidate();
    }


    //getter methods for retrieving rgb values on sliders
    //External Citation
    //Problem: didn't know how to parse rgb values from within colors
    //Source: https://developer.android.com/reference/android/graphics/Color
    //Solution: copied code
    public int getRed(int color){
        return (color >> 16) & 255;
    }
    public int getGreen(int color){
        return (color >> 8) & 255;
    }
    public int getBlue(int color){
        return color & 255;
    }

    //helper method for rgb sliders
    //takes input from seekbar and returns new color
    public int newColor(int bar, int progress, int color){
        if (bar == R.id.redSeek){
            return Color.argb(255, progress, getGreen(color), getBlue(color));
        }
        else if (bar == R.id.greenSeek){
            return Color.argb(255, getRed(color), progress, getBlue(color));
        }
        else if(bar == R.id.blueSeek){
            return Color.argb(255, getRed(color), getGreen(color), progress);
        }
        return 0;
    }
    @Override
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        //get radio group
        RadioGroup features = act.findViewById(R.id.radioGroup);
        int currentFeature = features.getCheckedRadioButtonId();

        //get id of seekbar selected
        int bar = seekBar.getId();

        //todo take out "this"
        if(currentFeature == R.id.eyes){
            this.face.eyeColor = newColor(bar, progress, this.face.eyeColor);
            this.face.eyePaint.setColor(this.face.eyeColor);
        }
        else if(currentFeature == R.id.skin){
            this.face.skinColor = newColor(bar, progress, this.face.skinColor);
            this.face.skinPaint.setColor(this.face.skinColor);
        }
        else if(currentFeature == R.id.hair){
            this.face.hairColor = newColor(bar, progress, this.face.hairColor);
            this.face.hairPaint.setColor(this.face.hairColor);
        }

        this.face.invalidate();
    }



    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {

    }

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {

    }


    @Override
    public void onNothingSelected(AdapterView<?> parent) {

    }

    //test
    public void setAllBars(int color){
        setBar(R.id.redSeek, getRed(color));
        setBar(R.id.greenSeek, getGreen(color));
        setBar(R.id.blueSeek, getBlue(color));
    }


    //helper method for on checked change to set each bar
    public void setBar(int bar, int color){
        SeekBar temp = act.findViewById(bar);
        temp.setProgress(color);
    }

    //External Citation
    //https://stackoverflow.com/questions/18536195/android-oncheckedchanged-for-radiogroup
    //Todo: finish this
    @Override
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        if(checkedId == R.id.eyes){
            setAllBars(face.eyeColor);
        }
        if(checkedId == R.id.hair){
            setAllBars(face.hairColor);
        }
        if(checkedId == R.id.skin){
            setAllBars(face.skinColor);
        }
    }
    //set hair style to currently selected option on spinner
    //todo external citation
    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        this.face.hairStyle = position;
        face.invalidate();
    }
}
