package edu.up.facemaker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.SurfaceView;
import android.widget.ProgressBar;
import android.widget.SeekBar;

import java.util.Random;

/**
 * @author Paloma Wilson
 * contains methods and variables for drawing a face
 */

public class Face extends SurfaceView {

    //create variables for attributes
    public int skinColor;
    public int eyeColor;
    public int hairColor;
    public int hairStyle;

    //create variables for hair styles
    public int bald;
    public int buzzCut;
    public int mohawk;
    public int longStraight;

    public int randColor;

    //create paints for each feature
    public Paint skinPaint = new Paint();
    public Paint eyePaint = new Paint();
    public Paint hairPaint = new Paint();


    public Face(Context context, AttributeSet attrs){
        super(context, attrs);
        setWillNotDraw(false);

        bald = 0;
        buzzCut = 1;
        mohawk = 2;
        longStraight = 3;

        setBackgroundColor(Color.WHITE);
        randomize();
    }

    //draw head
    public void drawHead(Canvas canvas){
        canvas.drawCircle(800,600,400, skinPaint);
    }

    public void drawEyes(Canvas canvas){
        canvas.drawCircle(600, 600, 100, eyePaint);
        canvas.drawCircle(1000, 600, 100, eyePaint);
    }

    //draws each style according to value of hairStyle
    //bald option draws nothing and therefore needs no code
    public void drawHair(Canvas canvas){
        if(hairStyle == 1){
            canvas.drawCircle(800, 500, 400, hairPaint);
        }
        else if(hairStyle == 2){
            canvas.drawRect(650, 120, 950, 600, hairPaint);
        }
        else if(hairStyle == 3){
            canvas.drawCircle(800, 550, 420, hairPaint);
            canvas.drawRect(350, 450, 450, 1300, hairPaint);
            canvas.drawRect(1150, 450, 1250, 1300, hairPaint);
        }
    }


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
    //helper method for randomize
    //generates and returns a random color
    public int randColor() {
        Random rnd = new Random();
        randColor = Color.argb(255, rnd.nextInt(256),
                rnd.nextInt(256), rnd.nextInt(256));
        return randColor;
    }

    //assigns random colors to each feature
    //chooses a random hairstyle
    public void randomize(){
        skinColor = randColor();
        skinPaint.setColor(skinColor);

        hairColor = randColor();
        hairPaint.setColor(hairColor);

        eyeColor = randColor();
        eyePaint.setColor(eyeColor);

        Random rnd = new Random();
        hairStyle = rnd.nextInt(4);
    }


    //draws a Face on the canvas
    public void onDraw(Canvas canvas){
        drawHair(canvas);
        drawHead(canvas);
        drawEyes(canvas);
    }

}
