import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

//can you edit this make the status, temps, state, pulse and operation site change values like in a normal surgery procedure sometimes things change when the procedure are ongoing 

public class SurgeryMinigame extends Main {

  
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] diagnosisName = {"Nose Job", "Brain tumor", "Lung tumor", "Fever"};
        int[] diagnosis = {0,0,0,0};
        
        //generated values
        double generateTemp = random.nextDouble(98.2, 102.3);
        String[] surgarea = {"Very clean", "Dirty"};
        int generatestate = random.nextInt(0,3);
        int generatepulse = random.nextInt(0,3);
        int generateArea = random.nextInt(0, 2);

        //player status
        
        String[] status = {"Temperature","Pulse","Status","Operation site"};
        double TempStats = generateTemp;
        String[] patientState = {"Deep Sleep", "Unconscius", "Conscious", "Awake"};
        String[] pulse = {"Strong", "Steady", "Weak", "Heart stopped" };
        int[] toolsId = {0,1,2,3,4,5,6,7,8,9,10,11,12,13};

        String[] TOOLS_DESCRIPTION = {
    "",
    "Surgical Antiseptic to clean the area ",    // 1 - Clean area
    "Surgical Anesthetic to put the patient to sleep",    // 2 - Put to sleep
    "Surgical Scalpel to cut open",       // 3 - Cut open
    "Surgical Sponge to see clear",        // 4 - Clean visibility
    "Surgical Splint to fix broken bones",        // 5 - Fix broken bones
    "Surgical Stitches to close wounds/incisions",      // 6 - Close wounds
    "Surgical Antibiotics to address Temperatutre or Fever",   // 7 - Treat fever/infection
    "Surgical Defibrillator to restart heart ", // 8 - Restart heart
    "Surgical Transfusion to address patients pulse",   // 9 - Weak pulse
    "Surgical Clamp to control bleeding",         // 10 - Control bleeding
    "Surgical Pins to remove bone debris",          // 11 - Fix fractures
    "Surgical Lab Kit to diagnose bacteria"        // 12 - Diagnose bacteria
};

        String[] TOOL_USE_TEMPLATE = {
    "",

    // 1 - Surgical Antiseptic
    "You apply the Surgical Antiseptic. The surgical area is now clean and disinfected.",

    // 2 - Surgical Anesthetic
    "You administer Surgical Anesthetic. The patient slowly becomes numb and relaxed.",

    // 3 - Surgical Scalpel
    "You use the Surgical Scalpel. A precise incision is made.",

    // 4 - Surgical Sponge
    "You use the Surgical Sponge to absorb blood and improve visibility.",

    // 5 - Surgical Splint
    "You place a Surgical Splint, stabilizing the broken bone.",

    // 6 - Surgical Stitches
    "You carefully apply Surgical Stitches to close the wound.",

    // 7 - Surgical Antibiotics
    "You administer Surgical Antibiotics. Infection and fever begin to reduce.",

    // 8 - Surgical Defibrillator
    "You activate the Surgical Defibrillator. A shock is delivered to restart the heart!",

    // 9 - Surgical Transfusion
    "You begin a Surgical Transfusion. The patient's blood levels stabilize.",

    // 10 - Surgical Clamp
    "You apply a Surgical Clamp to control bleeding.",

    // 11 - Surgical Pins
    "You insert Surgical Pins to secure the fractured bone.",

    // 12 - Surgical Lab Kit
    "You use the Surgical Lab Kit to analyze samples and identify infections or bacteria."
};

        String[] TOOLS = {
        "",
        "Surgical Antiseptic",    // Clean area
        "Surgical Anesthetic",    // Put to sleep
        "Surgical Scalpel",       // Cut open
        "Surgical Sponge",        // Clean visibility
        "Surgical Splint",        // Fix broken bones
        "Surgical Stitches",      // Close wounds
        "Surgical Antibiotics",   // Treat fever/infection
        "Surgical Defibrillator", // Restart heart
        "Surgical Transfusion",   // Weak pulse
        "Surgical Clamp",         // Control bleeding
        "Surgical Pins",          // Fix fractures
        "Surgical Lab Kit",       // Diagnose bacteria

    };


    String[] rewardsName = {"Dragon Flaming Spear", "Phoenix Wings", "Pretty Boy Aura", "Golden Flaming Sword", "Diety Flaming Staff"};
    int[] rewardsId = {0,0,0,0,0};

    int rng = random.nextInt(0, 5);






    void stabilizeit(){
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║           PATIENT STABILIZATION REQUIRED                  ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
        System.out.println("\n┌─ PATIENT STATUS ─────────────────────────────────────────┐");
        System.out.printf("│  Pulse:          %-40s│%n", pulse[generatepulse]);
        System.out.printf("│  Status:         %-40s│%n", patientState[generatestate]);
        System.out.printf("│  Temperature:    %-40.1f°F│%n", TempStats);
        System.out.printf("│  Surgery Area:   %-40s│%n", surgarea[generateArea]);
        System.out.println("└──────────────────────────────────────────────────────────┘");

        System.out.println("(10) Use " + TOOLS_DESCRIPTION[10]);
        System.out.println("(2) Use " + TOOLS_DESCRIPTION[2]);
        System.out.println("(7) Use " + TOOLS_DESCRIPTION[7]);
        System.out.println("(1) Use " + TOOLS_DESCRIPTION[1]);
        
    }

    void Surgphase (){
        //nose job
      
        if (diagnosis[0] == 1) {
            int incision = 0;
            int[] inputs = new int[4];
        for (int i = 0; i < 4; i++) {
            if (i == 0) {
                System.out.println("\n╔════════════════════════════════════════════════════════════╗");
                System.out.println("║              PATIENT IS NOW STABLE                         ║");
                System.out.println("║              BEGIN SURGICAL PROCEDURE                      ║");
                System.out.println("╚════════════════════════════════════════════════════════════╝");
            }
            
            System.out.println("\n┌─ PROCEDURE: NOSE JOB ────────────────────────────────────┐");
            System.out.printf("│  Pulse:          %-40s│%n", pulse[generatepulse]);
            System.out.printf("│  Status:         %-40s│%n", patientState[2]);
            System.out.printf("│  Temperature:    %-40.1f°F│%n", TempStats);
            System.out.printf("│  Surgery Area:   %-40s│%n", surgarea[generateArea]);
            if (incision == 1) {
                System.out.printf("│  Open incisions:   %-40s│%n", incision);
            }
            System.out.println("└──────────────────────────────────────────────────────────┘");
            
            // Priority suggestion system
            if (i == 0) {
                System.out.println("PRIORITY: Sterilize area before beginning");
            } else if (i == 1) {
                System.out.println("PRIORITY: Apply anesthesia to prevent pain");
            } else if (i == 2 && incision == 0) {
                System.out.println("PRIORITY: Make incision to access surgical area");
            } else if (incision == 1) {
                System.out.println("PRIORITY: Close open incision immediately");
            }
            
            System.out.println("(1) Use " + TOOLS_DESCRIPTION[1]);
            System.out.println("(2) Use " + TOOLS_DESCRIPTION[2]);
            System.out.println("(3) Use " + TOOLS_DESCRIPTION[3]);
            System.out.println("(6) Use " + TOOLS_DESCRIPTION[6]);
            
            System.out.println("├──────────────────────────────────────────────────────────┤");
            System.out.println("│  Solution Hint: 1 → 2 → 3 → 6                            │");
            System.out.println("└──────────────────────────────────────────────────────────┘");
            System.out.print("\n► Enter tool to use: ");
            inputs[i] = scanner.nextInt();
            System.out.println("\n" + TOOL_USE_TEMPLATE[inputs[i]]);

            if (inputs[i] == 3) {
                incision += 1;
            }
        }
    
        // ===============================================
        //  ORDER-INDEPENDENT SUCCESS CHECK FOR NOSE JOB
        // ===============================================
        int count1 = 0, count2 = 0, count3 = 0, count6 = 0;
        
        for (int in : inputs) {
            switch (in) {
                case 1 -> count1++;
                case 2 -> count2++;
                case 3 -> count3++;
                case 6 -> count6++;
            }
        }
        
        boolean success = count1 == 1 && count2 == 1 && count3 == 1 && count6 == 1;
        
        if (success) {
            System.out.println("FINAL PATIENT STATUS");
            System.out.println("\n┌─ PROCEDURE: NOSE JOB ────────────────────────────────────┐");
            System.out.printf("│  Pulse:          %-40s│%n", pulse[generatepulse]);
            System.out.printf("│  Status:         %-40s│%n", patientState[generatestate]);
            System.out.printf("│  Temperature:    %-40.1f°F│%n", TempStats);
            System.out.printf("│  Surgery Area:   %-40s│%n", surgarea[generateArea]);
            System.out.println("└──────────────────────────────────────────────────────────┘");
            System.out.println("\n╔════════════════════════════════════════════════════════════╗");
            System.out.println("║                    SUCCESS!                                ║");
            System.out.println("╠════════════════════════════════════════════════════════════╣");
            System.out.println("║  You have successfully given the patient a PERFECT nose!   ║");
            System.out.printf("║  BONUS REWARD: %-43s ║%n", rewardsName[rng]);
            System.out.println("╚════════════════════════════════════════════════════════════╝\n");
            rewardsId[rng] += 1;
            diagnosis[0] = 0;
        }
        else {
            System.out.println("\n╔════════════════════════════════════════════════════════════╗");
            System.out.println("║                    FAILURE!                                ║");
            System.out.println("╠════════════════════════════════════════════════════════════╣");
            System.out.println("║  You have given the patient a TERRIBLE nose                ║");
            System.out.println("╚════════════════════════════════════════════════════════════╝\n");
        }
    }
        //brain tumor
        else if (diagnosis[1] == 1) {

        int incisions = 0;
        int[] inputs = new int[12];
    for (int i = 0; i < 12; i++) {
        if (i == 0) { 
            System.out.println("\n╔════════════════════════════════════════════════════════════╗");
            System.out.println("║              PATIENT IS NOW STABLE                         ║");
            System.out.println("║              BEGIN SURGICAL PROCEDURE                      ║");
            System.out.println("╚════════════════════════════════════════════════════════════╝");
        }
        System.out.println("\n┌─ PROCEDURE: BRAIN TUMOR ─────────────────────────────────┐");
        System.out.printf("│  Pulse:          %-40s│%n", pulse[generatepulse]);
        System.out.printf("│  Status:         %-40s│%n", patientState[generatestate]);
        System.out.printf("│  Temperature:    %-40.1f°F│%n", TempStats);
        System.out.printf("│  Surgery Area:   %-40s│%n", surgarea[generateArea]);
        if (incisions > 0) {
            System.out.printf("│  Open Incisions: %-40d│%n", incisions);
        }
        System.out.println("└──────────────────────────────────────────────────────────┘");
        System.out.println("");
        
        // Priority suggestion system
        if (i == 0) {
            System.out.println("PRIORITY: Sterilize area before beginning");
        } else if (i == 1) {
            System.out.println("PRIORITY: Apply anesthesia for brain surgery");
        } else if (i == 2 && incisions == 0) {
            System.out.println("PRIORITY: Make initial incision to access brain");
        } else if (incisions > 0 && incisions < 5) {
            System.out.println("PRIORITY: Continue making incisions to expose tumor");
        } else if (incisions == 5) {
            System.out.println("CRITICAL: Close all incisions immediately! (" + incisions + " open)");
        } else if (incisions > 0) {
            System.out.println("PRIORITY: Close remaining incisions (" + incisions + " open)");
        }
        
        System.out.println("(1) Use " + TOOLS_DESCRIPTION[1]);
        System.out.println("(2) Use " + TOOLS_DESCRIPTION[2]);
        System.out.println("(3) Use " + TOOLS_DESCRIPTION[3]);
        System.out.println("(6) Use " + TOOLS_DESCRIPTION[6]);
        System.out.println("├──────────────────────────────────────────────────────────┤");
        System.out.println("│  Solution Hint: 1 → 2 → 3(×5) → 6(×5)                    │");
        System.out.println("└──────────────────────────────────────────────────────────┘");
        System.out.print("\n► Enter tool to use: ");
        inputs[i] = scanner.nextInt();
        System.out.println("\n" + TOOL_USE_TEMPLATE[inputs[i]]);
        System.out.println("");
        
        if (inputs[i] == 3) {
            incisions += 1;
        }
        if (inputs[i] == 6) {
            incisions -= 1;
        }
    }
    
    // ===============================================
    //  ORDER-INDEPENDENT SUCCESS CHECK FOR BRAIN TUMOR
    // ===============================================
    int count1 = 0, count2 = 0, count3 = 0, count6 = 0;
    
    for (int in : inputs) {
        switch (in) {
            case 1 -> count1++;
            case 2 -> count2++;
            case 3 -> count3++;
            case 6 -> count6++;
        }
    }
    
    boolean success = count1 == 1 && count2 == 1 && count3 == 5 && count6 == 5;
    
    if (success) {
        System.out.println("");
        System.out.println("FINAL PATIENTS STATUS");
        System.out.println("\n┌─ PROCEDURE: BRAIN TUMOR ─────────────────────────────────┐");
        System.out.printf("│  Pulse:          %-40s│%n", pulse[generatepulse]);
        System.out.printf("│  Status:         %-40s│%n", patientState[generatestate]);
        System.out.printf("│  Temperature:    %-40.1f°F│%n", TempStats);
        System.out.printf("│  Surgery Area:   %-40s│%n", surgarea[generateArea]);
        System.out.println("└──────────────────────────────────────────────────────────┘");
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                    SUCCESS!                                ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║  You have successfully removed the Brain tumor!            ║");
        System.out.printf("║  BONUS REWARD: %-43s ║%n", rewardsName[rng]);
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
        rewardsId[rng] += 1;
        diagnosis[1] = 0;
    } else {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                    FAILURE!                                ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║  You cut the Brain tumor wrong and it exploded             ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
    }
        }
        //broken jaw
        else if (diagnosis[2] == 1) {

    int shattered = 2; 
    int broken = 2;
    int incisions = 0;

    int[] inputs = new int[9];

    for (int i = 0; i < 9; i++) {

        if (i == 0) {
            System.out.println("\n╔════════════════════════════════════════════════════════════╗");
            System.out.println("║              PATIENT IS NOW STABLE                         ║");
            System.out.println("║              BEGIN SURGICAL PROCEDURE                      ║");
            System.out.println("╚════════════════════════════════════════════════════════════╝");
        }

        System.out.println("\n┌─ PROCEDURE: BROKEN JAW ──────────────────────────────────┐");
        System.out.printf("│  Pulse:          %-40s│%n", pulse[generatepulse]);
        System.out.printf("│  Status:         %-40s│%n", patientState[generatestate]);
        System.out.printf("│  Temperature:    %-40.1f°F│%n", TempStats);
        System.out.printf("│  Surgery Area:   %-40s│%n", surgarea[generateArea]);

        if (incisions == 2) {
            System.out.println("│  Open incisions : " + incisions);
            System.out.println("│  Crushed bones : " + broken);
            System.out.println("│  Bone debris : " + shattered);
        } 
        else if (incisions == 1 && i == 2) {
            System.out.println("│  Open incisions : " + incisions);
        }
        else if (incisions == 1 && shattered == 0 && broken == 0) {
            System.out.println("│  Open incisions : " + incisions);
            System.out.println("│  Crushed bones : " + broken);
            System.out.println("│  Bone debris : " + shattered);
        }

        System.out.println("└──────────────────────────────────────────────────────────┘");
        System.out.println("");
        
        // Priority suggestion system
        if (i == 0) {
            System.out.println("PRIORITY: Sterilize area before beginning");
        } else if (i == 1 && incisions == 0) {
            System.out.println("PRIORITY: Make incisions to access jaw");
        } else if (incisions == 2 && shattered > 0) {
            System.out.println("PRIORITY: Remove bone debris (" + shattered + " remaining)");
        } else if (incisions == 2 && shattered == 0 && broken > 0) {
            System.out.println("PRIORITY: Fix crushed bones (" + broken + " remaining)");
        } else if (incisions > 0 && shattered == 0 && broken == 0) {
            System.out.println("CRITICAL: Close all incisions! (" + incisions + " open)");
        }
        
        System.out.println("(1) Use " + TOOLS_DESCRIPTION[1]);
        System.out.println("(3) Use " + TOOLS_DESCRIPTION[3]);
        System.out.println("(11) Use " + TOOLS_DESCRIPTION[11]);
        System.out.println("(6) Use " + TOOLS_DESCRIPTION[6]);
        System.out.println("(5) Use " + TOOLS_DESCRIPTION[5]);
        System.out.println("├──────────────────────────────────────────────────────────┤");
        System.out.println("│  Solution Hint: 1 → 3(×2) → 5(×2) → 11(×2) → 6(x2)       │");
        System.out.println("└──────────────────────────────────────────────────────────┘");
        System.out.print("\n► Enter tool to use: ");

        inputs[i] = scanner.nextInt();
        System.out.println("\n" + TOOL_USE_TEMPLATE[inputs[i]]);

        // TOOL EFFECTS
        if (inputs[i] == 3) {
            incisions += 1;
        }
        else if (inputs[i] == 11) {
            shattered -= 1;
            System.out.printf("\n[INFO] Open incisions: %d | Crushed bones: %d | Bone debris: %d%n", 
                incisions, broken, shattered);
        }
        else if (inputs[i] == 5) {
            broken -= 1;
            System.out.printf("\n[INFO] Open incisions: %d | Crushed bones: %d | Bone debris: %d%n", 
                incisions, broken, shattered);
        }
        else if (inputs[i] == 6) {
            incisions -= 1;
            System.out.printf("\n[INFO] Open incisions: %d | Crushed bones: %d | Bone debris: %d%n", 
                incisions, broken, shattered);
        }
    }

    // ===============================================
    //  ORDER-INDEPENDENT SUCCESS CHECK (BROKEN JAW)
    // ===============================================
    int count1 = 0, count3 = 0, count5 = 0, count11 = 0, count6 = 0;

    for (int in : inputs) {
        switch (in) {
            case 1 -> count1++;
            case 3 -> count3++;
            case 5 -> count5++;
            case 11 -> count11++;
            case 6 -> count6++;
        }
    }

    boolean success = count1 == 1 && count3 == 2 && count5 == 2 && count11 == 2 && count6 == 2;

    if (success) {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                    SUCCESS!                                ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║  You have successfully straightened the broken jaw!        ║");
        System.out.printf("║  BONUS REWARD: %-43s ║%n", rewardsName[rng]);
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
        rewardsId[rng] += 1;
        diagnosis[2] = 0;

    } else {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                    FAILURE!                                ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║  You have extracted the wrong bone debris                  ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");
    }

        }

        //fever
        else if (diagnosis[3] == 1) {
        double normfever = 97.2;
        double fevertemp = random.nextDouble(107.2, 110.3);
        TempStats = fevertemp;

        int[] inputs = new int[100];
        int actionCount = 0;

        for (int i = 0; i < 100; i++) {

            if (i == 0) {
                System.out.println("\n╔════════════════════════════════════════════════════════════╗");
                System.out.println("║              PATIENT HAVE A HIGH FEVER                     ║");
                System.out.println("║              BEGIN SURGICAL PROCEDURE                      ║");
                System.out.println("╚════════════════════════════════════════════════════════════╝");
            }

            System.out.println("\n┌─ PROCEDURE: HIGH FEVER ────────────────────────────────────┐");
            System.out.printf("│  Pulse:          %-40s│%n", pulse[generatepulse]);
            System.out.printf("│  Status:         %-40s│%n", patientState[generatestate]);
            System.out.printf("│  Temperature:    %-40.1f°F│%n", TempStats);
            System.out.printf("│  Surgery Area:   %-40s│%n", surgarea[generateArea]);
            System.out.println("└──────────────────────────────────────────────────────────┘");
            System.out.println("");

            // Priority suggestion system for fever
            if (TempStats > 105.0) {
                System.out.println("CRITICAL: Extremely high fever! Use antibiotics now!");
            } else if (TempStats > 100.0) {
                System.out.println("PRIORITY: Fever still elevated, continue antibiotics");
            } else if (TempStats > normfever && TempStats <= 100.0) {
                System.out.println("PRIORITY: Almost normal, one more dose should do it");
            }
            
            System.out.println("(1) Use " + TOOLS_DESCRIPTION[1]);
            System.out.println("(2) Use " + TOOLS_DESCRIPTION[2]);
            System.out.println("(3) Use " + TOOLS_DESCRIPTION[3]);
            System.out.println("(7) Use " + TOOLS_DESCRIPTION[7]);
            System.out.println("(9) Use " + TOOLS_DESCRIPTION[9]);

            System.out.println("├──────────────────────────────────────────────────────────┤");
            System.out.println("│  Solution Hint: 7 (Antibiotics to reduce fever)          │");
            System.out.println("└──────────────────────────────────────────────────────────┘");

            System.out.print("\n► Enter tool to use: ");
            inputs[actionCount] = scanner.nextInt();

            System.out.println("\n" + TOOL_USE_TEMPLATE[inputs[actionCount]]);

            if (inputs[actionCount] == 7) {
                double randgos = random.nextDouble(1.2, 2.4);
                TempStats -= randgos;
            }

            actionCount++;

            // Stop early if fever reaches normal
            if (TempStats <= normfever) {
                break;
            }
        }

        // ===============================================
        //  ORDER-INDEPENDENT SUCCESS CHECK FOR FEVER
        // ===============================================
        // Success is simply reaching normal temperature
        if (TempStats <= normfever) {
            System.out.println("\n╔════════════════════════════════════════════════════════════╗");
            System.out.println("║                    SUCCESS!                                ║");
            System.out.println("╠════════════════════════════════════════════════════════════╣");
            System.out.println("║  You have successfully cured the high fever of the patient!║");
            System.out.printf("║  BONUS REWARD: %-43s ║%n", rewardsName[rng]);
            System.out.println("╚════════════════════════════════════════════════════════════╝\n");

            rewardsId[rng] += 1;
            diagnosis[3] = 0;
        } 
        else {
            System.out.println("\n╔════════════════════════════════════════════════════════════╗");
            System.out.println("║                    FAILURE!                                ║");
            System.out.println("╠════════════════════════════════════════════════════════════╣");
            System.out.println("║    The fever has become a virus inside the patient         ║");
            System.out.println("╚════════════════════════════════════════════════════════════╝\n");
        }
        }
        System.out.println("");
    }

 
    



    void CheckStability() {
    boolean isStable = false;
    String[] normalState = {"Deep Sleep", "Unconscius"};
    String[] normalPulse = {"Strong", "Steady"};
    double normaltemp = 99.6;
    String[] normalsurgarea = {"Very clean"};

    while (!isStable) {
                System.out.println("\n╔══════════════════════════════════════════════════════════╗");
                System.out.println("║              PATIENT STATUS SHOULD BE                       ║");
                System.out.println("══════════════════════════════════════════════════════════════");
                System.out.printf("│  Pulse:          %-40s│%n", normalPulse[0] + " or " + normalPulse[1]);
                System.out.printf("│  Status:         %-40s│%n", normalState[0] + " or " + normalState[1]);
                System.out.printf("│  Temperature:    %-40.1f°F│%n", normaltemp);
                System.out.printf("│  Surgery Area:   %-40s│%n", normalsurgarea[0]);
                System.out.println("└───────────────────────────────────────────────────────────────┘");


        stabilizeit();
        System.out.println("");

        System.out.print("\n► Enter tool to use: ");
        int stabit = scanner.nextInt();

        switch (stabit) {
            case 10:
                if (generatepulse <= 1) {
                    pulse[generatepulse] = normalPulse[0];
                } else {
                    generatepulse -= 1;
                }
                break;
            case 7:
                TempStats -= 1.2;
                break;
            case 2:
                if (generatestate > 0) {
                    generatestate -= 1;
                }
                break;
            case 1:
                generateArea = 0;
                break;
            default:
                System.out.println("⚠ Invalid tool! Patient condition may worsen!");
                break;
        }
    
        
        // Check stability
        boolean stablePulse = pulse[generatepulse].equals(normalPulse[0]) || 
                              pulse[generatepulse].equals(normalPulse[1]);
        boolean stableState = patientState[generatestate].equals(normalState[0]) || 
                              patientState[generatestate].equals(normalState[1]);
        boolean stableTemp = TempStats <= normaltemp;
        boolean stableArea = generateArea == 0;
        
        if (stablePulse && stableState && stableTemp && stableArea) {
            isStable = true;
        } else {
            System.out.println("WARNING: Patient still not stable!");
            if (stabit != 10 && stabit != 7 && stabit != 2 && stabit != 1) {
                System.out.println("⚠ Use proper tools to prioritize patient stabilization!\n");
            }
        }


    }
        Surgphase();
    }
    



