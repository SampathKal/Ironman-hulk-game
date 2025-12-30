import java.util.*;

class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Game name: Catch hulk");
        System.out.println("You have ten tries to make IronMan and Hulk on the same dot");
        System.out.println("");
        
        
        double ironx = Math.random() *10;
        double irony = Math.random() *20;
        double hulkx = Math.random() *10;
        double hulky = Math.random() *20;
        
        
        int iironx = (int)ironx;
        int iirony = (int)irony;
        int hhulkx = (int)hulkx;
        int hhulky = (int)hulky;
        IronMan i = new IronMan(iironx ,iirony ,2,2);
        Hulk h = new Hulk(hhulkx,hhulky , 2,2);
        int exit = 1;
        int attempts = 20;
       
       System.out.println("Starting positions . . . " + iironx + "," + iirony);
       System.out.println("Starting positions . . . " + hhulkx + "," + hhulky);
       
        while(exit==1){
    System.out.println("Choose player - 1 for IronMan, 2 for Hulk");
            int choice = sc.nextInt();
            
        if(choice == 1){
System.out.println("Your IronMan: 1-forward, 2-back, 3-left, 4-right , 5-shot, 6-fly");
            int action = sc.nextInt();
            if(action==1){
                i.forward();
            }
            else if(action==2){
                i.back();
            }
            else if(action==3){
                i.left();
            }
            else if(action==4){
                i.right();
            }
            else if(action==5){
                i.shot();
            }
            else if(action==6){
                i.fly();
            }
            attempts = attempts - 1;
            if(attempts<0){
            System.out.println("You lost :( because you are out of attempts");
            break;
            }
        }
        
        if(choice == 2){
            System.out.println("Your Hulk: 1-run, 2-attack ");
                int actions = sc.nextInt();
                if(actions == 1){
                    h.run();
                }
                else if(actions == 2) {
                    h.attack();
                }
        }
        
        System.out.println("You have " + attempts + " attempts left");
        
        for(int r = 0; r < 10 ; r++){
         for(int c = 0; c < 40 ; c++){
             if(c==i.x && r==i.y){
                 System.out.print("I");
             }
            else if(c==h.x && r==h.y) {
                System.out.print("H"); 
            }
            else{
                 System.out.print(".");
             }
        }
        System.out.println("");
        }
        
        
        //----------
        if (i.x == h.x && i.y == h.y){
            System.out.println("You won the game!");
            break;
        }
        
        if(attempts<0){
            System.out.println("You lost :( because you are out of attempts");
            break;
        }
        
        System.out.println("");
        System.out.println("");
        System.out.println("Do you want to still play? Yes = 1, No = 2");
        System.out.println("========================================");
        int leave = sc.nextInt();
        if(leave==1){
             System.out.println("ok");
        }
        else if(leave==2){
            exit = exit + 1 ;
            System.out.println("Thank you for playing :)");
        }
    }
    }
}


class Player{
    int x;
    int y;
    
    public Player(int x, int y){
        this.x = x;
        this.y = y;
    }
    public void forward(){
        y = y + 1;
        System.out.println("Moving forward . . . now in " + x + "," + y);
    }
    public void back(){
        y = y - 1;
        System.out.println("Moving back . . . now in " + x + "," + y );
    }
    public void left(){
        x = x + 1;
        System.out.println("Moving left . . . now in " + x + "," + y );
    }
    public void right(){
        x = x -1;
        System.out.println("Moving right . . . now in " + x + "," + y);
    }
}
class IronMan extends Player{
    int energy;
    int bullets;
    
    public IronMan(int x, int y, int energy, int bullets){
        super(x,y);
        this.energy = energy;
        this.bullets = bullets;
    }
    public void shot(){
        bullets = bullets - 1;
        if(bullets>0){
        System.out.println("Shot . . . " + bullets + " Bullet(s) left");
        }
        else{
            System.out.println("Your out of bullets");
        }
    }
    public void fly(){
        energy = energy - 1;
        if(energy>0){
        System.out.println("Flew . . . " + energy + " energy left");
        }
        else{
            System.out.println("Your out of energy");
        }
    }
    
}
class Hulk extends Player{
    int speed;
    int stamina;
    
    public Hulk(int x, int y, int stamina, int speed){
        super(x,y);
        this.stamina = stamina;
        this.speed = speed;
    }
    public void run(){
        speed = speed - 1;
        if(speed>0){
        System.out.println("Running . . . " + speed + " Speed left");
        }
        else{
            System.out.println("Your out of energy");
        }
    }
    public void attack(){
        stamina = stamina - 1;
        if(stamina>0){
        System.out.println("Attacking . . . " + stamina + " Stamina left");
        }
        else{
            System.out.println("Your out of energy");
        }
    }
    
}