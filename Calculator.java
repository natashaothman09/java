import java.util.Scanner;
public class Calculator {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        System.out.println("=== Simple Java Calcuator ===");
        System.out.println("Enter first number:");
        double num1 = scanner.nextDouble();
        System.out.println("Enter an operator (+,_,*,/):");
        char operator = scanner.next() .charAt(0);
        System.out.println("Enter the second number :");
        double num2=scanner.nextDouble();
        double result = 0;
        boolean validOperation = true;
        switch (operator) {
            case '+':
              result =num1+num2;
              break;
            case '-':
             result =num1-num2;
             break;
            case '*':
                result =num1*num2;
             break;
             case '/':
                 if (num2 == 0) {
                     System.out.println("Error: Cannot divided by zero.");
                                     validOperation= false;
                                }else{
                                    result = num1/num2;
                                }
                break;
                default:
                   System.out.println("Enter: Invalid operator. Please use +,-,*,or /.");
                                    validOperation=false;
                break;
            }if (validOperation) {
                  System.out.println("\nResult: " + num1 + " " + operator + " " + num2 + " = " +result);
                                    }
                                 scanner.close();
                                               }
                            }
                                                                                                                                               
                                    
                        
                                    
                                    
                                    
                                    
                                    
                                    
                                    
                                    
                                


        
        
        
    
