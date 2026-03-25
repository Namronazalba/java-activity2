package NumToMonth;
import java.util.Scanner;

class index {
    static int numMonth(int x){
        switch (x) {
            case 1:
                return 31;
            case 2:
                return 28;
            case 3:
                return 31;
            case 4:
                return 30;
            case 5:
                return 31;
            case 6:
                return 30;
            case 7:
                return 31;
            case 8:
                return 31;
            case 9:
                return 30;
            case 10:
                return 31;
            case 11:
                return 30;
            case 12:
                return 31;
            default: return -1;
        }
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        while (true) {
            System.out.println("\n Enter month (1-12) or type \"exit\".");
            String input = scan.nextLine();

            if(input.equalsIgnoreCase("exit")){
                System.out.println("Program ended.");
                break;
            }

            try {
                int month = Integer.parseInt(input);
                int days = numMonth(month);

                if(days == -1){
                    System.out.println("Invalid month! Enter 1-12 only.");
                }else{
                    System.out.println("Number of days " + days);
                }


            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Enter number or \"exit\".");
            }
        }
        scan.close();
    }
    
}