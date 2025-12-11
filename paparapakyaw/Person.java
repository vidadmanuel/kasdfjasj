import java.util.Scanner;

public class Person {
    int[] ptsNeeded = {100,100};
    int[] checktitle = {0,0};
    String[] titles = {"Chef.", "Dr."};
    Scanner scanner = new Scanner(System.in);
    String[] nameActivity = {"Cooking", "Surgery"};
    int[] typeActivity = {0,0};
    int[] activityCount = {98,98};
    String[] rewardsName = {"Dragon Flaming Spear", "Phoenix Wings", "Preetty Boy Aura", "Golden Flaming Sword", "Diety Flaming Staff"};
   int[] rewardsId = {0,0,0,0,0};



   void bp (){
    System.out.println("");
    System.out.println("------------------------------------");
    System.out.println("this is users backpack");
    System.out.println(rewardsName[0] + " :" + rewardsId[0] + "x");
    System.out.println(rewardsName[1] + " :" + rewardsId[1] + "x");
    System.out.println(rewardsName[2] + " :" + rewardsId[2] + "x");
    System.out.println(rewardsName[3] + " :" + rewardsId[3] + "x");
    System.out.println(rewardsName[4] + " :" + rewardsId[4] + "x");
    System.out.println("---------------------------------------");
   }
}
