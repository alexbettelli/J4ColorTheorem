package view;

import java.awt.Graphics2D;
import javax.imageio.ImageIO;
import java.io.IOException;
import java.awt.image.BufferedImage;
import javax.swing.Timer;
import controller.ControllerForView;

public class Animation {

	public BufferedImage [] frame;
	public BufferedImage image;
	public int frameIndex = 0;
	private int nOfFrame = 11;
	private int xCoordinate = 50;
	private int yCoordinate = 80;
	private Timer time;
	private boolean isRunning = true;

	public Animation(Timer times){
		this.time = times;
		frame = new BufferedImage[nOfFrame];

		this.getAnimationImage();
	}

	public void getAnimationImage(){
		try{
			frame [0] = ImageIO.read(getClass().getResourceAsStream("/utils/frame1.png"));
			frame [1] = ImageIO.read(getClass().getResourceAsStream("/utils/frame2.png"));
			frame [2] = ImageIO.read(getClass().getResourceAsStream("/utils/frame3.png"));
			frame [3] = ImageIO.read(getClass().getResourceAsStream("/utils/frame4.png"));
			frame [4] = ImageIO.read(getClass().getResourceAsStream("/utils/frame5.png"));
			frame [5] = ImageIO.read(getClass().getResourceAsStream("/utils/frame6.png"));
			frame [6] = ImageIO.read(getClass().getResourceAsStream("/utils/frame7.png"));
			frame [7] = ImageIO.read(getClass().getResourceAsStream("/utils/frame8.png"));
			frame [8] = ImageIO.read(getClass().getResourceAsStream("/utils/frame9.png"));
			frame [9] = ImageIO.read(getClass().getResourceAsStream("/utils/frame10.png"));
			frame [10] = ImageIO.read(getClass().getResourceAsStream("/utils/frame11.png"));
		}catch(IOException ioe){
			ioe.printStackTrace();
		}
	}

	public void paintAnimationFrame(Graphics2D g2d){
		image = frame [frameIndex];
		g2d.drawImage(image, xCoordinate, yCoordinate,null);
	}

	private void stop(){
		time.stop();
	}

	private boolean getTimerStatus(){
		return isRunning;
	}

	private void setTimerStatus(boolean status){
		isRunning = status;
	}

	public void updateFrame(){
		if(getTimerStatus() == true){
			if (frameIndex < nOfFrame){
				image = frame[frameIndex];
				frameIndex++;
			}
		}
		if (frameIndex == nOfFrame){
			if(getTimerStatus() == true){
				frameIndex = 10;
				this.stop();
				setTimerStatus(false);
			}if(getTimerStatus() == false){
				frameIndex = 0;
				setTimerStatus(true);
			}
		}
	}

	//Da inizio all'animaziono
    public void playAnimation() {
		time.start();
		if (ControllerForView.getInstance().getStatusOfSound()) {
			ControllerForView.getInstance().playAnimationSound();
		}
	}
}