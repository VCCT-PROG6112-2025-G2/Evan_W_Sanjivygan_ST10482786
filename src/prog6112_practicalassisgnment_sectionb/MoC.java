
package prog6112_practicalassisgnment_sectionb;
import java.util.Scanner;

//Child Class
//MoC is the abbreviation of Memory of chaos
public class MoC extends MainGame {
    public MoC(int MoCCycles, int PFScore, int APOCScore){
        super(MoCCycles, PFScore, APOCScore);
    }
    
    @Override
    public void Score(){
        System.out.println("The amount of cycles you used was: " + MoCCycles);
        
        if(MoCCycles <= 10){
            System.out.println("You have obtained a three star clear! Well done!");
        }
        else if(MoCCycles > 10 && MoCCycles <= 20){
            System.out.println("You have obtained a 2 star clear. Good but there is some room for improvement.");
        }
        else if(MoCCycles > 20 && MoCCycles <= 30){
            System.out.println("You have obtained a 1 star clear. Decent but there is lots of room for improvement.");
        }
        else{
            System.out.println("You have failed to clear Memory of chaos stage 12.");
        }
    }
}
