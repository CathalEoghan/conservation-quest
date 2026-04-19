package boardgame;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

/**
 * This class represents the SoundManager object
 */
public class SoundManager {

	private static Clip backgroundClip;
	private static boolean muteSoundEffects = false;

	/**
	 * Starts the background music
	 */
	public static void startBackgroundMusic() {
		try {
			if (backgroundClip == null) {
				AudioInputStream audioIn = AudioSystem
						.getAudioInputStream(SoundManager.class.getResource("/audio/theme.wav"));
				backgroundClip = AudioSystem.getClip();
				backgroundClip.open(audioIn);
			}

			backgroundClip.loop(Clip.LOOP_CONTINUOUSLY);
			backgroundClip.start();

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Stops the background music
	 */
	public static void stopBackgroundMusic() {
		if (backgroundClip != null) {
			backgroundClip.stop();
			backgroundClip.flush();
			backgroundClip.close();
			backgroundClip = null;
		}
	}

	/**
	 * Plays a sound effect
	 * 
	 * @param fileName
	 */
	public static void playSoundEffect(String fileName) {
		try {

			if (muteSoundEffects) {
				return;
			}

			java.net.URL soundURL = SoundManager.class.getResource("/audio/" + fileName);

			if (soundURL == null) {
				System.out.println("Sound file not found: " + fileName);
				return;
			}

			AudioInputStream audioIn = AudioSystem.getAudioInputStream(soundURL);
			Clip clip = AudioSystem.getClip();
			clip.open(audioIn);
			clip.start();

		} catch (Exception e) {
			System.out.println("Sound failed: " + fileName);
			e.printStackTrace();
		}
	}

	/**
	 * Mutes sound effects
	 * 
	 * @param mute
	 */
	public static void setMuteSoundEffects(boolean mute) {
		muteSoundEffects = mute;
	}

}