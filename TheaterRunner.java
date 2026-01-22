import org.code.theater.*;

public class TheaterRunner {
  public static void main(String[] args) {

    // Create scene objects
    LastYear lastYear = new LastYear();
    ThisYear thisYear = new ThisYear();

    // Call the lastYear and thisYear methods
    lastYear.drawScene();
    thisYear.drawScene();

    // Creates the text at the start and what it says
    String text = "This is my last year and this year highlights!";
     BannerText scene = new BannerText(text);
    scene.drawBanner(200, 22);

    // Play all the scenes. 
    
    Theater.playScenes(scene, lastYear, thisYear);
    
  }
}