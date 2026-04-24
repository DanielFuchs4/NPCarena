import java.util.*;

public class PassiveBehavior implements Behavior {

    /* ✅ ZÁKLAD 3B:
     implementuj act():
     - přidej HP sobě (např. +3)
     - vypiš akci */
    public void act(NPC self, ArrayList<NPC> all) {
        self.setHp(self.getHp() +3);
        System.out.println("Vyléčil jsi se o 3 životy");
    }


    // ✅ ZÁKLAD 4B: getName()
    public String getName() {
        return "Pasivní chování";
    }


    // ⭐ BONUS 2B: omez max HP (např. 100)
}