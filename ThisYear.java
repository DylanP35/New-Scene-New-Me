import org.code.theater.*;
import org.code.media.*;

public class ThisYear extends Scene {

  // Variables (instance & static)
private String[] pictures;
private String[] captions = {
    "Watching Whales",
    "Hawaii",
    "Eating Breakfast",
    "Playing Golf"  
  };

 public static final int SAMPLE_RATE = 44100; //audio 
  
  // Constuctor
  public ThisYear() {
  pictures = FileReader.toStringArray("pictures2.txt");
  }

    public ThisYear(String[] pics) {
    pictures = pics;
  }

  /**
   *  drawScene method
   */
   public void drawScene() {
  playSoundClip(10);
  drawTitle();
  showPictures();
  drawEnd();
}
// Makes the titlescreen for thisyear
    public void drawTitle() {
    clear("black");
    setTextHeight(30);
    setTextColor("blue");
    drawText("2026 Highlights So Far", 50, 200);
    pause(2.0);
  }

  
  public void showPictures() {
    setTextHeight(28);
    setTextColor("white");

    for (int i = 0; i < pictures.length; i++) {
      clear("black");
      drawImage(pictures[i], 0, 0, 400, 400, 0.0);
      drawRectangle(0, 330, 400, 70);

      if (i % 2 == 0) {
        drawText(captions[i], 60, 370);
      } else {
        drawText(captions[i], 140, 370);
      }

      pause(1.5);
    }
  }

    /** Plays a short sound clip */
  public void playSoundClip(int seconds) {
    double[] sound = SoundLoader.read("winter.wav");
    double[] clip = createClip(sound, 0, seconds);
    playSound(clip);
  }

  /** Creates a sound clip */
 public static double[] createClip(double[] sound, int start, int end) {
    int startIndex = start * SAMPLE_RATE;
    int endIndex = end * SAMPLE_RATE;

    double[] clip = new double[endIndex - startIndex];
    int i = 0;

    while (startIndex < endIndex) {
      clip[i] = sound[startIndex];
      startIndex++;
      i++;
    }

    return clip;
  }

  /** Draws ending screen */
  public void drawEnd() {
    clear("black");
    setTextHeight(30);
    setTextColor("white");
    drawText("Thanks for watching!", 60, 220);
    pause(2.0);
  }
  
}