void starthere(){
    System.out.println("\n╔════════════════════════════════════════════════════════════╗");
    System.out.println("║              SURGERY SIMULATOR v1.0                        ║");
    System.out.println("╚════════════════════════════════════════════════════════════╝");
    System.out.println("\n  [1] Start Surgery");
    System.out.println("  [2] Quit Surgery");
    System.out.print("\n► Enter choice: ");
    int c = scanner.nextInt();

    int a = random.nextInt(0,4);
    // int a = 0; // Use this for testing specific surgery
    
    switch (a) {
        case 0:
            // nose
            System.out.println("");
            diagnosis[0] = 1;
            CheckStability();
            break;
            
        case 1:
            //brain
            System.out.println("");
            diagnosis[1] = 1;
            CheckStability();
            break;
            
        case 2:
        //jaw
            System.out.println("");
            diagnosis[2] = 1;
            CheckStability();
            break;
            
        case 3:
            //fever
            System.out.println("");
            diagnosis[3] = 1;
            Surgphase();
            break;
    
        default:
            break;
    }
        

    }




    
String[] noseJobSolution = {
    "Surgical Antiseptic",
    "Surgical Anesthetic",
    "Surgical Scalpel",
    "Surgical Stitches"
};

String[] brainTumorSolution = {

    "Surgical Antiseptic",
    "Surgical Anesthetic",
    "Surgical Scalpel",
    "Surgical Scalpel",
    "Surgical Scalpel",
    "Surgical Scalpel",
    "Surgical Scalpel",
    "Surgical Stitches",
    "Surgical Stitches",
    "Surgical Stitches",
    "Surgical Stitches",
    "Surgical Stitches",

};


String[] brokenJaw = {
    "Surgical Antiseptic",
    "Surgical Scalpel",
    "Surgical Scalpel",
    "Surgical Pins",
    "Surgical Pins",
    "Surgical Splint",
    "Surgical Splint",
    "Surgical Stitches",
    "Surgical Stitches"
};

String[] feversolution = {
    "Surgical Antiseptic",
    "Surgical Antibiotics",
    "Surgical Antibiotics",
    "Surgical Antibiotics",
    "Surgical Antibiotics",
    "Surgical Antibiotics",
};

}