import org.code.theater.*;
import org.code.media.*;

public class LastYear extends Scene {

  // Variables
private String[] pictures; 
  private String[] captions = {
    "Dodger Stadium",
    "Lake Tahoe",
    "Smores",
    "Bobbleheads"
  };

 public static final int SAMPLE_RATE = 44100; //audio 
  
  // Constuctor
  public LastYear() {
   pictures = FileReader.toStringArray("pictures1.txt");
  }
// Parameterized Constructor
 public LastYear(String[] pics) {
    pictures = pics;
  }
  
  /**
   * drawScene method
   */
  public void drawScene() {
  playSoundClip(10);
  drawTitle(); //Draws the title
    showPictures(); //Shows the pictures
  }

  // draw title screen
    public void drawTitle() {
    clear("white");
    setTextHeight(40);
    setTextColor("black");
    drawText("2025 highlights", 100, 200);
    pause(2.0);
  }

    public void showPictures() {
    setTextHeight(30);
    setTextColor("white");

    for (int i = 0; i < pictures.length; i++) {
      clear("black");
      drawImage(pictures[i], 0, 0, 400, 400, 0.0);

      if (i % 2 == 0) {
        drawText(captions[i], 50, 360);
      } else {
        drawText(captions[i], 200, 360);
      }

      pause(2);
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
}