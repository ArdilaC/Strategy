
package strategy;

import Characters.HarryPotter;
import Characters.HermioneGranger;
import Characters.RonWeasley;
import Spells.Oculus;

public class Main {
    public static void main (String []args){
        
        HarryPotter HarryPotter = new HarryPotter ();
        
        System.out.println("\nHarry Potter:");
        HarryPotter.spell();
        
        System.out.println("\nHarry Potter can do another spell:");
        HarryPotter.setSpellsBehavior (new Oculus ());
        HarryPotter.spell();
        
        
        RonWeasley RonWeasley  = new RonWeasley ();
        
        System.out.println ("\nRon Weasley:");
        RonWeasley.spell();
        
        System.out.println("\nRon Weasley can do another spell:");
        RonWeasley.setSpellsBehavior (new Oculus ());
        RonWeasley.spell();
        
        HermioneGranger HermioneGranger = new HermioneGranger ();

        System.out.println("\nHemione Granger:");
        HermioneGranger.spell();
        
        System.out.println("\nHermione Granger can do another spell:");
        HermioneGranger.setSpellsBehavior (new Oculus ());
        HermioneGranger.spell();
        
        
        
    }
   
}
