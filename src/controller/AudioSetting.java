package controller;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import java.io.BufferedInputStream;

public class AudioSetting{

    private static AudioSetting instance = null;

    private Clip clip;
    private static final String CLICK_EFFECT = "/utils/clickSound.wav";
    private static final String WIN_SOUND = "/utils/vittoria.wav";
    private static final String COLORING_SOUND = "/utils/Colorazione.wav";
    private boolean isSoundActivate = true;

    public AudioSetting(){
    }

    public void playClickEffect(){

        try{
            AudioInputStream sound = AudioSystem.getAudioInputStream(new BufferedInputStream(getClass().getResourceAsStream(CLICK_EFFECT)));
            clip = AudioSystem.getClip();
            clip.open(sound);
        }catch(Exception e ){
            e.printStackTrace();
        }
        FloatControl volume =  (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
		volume.setValue(-10.0f);
        clip .setFramePosition(0);
        clip.start();
    }

    public void playAnimationSound(){
        try{
            AudioInputStream sound = AudioSystem.getAudioInputStream(new BufferedInputStream(getClass().getResourceAsStream(WIN_SOUND)));
            clip = AudioSystem.getClip();
            clip.open(sound);
        }catch(Exception e ){
            e.printStackTrace();
        }
        FloatControl volume =  (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
		volume.setValue(-25.0f);
        clip .setFramePosition(0);
        clip.start();
    }
    public void playColoringSound(){
        try{

            AudioInputStream sound = AudioSystem.getAudioInputStream(new BufferedInputStream(getClass().getResourceAsStream(COLORING_SOUND)));
            clip = AudioSystem.getClip();
            clip.open(sound);
        }catch(Exception e ){
            e.printStackTrace();
        }
        FloatControl volume =  (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
		volume.setValue(-15.0f);
        clip .setFramePosition(0);
        clip.start();
    }

    public boolean getStatusOfSound(){
        return isSoundActivate;
    }

    public void setSoundOn(){
        isSoundActivate = true;
    }
    public void setSoundOff(){
        isSoundActivate = false;
    }    
}