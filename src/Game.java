import java.util.*;

public class Game {

    Scanner sc = new Scanner(System.in);
    ArrayList<NPC> npcs = new ArrayList<>();

    public void start() {

        /* ✅ ZÁKLAD 7:
         vytvoř alespoň 3 NPC:
         - různé chování
         - přidej do seznamu*/
        AggressiveBehavior aggressive = new AggressiveBehavior();
        PassiveBehavior passive = new PassiveBehavior();
        RandomBehavior random = new RandomBehavior();

        NPC npc1 = new NPC("Rudolf", aggressive);
        NPC npc2 = new NPC("Roman", passive);
        NPC npc3 = new NPC("Jarmil", random);

        npcs.add(npc1);
        npcs.add(npc2);
        npcs.add(npc3);


        int choice;

        // ✅ ZÁKLAD 8: menu
        do {
            System.out.println("1 - další kolo");


            // ⭐ BONUS 5: odkomentuj
            // System.out.println("2 - vypiš NPC");

            // ⭐ BONUS 6:odkomentuj
            //System.out.println("3 - změň chování NPC");

            System.out.println("4 - konec");
            choice = sc.nextInt();
            sc.nextLine();

            // TODO načti volbu (patří do ✅ ZÁKLAD 8)


                /* ✅ ZÁKLAD 9:
                 každé NPC provede akci
                 hint: zkus použít for-each*/
            if (choice == 1) {
                if (npc1.getHp() > 0){
                    npc1.performAction(npcs);
                } else{
                    System.out.println("NPC 1 zemřelo :(");
                }
                if (npc2.getHp() > 0){
                    npc2.performAction(npcs);
                } else {
                    System.out.println("NPC 2 zemřelo :(");
                }
                if (npc3.getHp() > 0){
                    npc3.performAction(npcs);
                } else {
                    System.out.println("NPC 3 zemřelo :(");
                }
            }



            // ⭐ BONUS 6:
            // odstraň mrtvé NPC (hp <= 0)


            // ⭐ BONUS 7:
            // pokud zbyde 1 NPC → vypiš vítěze

            // ⭐ BONUS 5:
            if (choice == 2) {
                // TODO vypiš všechny NPC
            }

            // ⭐ BONUS 6:
            if (choice == 3) {
                // TODO vyber NPC (index)
                // TODO změň behavior
            }


        }while (choice != 4); {

        }
    //TODO podmínka(patří do ✅ ZÁKLAD 8) */)
}
}

