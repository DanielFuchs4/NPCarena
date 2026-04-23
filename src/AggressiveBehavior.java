import java.util.*;

public class AggressiveBehavior implements Behavior {

    /* ✅ ZÁKLAD 3A:

     - vyber jiné NPC (ne self)
     - uber mu HP (např. 5)
     - vypiš akci */
    public void act(NPC self,  ArrayList<NPC> all) {
        Random rand = new Random();
        int random = rand.nextInt(all.size());
        boolean i = true;
        while(i){
            NPC npc = all.get(random);
            if (self != npc) {
                npc.sethp = npc.gethp - 5);
                System.out.println("Ubral jsi 5 životů NPC "+random);
                i = false;
            }
        }
    }



    // ✅ ZÁKLAD 4A: getName()


    // ⭐ BONUS 1A: útok může být náhodný (např. 3–10 damage)
}