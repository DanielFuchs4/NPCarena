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
        if(mode == 1){
            int random = rand.nextInt(1,all.size());

            boolean i = true;
            while (i) {
                NPC npc = all.get(random);
                if (self != npc) {
                    i = false;
                    npc.setHp(npc.getHp() - 5);
                    System.out.println("Ubral jsi 5 životů NPC" + (random + 1));
                }
            }
            } else if(mode == 2){
                self.setHp(self.getHp() +3);
                System.out.println("Vyléčil jsi se o 3 životy");
            } else if(mode == 3){
                System.out.println("Nic");
            }
    }

    // ✅ ZÁKLAD 4C: getName()
    public String getName(){
        return"Náhodné chování";
    }


    // ⭐ BONUS 3: přidej 4. možnost (např. "silný útok")
}