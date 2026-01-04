import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class App {
    public static void main(String[] args) throws Exception {
       WebDriver driver = new EdgeDriver();
        
        // Navigate to Google
        driver.get("https://www.google.com");
        
        // Print the page title
        System.out.println("Page title: " + driver.getTitle());
        
        // Close the browser
        driver.quit();
    }
}
