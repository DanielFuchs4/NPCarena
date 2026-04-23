import java.util.*;

public class PassiveBehavior implements Behavior {

    /* ✅ ZÁKLAD 3B:
     implementuj act():
     - přidej HP sobě (např. +3)
     - vypiš akci */
    @Override
    public void act(NPC self, ArrayList<NPC> all) {
        self.sethp = self.gethp +3;
        System.out.println("Vyléčil jsi se o 3 životy");
    }


    // ✅ ZÁKLAD 4B: getName()
    public String getname() {
        return "Pasivní chování";
    }


    // ⭐ BONUS 2B: omez max HP (např. 100)
}