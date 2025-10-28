import java.util.Scanner;
public class IntoTheWoods
{
   public static void main(String[]args)
   {
      Scanner sc = new Scanner(System.in);
      //variables
      int health = 100;
      int strength;
      int damage;
      String pName1 = "Kevin";
      String pName2 = "David";
      int fRoller = (int)(Math.random()*15)+2; // random dice for fist attacks between 2 - 15
      int light_weaponRoller = (int)(Math.random()*50)+15; //random dice for light weapons between 15 - 50
      int heavy_weaponRoller = (int)(Math.random()*90)+50; //random dice for heavy weapons between 50 - 90

// Gabby 

        if(health > 0)
        {
          // reaches Landslide
          System.out.println(" Oh no! LANDSLIDE!");
          System.out.println("What will you do?- run straight, run left, or dont run?");
          String landslide = sc.nextLine();
          
          // player runs straght in landslide 
          if (landslide.equals("run straight")){
            System.out.println("You sucessfully ran away. You Survived! Your health is at " + health);
         
          // you reach a temple 
          System.out.println("You continue on and reach an ancint temple. You can enter or continue on the path. What will you do? (enter or continue)");
          String temple = sc.nextLine(); 
         
          // you enter the temple
          if (temple.equals("enter")){
            System.out.println("You enter the temple and find a statue room do you take the statue or leave it?(take or leave)");
            String statue = sc.nextLine();
            // you take statue
             if (statue.equals("take"))
          {
              System.out.println("You take the statue the walls around you start crumbling a giant boulder starts rolling towards you. you run and don't make it");
              System.out.println("Have you learned nothing from Indiana Jones?");
              health -= 100;}
             // you leave the statue
            if (statue.equals("leave")){
                health = health - 20;
                System.out.println("you chooose to leave the statue while walking out you get struck by an arrow in the knee from a trap");
                  System.out.println("Your health is at " + health);
                  System.out.println("You walk on your injered knee till you see smoke in the distance you run till you make it to a village. Congrats you escaped the Woods!");
                System.out.println(" you survived with "+ health+" health");
              }
            }
            
         
          // you dont go into the temple
          if (temple.equals("continue")){
          System.out.println("you continue on the path and find your way back to civilaization you made it out of the Woods Congrats.");
          System.out.println(" you survived with "+ health+" health"); 
          }
          }
          
          // you run left in landslide 
          if (landslide.equals("run left")) {
          health = health - 50;
          System.out.println("You have come to a dead end. Oh No! the landslide comes closer. -50 heath, your health is now at "+ health);
         
          // you reach the canibal camp
          System.out.println(" even though you are hurt you continue on, eventually you reach a camp of canibals do you go in to see if they have supplies that could aid you or try to walk past? (go in or walk past)");
          String canibal = sc.nextLine();
          
          // you go into canibal camp
          if (canibal.equals("go in")){
              System.out.println("you enter and get attacked by the cannibals they tie you up and roast you on the fire");
              health = health - 100;
            System.out.print("they ate good at your expense HAHA");}
          
            // they walk past the canibals
            if(canibal.equals("walk past")){
             
              System.out.println(" you get away safely and but trip over a rock -10 health");
              health = health - 10;
              System.out.println("Your health is now at " + health);
              System.out.println("After a while you make it to civilaization once again. Congrats you made it out of the woods");
              System.out.println(" you survived with "+ health+" health"); 
            }
         
         }
        
        
        
        
        
        // player dosn't run in landslide
        if(landslide.equals("don't run")){
            health = health - 100;
            System.out.println("HAHA YOU DIED! why wouldn't you run?! Your really dumb");
          }
}
          
            
           
 
          
          
          } //end of main method
          } // end of class  