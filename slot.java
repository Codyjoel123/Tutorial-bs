import java.util.Random;
import java.util.Scanner;

public class slot {
    public static void main(String[] args) throws InterruptedException{
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();
        int balance = 100;
        String [] emojis = {"🎶","✅","❤️","😶‍🌫️","🐕"};
        System.out.println("Welcome to Casino of DOOM!");


        while(balance > 0){
            System.out.println("Do you want to play?, ");
            String value = scanner.nextLine();
            if(value.equalsIgnoreCase("no")){break;}
            if(!value.equalsIgnoreCase("yes")){System.out.println("Type a proper response"); continue;}
            int i = rand.nextInt(emojis.length);
            int j = rand.nextInt(emojis.length);
            int k = rand.nextInt(emojis.length);
            System.out.printf("your balance is %d%n", balance);
            System.out.println("Place your bet: ");
            int money = scanner.nextInt();
            scanner.nextLine();
            if(money <= 0 || money>balance){System.out.println("Invalid amount betted, try again"); continue;}
            balance-=money;
            System.out.println("Spinning.....");
            Thread.sleep(5000);
            System.out.println(emojis[i] + " | " + emojis[j] + " | " + emojis[k]);
            if(i == j && j == k ){
                System.out.println("You hit the jackpot!!!");
                balance +=10*money;
            }
            else if(i == j || j==k || i == k){
                System.out.println("Good hit!");
                balance +=5*money;
            }
            else{System.out.println("You suck, lost everything to a game 🤣");}
            System.out.println();
        }
        System.out.printf("your balance is %d%n", balance);
        System.out.println("Make sure to come around another time! 😉");
        scanner.close();
    }
}
