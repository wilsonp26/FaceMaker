package edu.up.facemaker;

import android.graphics.Color;
import android.view.View;
import android.widget.AdapterView;
import android.widget.RadioGroup;
import android.widget.SeekBar;
import android.widget.Spinner;

/**
 * @author Paloma Wilson
 * class links user inputs on GUI to changing the display
 */
public class FaceController implements View.OnClickListener, SeekBar.OnSeekBarChangeListener,
        AdapterView.OnItemSelectedListener, RadioGroup.OnCheckedChangeListener {

    private Face face;
    private MainActivity act;

    /**
     * constructor for FaceController
     * @param face reference to Face class
     * @param act reference to MainActivity act
     */
    public FaceController(Face face, MainActivity act){
        this.face = face;
        this.act = act;

        //Set rgb values on sliders to match the currently selected feature (eyes) at start up
        RadioGroup features = act.findViewById(R.id.radioGroup);
        int currentFeature = features.getCheckedRadioButtonId();
        onCheckedChanged(features, currentFeature);
    }


    /**
     * draws a new face, and updates rgb and spinner when random button is clicked
     * @param v The view that was clicked.
     */
    @Override
    public void onClick(View v) {
       this.face.randomize();

       //Set rgb values on sliders to match selected feature when a new random face is generated
       RadioGroup features = act.findViewById(R.id.radioGroup);
       int currentFeature = features.getCheckedRadioButtonId();
       onCheckedChanged(features, currentFeature);

       //set spinner to match random style
        Spinner hairSpin = act.findViewById(R.id.hairStyle);
        hairSpin.setSelection(face.hairStyle);

        this.face.invalidate();
    }


    /**
     *     //External Citation
     *     //Date: 13 Feb 2026
     *     //Problem: didn't know how to parse rgb values from within colors
     *     //Source: https://developer.android.com/reference/android/graphics/Color
     *     //Solution: copied code
     */

    /**
     * getter methods for retrieving rgb values on sliders
     * @param color the hexadecimal value of the current color
     * @return the value of the red, blue, or green component of the hex color
     */
    public int getRed(int color){
        return (color >> 16) & 255;
    }
    public int getGreen(int color){
        return (color >> 8) & 255;
    }
    public int getBlue(int color){
        return color & 255;
    }


    /**
     * helper method for rgb sliders
     * @param bar the seekBar being changed (red, blue, or green)
     * @param progress the progress (number 1-255) of a seekBar
     * @param color the current hexadecimal color
     * @return the updated color when each seekBar is adjusted
     */
    public int newColor(int bar, int progress, int color){
        if (bar == R.id.redSeek){
            //return a color with full opacity (255), the current progress of the red seekBar,
            //      and the current green and blue values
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

    /**
     * updates the color of the chosen feature when a seekBar is changed
     * @param seekBar The SeekBar whose progress has changed
     * @param progress the current progress of the seekBar
     * @param fromUser True if the progress change was initiated by the user.
     */
    @Override
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        //get radio group
        RadioGroup features = act.findViewById(R.id.radioGroup);
        int currentFeature = features.getCheckedRadioButtonId();

        //get id of seekbar selected
        int bar = seekBar.getId();

        //change the color of the selected feature to match the new color from the seekBars
        if(currentFeature == R.id.eyes){
            face.eyeColor = newColor(bar, progress, face.eyeColor);
            face.eyePaint.setColor(face.eyeColor);
        }
        else if(currentFeature == R.id.skin){
            face.skinColor = newColor(bar, progress, face.skinColor);
            face.skinPaint.setColor(face.skinColor);
        }
        else if(currentFeature == R.id.hair){
            face.hairColor = newColor(bar, progress, face.hairColor);
            face.hairPaint.setColor(face.hairColor);
        }
        face.invalidate();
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

    /**
     * helper method for onCheckedChange to set each bar to the current rgb values
     * @param color current hexadecimal color of a feature
     */
    public void setBars(int color){
        //get the seekbar
        SeekBar redBar = act.findViewById(R.id.redSeek);
        //set the progress of the seekbar to the updated color value
        redBar.setProgress(getRed(color));

        SeekBar greenBar = act.findViewById(R.id.greenSeek);
        greenBar.setProgress(getGreen(color));

        SeekBar blueBar = act.findViewById(R.id.blueSeek);
        blueBar.setProgress(getBlue(color));
    }


    /**
     *External Citation
     *Date: 13 Feb 2026
     *Problem: didn't understand how to check which radio button was selected
     *Source: https://stackoverflow.com/questions/18536195/android-oncheckedchanged-for-radiogroup
     *Solution: copied some code from the first example response
     */

    /**
     * Changes the displayed progress on the seekBars to reflect the rgb of the currently selected feature
     * @param group the group in which the checked radio button has changed
     * @param checkedId the unique identifier of the newly checked radio button
     */
    @Override
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        if(checkedId == R.id.eyes){
            setBars(face.eyeColor);
        }
        if(checkedId == R.id.hair){
            setBars(face.hairColor);
        }
        if(checkedId == R.id.skin){
            setBars(face.skinColor);
        }
    }


    /**
     * External Citation
     * Date: 16 Feb 2026
     * Problem: didn't understand how to change drawn hair style according to selected spinner option
     * Source: https://developer.android.com/reference/android/widget/AdapterView.OnItemSelectedListener#onItemSelected(android.widget.AdapterView%3C?%3E,%20android.view.View,%20int,%20long)
     * Solution: thought it out based on parameter descriptions (each position corresponds to a number value,
     *              which matches to the number assigned to each hair style)
     */

    /**
     * set hair style to currently selected option on spinner
     * @param parent The AdapterView where the selection happened
     * @param view The view within the AdapterView that was clicked
     * @param position The position of the view in the adapter
     * @param id The row id of the item that is selected
     */
    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        this.face.hairStyle = position;
        face.invalidate();
    }
}
