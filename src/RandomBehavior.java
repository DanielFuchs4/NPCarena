import java.util.*;

public class RandomBehavior implements Behavior {

    /* ✅ ZÁKLAD 3C:
     implementuj act():
     náhodně:
     - útok na jiného
     - heal
     - nic


     hint: zkus použít Random */
    Random rand = new Random();

    @Override
    public void act(NPC self, ArrayList<NPC> all) {
        int mode = rand.nextInt(1,4);
    }

    // ✅ ZÁKLAD 4C: getName()
    public String getName(){
        return"Náhodné chování";
    }


    // ⭐ BONUS 3: přidej 4. možnost (např. "silný útok")
}