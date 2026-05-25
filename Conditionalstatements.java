import java.util.Scanner;
public class Conditionalstatements{
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("===Simple if Statement===\n");
        int age=20;
        if (age >=18){
            System.out.println("you are an adult");
        }
        int temperature=35;
        if(temperature > 30){
             System.out.println("Its hot today!");
             System.out.println("Stay hydrated.");
        
        }
        System.out.println("\n===if-else Statement ===\n");
        int number= 7;
        if (number%2==0){
            System.out.println(number+"is even ");
        }else{
            System.out.println(number+"is odd");
            int voterAge=16;
            if (voterAge>=18){
                System.out.println("you can vote yet.");
                
            }else{
                System.out.println("you cannot vote yet.");
                System.out.println("Wait "+(18-voterAge)+"more years");
                
            } 
        }                                                                                                                                                                      
                System.out.println("\n===if-else if-else Ladder===\n");
                int score=75;
                System.out.println("score:" +score);
                if (score>=90){
                    System.out.println("Grade:A(Exellent)");
        }else if (score>=80){
                    System.out.println("Grade:B(very Good)");
        }else if (score>70){
                    System.out.println("Grade:C(good)");
        }else if (score>=60){
                    System.out.println("Grade:D(Satisfactory)");
        }else if (score>=50){
            System.out.println("Grade:E(Pass)");
        }else{
            System.out.println("Grade:F(Fail)");
        }
        int day=3;
            System.out.println("\nDay number:" + day);
        if (day==1){
            System.out.println("Monday");
        }else if (day==2){
            System.out.println("Tuesday");
        }else if (day==3){
            System.out.println("Wednesdy");
        }else if (day==4){
            System.out.println("Thrusday");
        }else if(day==5){
            System.out.println("Friday");
        }else if (day==6){
            System.out.println("Saturday");
        }else if (day==7){
            System.out.println("Sunday");
        }else{
            System.out.println("invalid day");
        }
        System.out.println("\n===Nested if Statements==\n");
        
    
        int studentAge =22;
        boolean hasID=true;
        if(studentAge>=18){
            if (hasID){
                System.out.println("Entry allowed.");
            }else{
                System.out.println("Please show your ID");
            }
        }else{
            System.out.println("Entry not allowed.Must be 18+");
        }
        System.out.println("\n==switch-case Statement===\n");
        int dayNumber =5;
        System.out.println("Day number:"+dayNumber);
        switch(dayNumber){
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wesneday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("saturday");
                break;
            case 7:
                System.out.println("sunday");
                break;
                default:
                System.out.println("Invalid day");
            }
            String month="March";
            System.out.println("\nMonth:"+month);
            switch(month){
                case"January":
                case"February":
                case"March":
                  System.out.println("Q1-First Quarter");
                  break;
                case"April":
                case"May":
                case"June":
                  System.out.println("Q2-Second Quarter");
                  break;
            
            
            
                
                
            
        }
        
        
        
    }
}
                                   