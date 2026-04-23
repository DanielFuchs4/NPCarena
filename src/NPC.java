import java.util.*;

public class NPC {

    // ✅ ZÁKLAD 5:


    private String name;
    private int hp;
    private Behavior behavior;


    // ✅ ZÁKLAD 5:

    public NPC(String name, Behavior behavior) {
        this.name = name;
        this.behavior = behavior;
        hp = 50;
    }
    /* ✅ ZÁKLAD 6:
     metoda performAction()
     zavolá behavior.act(...) */

    public void performAction(ArrayList<NPC> npcs) {
        behavior.act(this,npcs);
    }

    /* ⭐ BONUS 4:
     metoda isAlive()
     vrací true/false */


    /* ⭐ BONUS 5:
     metoda printInfo()
     vypíše jméno + HP + typ chování */
}