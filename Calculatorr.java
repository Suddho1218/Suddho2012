import java.util.*;
class Calculator
    {
        public static void main(String[] args)
        {
            Scanner sc=new Scanner(System.in);
            double res, a, b;
            char ch;
            System.out.println("Enter '+' for addition \nEnter '-' for subtraction");
            System.out.println("Enter '*' for multiplication \nEnter '/' for division");
            System.out.println("Enter '%' for finding the remainder");
            ch=sc.next().charAt(0);
            switch(ch)
                {
                    case '+':
                        System.out.println("Enter two numbers ");
                        a=sc.nextDouble();
                        b=sc.nextDouble();
                        res=a+b;
                        System.out.println("Sum = "+res);
                    break;
                    case '-':
                        System.out.println("Enter two numbers");
                        a=sc.nextDouble();
                        b=sc.nextDouble();
                        res=a-b;
                        System.out.println("Difference = "+res);
                    break;
                    case '*':
                        System.out.println("Enter two numbers");
                        a=sc.nextDouble();
                        b=sc.nextDouble();
                        res=a*b;
                        System.out.println("Product = "+res);
                    break;
                    case '/':
                        System.out.println("Enter two numbers");
                        a=sc.nextDouble();
                        b=sc.nextDouble();
                        res=a/b;
                        System.out.println("Quotient = "+res);
                    break;
                    case '%':
                        System.out.println("Enter two numbers");
                        a=sc.nextDouble();
                        b=sc.nextDouble();
                        res=a%b;
                        System.out.println("Remainder = "+res);
                    break;
                    default:
                        System.out.println("Wrong Choice");
                    break;
                }
        }
    }
