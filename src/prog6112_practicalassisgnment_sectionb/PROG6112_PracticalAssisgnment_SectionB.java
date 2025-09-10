package prog6112_practicalassisgnment_sectionb;

public class PROG6112_PracticalAssisgnment_SectionB {
    
    /*
    This program is ging to be used to keep track of my score in the various end game stages in the game
    Honkai: Star Rail. And also rate the score, on a scale of 1 - 3 stars (3 stars being the best and 1 star being the worst). 
    Those end game stages are the following: 
    Memory of Chaos - score is the amount of cycles (rounds) used to beat it. The less used the better it is.
    There are 12 stages, the 12th one being the most difficult.
    
    Pure Fiction - The score is a point system. More points obtained the better (Max amount that can be obtained is 80 000).
    There are 4 stages, the 4th one being the most difficult. 
    
    Apocalyptic Shadow - The is based on action values(begins with 2000 and decreases everytime a character's turn starts) used and the amount of damage dealt. 
    Less action values used leads to a better score and the more damage dealt leads to a better score (final score ranges from 0 - 8 000).
    There are 4 stages, the 4th one being the most difficult.
    */

    
    public static void main(String[] args) {
         System.out.println("Welcome to the Honkai: Star Rail score tracker!"
                + "\n This will be used to track your score across the various end game stages (Memory of chaos stage 12, Pure Fiction stage 4 and Apocalyptis shadow stage 4"
                + "\n-------------------------------------------------");
        
        MainGame moc = new MoC(10, 0, 0);
        moc.Score();
        
        MainGame pf = new PF(0, 54623, 0);
        pf.Score();
        
        MainGame apoc = new APOC(0, 0, 2538);
        apoc.Score();
    }
    
}
