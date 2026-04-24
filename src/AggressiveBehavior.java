import java.util.*;

public class AggressiveBehavior implements Behavior {

    /* ✅ ZÁKLAD 3A:

     - vyber jiné NPC (ne self)
     - uber mu HP (např. 5)
     - vypiš akci */
    public void act(NPC self,  ArrayList<NPC> all) {
        Random rand = new Random();
        int random = rand.nextInt(1,all.size());
        boolean i = true;
        while(i){
            NPC npc = all.get(random);
            if (self != npc) {
                npc.setHp(npc.getHp()-5);
                System.out.println("Ubral jsi 5 životů NPC"+ (random+1));
                i = false;
            }
        }
    }



    // ✅ ZÁKLAD 4A: getName()
    public String getName(){
        return "Agresivní chování";
    }

    // ⭐ BONUS 1A: útok může být náhodný (např. 3–10 damage)
}