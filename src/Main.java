//import java.util.Scanner;
//

import org.w3c.dom.ls.LSOutput;

import java.net.InetAddress;
import java.util.Scanner;

////TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
//// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//import java.util.Scanner;
//
//    import java.util.Scanner;
//     public class Main{
//         public static void main(String []args){
//             Scanner obj=new Scanner(System.in);
//             System.out.println("Enter Long Name");
//             String longname= obj.nextLine();
//             System.out.println(longname);
//             System.out.println("enter short name");
//             String shortname=obj.next();
//             System.out.println(shortname);
//             System.out.println("enter the age");
//             int age= obj.nextInt();
//             System.out.println(age);
//             System.out.println("Are You good in all subjects");
//             boolean subject= obj.hasNextBoolean();
//             System.out.println(subject);
//
//
//         }
//
//     }
// ARTHIMETIC OPERATIONS
//public class Main{
//    public static void main(String[] args){
//        int a=5;
//        float b=2.5f;
//        float c=3.0f;
//        System.out.println("Addition of a + a");
//        System.out.println(a+a);
//
//        System.out.println("subtraction of a-b");
//        System.out.println(a-b);
//
//        System.out.println("division od b/a");
//        System.out.println(b/a);
//
//        System.out.println("moduluos of c%b");
//        System.out.println(c%b);
//
//        System.out.println("mutlipy by a*a");
//        System.out.println(a*a);
//
//    }
//}

//UNARY OPERATORS
//public class Main{
//    public static void main(String[] args){
//        int e=12;
//        System.out.println(++e);
//        System.out.println(e++);
//        System.out.println(--e);
//        System.out.println(e--);
//        System.out.println(e);
//        boolean a=true;
//        boolean b=(!a);
//        System.out.println(b);
//
//    }
//}
//

//TERNARY OPRATOrs
//public class Main{
//    public static void main(String[]args){
//        int n1=20 ,n2=10,var;
//        var=(n1>n2)?n1:n2;
//        System.out.println("max is="+var);
//    }
//}

//STRING METHODS
//length()
//public class Main{
//    public static void main(String[]args){
//        String name= "Beautiful";
//        name.length();
//        System.out.println(name.length());
//    }
//}

//charAt(),concat
//public class Main{
//    public static void main(String[]args){
//    String name="Reddy";
//    String surname="Arti";
//    //System.out.println(name.concat(surname));
//      //  System.out.println(name + " is a " + (surname));
//    //System.out.println(name.charAt(0));
//
//    }
//}

//string substring(int beginindex),endindex,compareTo
//public class Main {
//    public static void main(String[] args) {
//        String statement="I am Happy";
//        String substring=statement.substring(5);

//        String statement2="my name is arti";
//        String substring2=statement2.substring(0,7);
//        System.out.println(substring2);
//       // System.out.println(substring);

/* compareTo methos all
//        String name="Arti";
//        String name2="Arti";
//        int result=name.compareTo(name2);
//        System.out.println(result);


//        String name="Arti";
//        String name2="marti";
//        int result=name.compareTo(name2);
//        System.out.println(result);

//        String name="arti";//positive integer
//        String name2="brti";//negative integer
//        int result=name.compareTo(name2);
//        System.out.println(result);
*/

        //tolowrcase,uppercase,trim,replace
//        String name="Arti";
//        System.out.println(name.toUpperCase());
//        System.out.println(name.toLowerCase());

//          String name="     Arti Reddy     ";
//          System.out.println(name);
//          System.out.println(name.trim());

//        String name=" ketki kumar";
//        System.out.println(name.replace('k','o'));


        //Math function
//        System.out.println(Math.floor(2.56));
//        System.out.println(Math.ceil(2.56));
//        System.out.println(Math.abs(-5));
//        System.out.println(Math.abs(10));
//        System.out.println(Math.random());
//        System.out.println(Math.random());


        //Garbage collection
//        int i=4;
//        System.gc();


        //IF-ELSE statement
        //single statement you can remove the curly brackets is it working
//        Scanner scan = new Scanner(System.in);
//        System.out.println("Enter the age");
//        int age = scan.nextInt();
//        if(age>=18)
//        {
//            System.out.println("You are eligible ");
//        }else{
//                System.out.println("You are not eligible");
//            }
//if else if statement
//        if (age <= 0) {
//            System.out.println("Invalid");
//        } else if (age >= 18)
//            System.out.println("eligible");
//        else
//            System.out.println("not eligible");
//
//

//        Scanner scan = new Scanner(System.in);
//        System.out.println("Enter the marks");
//        int marks = scan.nextInt();
//        if (marks > 70)
//            System.out.println("First class");
//        else if (marks > 50)
//            System.out.println("Second class");
//        else if (marks > 33)
//            System.out.println("Third class");
//        else
//            System.out.println("Failed");

        //Switch-case statment
        //merge the two statement in one case
        //It is working without default also
//  Scanner scan=new Scanner(System.in)  ;
//        System.out.println("Enter the number between 1-12");
//        int month=scan.nextInt();
//        switch (month)
//        {
//            case 1, 13:
//                System.out.println("January");
//                break;
//            case 2:
//                System.out.println("February");
//                break;
//            case 3:
//                System.out.println("March");
//                break;
//            case 4:
//                System.out.println("April");
//                break;
//            case 5:
//                System.out.println("May");
//                break;
//            case 6:
//                System.out.println("June");
//                break;
//            case 7:
//                System.out.println("July");
//                break;
//            case 8:
//                System.out.println("August");
//                break;
//            case 9:
//                System.out.println("September");
//                break;
//            case 10:
//                System.out.println("October");
//                break;
//            case 11:
//                System.out.println("November");
//                break;
//            case 12:
//                System.out.println("December");
//                break;
//            default:
//                System.out.println("Invalid Number");
//        }

