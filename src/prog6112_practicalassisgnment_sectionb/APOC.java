
package prog6112_practicalassisgnment_sectionb;
import java.util.Scanner;

//Child class
//APOC is the abbreviation o Apocalyptic shadow
public class APOC extends MainGame{
    
    public APOC(int MoCCycles, int PFScore, int APOCScore){
        super(MoCCycles, PFScore, APOCScore);
    }
    
    
    @Override
    public void Score(){
         System.out.println("The score you achieved was: " + APOCScore);
        
             if(APOCScore >= 0 && APOCScore < 4400){
            System.out.println("You have cleared the stage but have not obtained enough score to gain a 1/2/3 star clear.");
            }
            else if(APOCScore >= 4400 && APOCScore < 5500){
            System.out.println("You have obtained a 1 star clear. Well done on clearing this stage but there is room for some big improvement");
            }
            else if(APOCScore >= 5500 && APOCScore < 6600){
            System.out.println("You have obtained a 2 star clear. Well done but there is some room for improvement.");
            }
            else if(APOCScore >= 6600 && APOCScore <= 8000){
            System.out.println("Congratulations you have obtained a 3 star clear!!");
            }
        }
      }

