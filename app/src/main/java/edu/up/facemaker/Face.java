/**
 * @author Paloma Wilson
 */


package edu.up.facemaker;

import android.graphics.Canvas;
import android.graphics.Color;

import java.util.Random;

public class Face {

    //create variables for attributes
    public int skinColor;
    public int eyeColor;
    public int hairColor;
    public int hairStyle;



    /**
    External Citation
        Date: 3 Feb 2026
        Problem: didn't know how to randomly generate numbers in android studio,
            then had to look up what "argb" meant
        resources:
     https://stackoverflow.com/questions/5280367/android-generate-random-color-on-click
     https://developer.android.com/reference/android/graphics/Color
        Solution: used the example code from the first link
    */

    //assign a random argb value to each color variable
    //assign random value 1-3 (a number for each hair style) to hairStyle
    public void randomize(){
        Random rnd = new Random();
        skinColor = Color.argb(255, rnd.nextInt(256),
                rnd.nextInt(256), rnd.nextInt(256));
        eyeColor = Color.argb(255, rnd.nextInt(256),
                rnd.nextInt(256), rnd.nextInt(256));
        hairColor = Color.argb(255, rnd.nextInt(256),
                rnd.nextInt(256), rnd.nextInt(256));
        hairStyle = rnd.nextInt(4);
    }

    //create Face object
    public void drawFace(Canvas canvas){

    }
    //draw Face object on a canvas
    public void onDraw(Canvas canvas){
        drawFace(canvas);
    }

}
