
package prog6112_practicalassisgnment_sectionb;
import java.util.Scanner;

//Child class
//PF is the abbreviation of Pure Fiction
public class PF extends MainGame{
    public PF(int MoCCycles, int PFScore, int APOCScore){
        super(MoCCycles, PFScore, APOCScore);
    }
    
    @Override
    public void Score(){
        System.out.println("The score you achieved was: " + PFScore);
        
        if(PFScore <= 80000 && PFScore >= 0){
             if(PFScore >= 0 && PFScore < 40000){
            System.out.println("You have cleared the stage but have not obtained enough score to gain a 1/2/3 star clear.");
            }
            else if(PFScore >= 40000 && PFScore < 50000){
            System.out.println("You have obtained a 1 star clear. Well done on clearing this stage but there is room for some big improvement");
            }
            else if(PFScore >= 50000 && PFScore < 60000){
            System.out.println("You have obtained a 2 star clear. Well done but there is some room for improvement.");
            }
            else if(PFScore >= 60000 && PFScore <= 80000){
            System.out.println("Congratulations you have obtained a 3 star clear!!");
            }
        }
        else{
            System.out.println("You have entered a score that is impossible to attain. Please enter score within the range. Miinimum score"
                    + "is 0 and the maximum score is 80000");
        }   
    }
}