//Arrays
//        int number []={20,30,40,50};
//        System.out.println(number.length);
//        System.out.println(number[3]);
//        System.out.println(number[0]);
//        number[3]=80;
//        System.out.println(number[3]);

//        for (int i=0;i<number.length;i++) {
//            System.out.println(number[i]);
//        }
//String array
//        String[] family ={"Arti","sonu","mummy","papa","avva"};
//        for (int i=0;i<family.length;i++)
//        {
//            System.out.println(family[i]);
//        }
        //While loop
//        int i=1;
//        while (i<=10){
//            System.out.println(i);
//            i=i+1;}

        //optimal code
//         while(i<11)
//             System.out.println(i++);

//Infinite loop
//           while(i<11)
//               System.out.print(i);

//do-while loop
//int i=1;
//do{
//    System.out.println(i++);
//}while (i<11);
//infinite loop
//        do{
//            System.out.print(i);
//        }while(true);
//in the do while loop atleast one time executed if they false but in while loop its give error this is difference
//do{
//    System.out.println(i);
//}while (false);
//
//for loop
//        for(int i=1;i<11;i++){
//            System.out.println(i);
//        }
        //infinite-loop
// for(;;)    {
//     System.out.println(1);
// }
        //for each loop(used to traverse the array)
//        int runs[]={10,20,30,40,50};
//        // syntax-for(type value:wat you want to print)
//        for (int value:runs)
//            System.out.println(value);

//string for each loop
//        String[] family={"arti","reddy"};
//        for(String value:family)
//            System.out.println(value);

//break statment
//        for(int i=0;i<5;i++){
//            for(int j=0;j<5;j++){
//                if(j>3)
//                 break;
//                else
//                System.out.println(j);
//
//            }
//
//        }
// for(int i=0;i<5;i++)   {
//     for(int j=0;j<5;j++){
//
//             System.out.println(j);
//
//     }
//     break;
// }


//continue
//        for(int i=1;i<=5;i++){
//            if(i==4)
//                continue;
//                System.out.println(i);
//        }
//for(int i=1;i<=5;i++){
//    for(int j=1;j<=5;j++){
//            System.out.println(j);
//        }
//         if(i==3)
//             System.out.println("true");
//          continue;
//    }
//
//try and catch (when we use if there is any error it will be give but good thing is leftover part executed)
//        String Family[]={"Arti","sonu"};
//        try {
//            System.out.println(Family[5]);
//        }
//        catch (Exception e)
//        {
//            System.out.println(e);
//        }
//        System.out.println("program is executed ");

//Calculator
//        Scanner scan=new Scanner(System.in);
//        System.out.println("Enter first no:");
//        float name=scan.nextFloat();
//        System.out.println(name);
//        System.out.println("Enter Second no:");
//        float name1=scan.nextFloat();
//        System.out.println(name1);
//        System.out.println("Entered numbers are " + name + " and " + name1);
//        String msg="Enter 1 for Addition, 2 for Subtraction, 3 for Multiplication 4 for Division:";
//        System.out.println(msg);
//        int value=scan.nextInt();
//
//        switch (value)
//        {
//            case 1:
//                System.out.println("The result after Addition of entered number is:");
//                System.out.println(name+name1);
//                break;
//            case 2:
//                System.out.println("The result after Subtraction of entered number is:");
//                System.out.println(name-name1);
//                break;
//            case 3:
//                System.out.println("The result after Multiplication of entered number is:");
//                System.out.println(name*name1);
//                break;
//            case 4:
//                System.out.println("The result after Division of entered number is:");
//                System.out.println(name/name1);
//                break;
//            default:
//                System.out.println("Invalid Number");
//
//        }
//

//Inet Address class(to fetch the both ip addres numerical and domain name)
//        import java.net.InetAddress;
//        public class Main{
//            public static void main(String[]args){
//
//        try {
//            InetAddress ip=InetAddress.getByName("www.knowledgegate.in");
//            System.out.println(ip.getHostName());//host name
//            System.out.println(ip.getHostAddress());//numerical address
//        }
//        catch (Exception e){
//            System.out.println(e);
//        }

//Movie Theatre problem
//public class Main {
//    public static void main(String[] args) {
//        Scanner scan=new Scanner(System.in);
//        System.out.println("Enter Number Of Pizzas:");
//        int pizza= scan.nextInt();
//        System.out.println(pizza);
//        System.out.println("Enter the number of puffs:");
//        int puff=scan.nextInt();
//        System.out.println(puff);
//        System.out.println("Enter number of colddrinks:");
//        int coldrinks=scan.nextInt();
//        System.out.println(coldrinks);
//
//        System.out.println("Bill Details");
//       int total= pizza*100+puff*20+coldrinks*10;
//        System.out.println("No of Pizzas : " + pizza*100);
//        System.out.println("No of Puffs: " + puff*20);
//        System.out.println("No of coldrinks: " + coldrinks*10);
//        System.out.println("Total price: " + total);
//        System.out.println("ENJOY THE SHOW!!!");


        // FizzBuzz

//        int limit = 15;
//
//        for (int i = 1; i <= limit; i++) {
//            if (i % 3 == 0 && i % 5 == 0) {
//                System.out.println("FizzBuzz");
//            } else if (i % 3 == 0) {
//                System.out.println("Fizz");
//            } else if (i % 5 == 0) {
//                System.out.println("Buzz");
//            } else {
//                System.out.println(i);
//            }
//
//        }
//
//    }
//
//
 //}