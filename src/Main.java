import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input=new Scanner(System.in);
        //Q1
        System.out.println("------------------------------------------------------------");
        try {
            //input
            System.out.print("Please enter first number: ");
            int number1 = input.nextInt();

            System.out.print("Please enter seconed number: ");
            int number2 = input.nextInt();

            //print
            System.out.println(number1 + "+" + number2 + "=" + (number1 + number2));

            System.out.println(number1 + "-" + number2 + "=" + (number1 - number2));

            System.out.println(number1 + "x" + number2 + "=" + (number1 * number2));

            System.out.println(number1 + "/" + number2 + "=" + (number1 / number2));

            System.out.println(number1 + " mod " + number2 + "=" + (number1 % number2));

        }catch (InputMismatchException e){
            System.out.println("Please Enter a Number!!! not string");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        //Q2
        System.out.println("------------------------------------------------------------");
        try {

            //input
            System.out.print("Please enter number: ");
            int number = input.nextInt();

            //loop to print all result
            for (int i = 1; i <= 10; i++) {
                System.out.println(number + "x" + i + "=" + (number * i));
            }

        }catch (InputMismatchException e){
            System.out.println("Please Enter a Number!!! not string");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        //q3
        System.out.println("------------------------------------------------------------");
        try {
            //input
            System.out.print("Please enter Radius: ");
            double radius = input.nextDouble();

            //  operation to calculate the area and perimeter
            double area = (radius * radius) * 3.14;
            double perimeter = (radius * 2) * 3.14;

            //print the result
            System.out.println("Perimeter is =" + perimeter);
            System.out.println("Area is= " + area);

        }catch (InputMismatchException e){
            System.out.println("Please Enter a Number!!! not string");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        //q4
        System.out.println("------------------------------------------------------------");
        try {

            //input
            System.out.print("Enter the count of number: ");
            int count = input.nextInt();

            //loop to sum all number
            int sum = 0;
            for (int i = 1; i <= count; i++) {
                System.out.print("enter an integer: ");
                int num = input.nextInt();

                sum += num;
            }

            //calcluate the average
            double result = sum / count;

            System.out.println("the avarege is: " + result);

        } catch (ArithmeticException e) {
            System.out.println("Enter a Number not zero!!");
        }catch (InputMismatchException e){
            System.out.println("Please Enter a Number!!! not string");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        //q5
        System.out.println("------------------------------------------------------------");
        try {

            //input
        System.out.print("input the first number: ");
        int numbeer1=input.nextInt();

        System.out.print("enter rhe seconed number: ");
        int numbeer2=input.nextInt();

        System.out.print("enter the third number: ");
        int numbeer3=input.nextInt();

        //sum two first number
        int sum1=numbeer1+numbeer2;

        //call method
        checkSumAndThirdNumber(numbeer3,sum1);

        }catch (InputMismatchException e){
            System.out.println("Please Enter a Number!!! not string");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        //6
        System.out.println("------------------------------------------------------------");

        //no need for expedition because input from user is string and string anything the user write it will see it as string

        //input
        System.out.print("please enter word: ");
        input.nextLine();
        String wordd=input.nextLine();

        //loop to print reverse
        for(int i=wordd.length()-1;i>=0;i--){
            System.out.print(wordd.charAt(i));
        }

        System.out.println("");
        //7
        System.out.println("------------------------------------------------------------");
        try {

            //input
            System.out.print("Please enter a number: ");
            int numbber = input.nextInt();

            //call method
            checkEvenNumber(numbber);

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


        //8
        System.out.println("------------------------------------------------------------");
        try {

            //input
            System.out.print("enter temperature in centigrade: ");
            double centigrade = input.nextDouble();

            //calculate from centigrade to fahrenit
            double fahrenit = (centigrade * 1.8) + 32;

            System.out.println("temperature in Fahrenheit is: " + fahrenit);

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        //9
        System.out.println("------------------------------------------------------------");
        try {

            //input
            System.out.print("input a string: ");
            input.nextLine();
            String str = input.nextLine();

            System.out.print("enter index: ");
            int numerrr = input.nextInt();

            //print
            System.out.println("the char is: " + str.charAt(numerrr));

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        }catch (StringIndexOutOfBoundsException e){
            System.out.println("Please enter index the less than the length of the word");
        }catch (Exception e) {
            System.out.println(e.getMessage());
        }

        //10
        System.out.println("------------------------------------------------------------");
        try {

            //input
            System.out.print("enter width: ");
            double width = input.nextDouble();

            System.out.print("enter height: ");
            double height = input.nextDouble();

            //print the result with calculation
            System.out.println(width + "*" + height + "=" + (width * height));
            System.out.println("2*(" + width + "+" + height + ")=" + (2 * (height + width)));

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        //q11
        System.out.println("------------------------------------------------------------");
        try {

            //input
            System.out.print("please first number: ");
            int num1 = input.nextInt();
            System.out.print("please seconed number: ");
            int num2 = input.nextInt();

            //call method
            compareTwoNumber(num1,num2);

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


        //12
        System.out.println("------------------------------------------------------------");
        try {
            //input
            System.out.print("enter seconed:");
            int secnds = input.nextInt();

            //calculate the H:M:S
            int hours = secnds / 3600;
            int minet = (secnds % 3600) / 60;
            int senced = secnds / 60;

            //print result
            System.out.println(hours + ":" + minet + ":" + senced);

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        //13
        System.out.println("------------------------------------------------------------");
        try {

            //input
            System.out.print("enter first number: ");
            int numm1 = input.nextInt();

            System.out.print("enter seconed number: ");
            int numm2 = input.nextInt();

            System.out.print("enter third number: ");
            int numm3 = input.nextInt();

            System.out.print("enter forth number: ");
            int numm4 = input.nextInt();

            //call method
            checkNumberEquality(numm1,numm2,numm3,numm4);

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        //q14
        System.out.println("------------------------------------------------------------");
        try {

            //input
            System.out.print("Enter a number: ");
            int numbertest = input.nextInt();

            //call method
            checkNumberPositive(numbertest);

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }


        //q15
        System.out.println("------------------------------------------------------------");
        int numb9;
        int zero=0;
        int positve=0;
        int negative=0;

        try {

            do {
                //input
                System.out.print("Please enter number or enter -1 to end : ");
                numb9 = input.nextInt();

                //not good to put this if-statement in one method because it can't calclate the sum of each one need the loop
                if (numb9 == 0) {
                    zero += 1;
                } else if (numb9 > 0) {
                    positve += 1;
                } else if (numb9 != -1) {
                    negative += 1;
                }

            } while (numb9 != -1);

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        //print the result after loop end
        System.out.println("the count of positive number "+positve);
        System.out.println("the count of zero  "+zero);
        System.out.println("the count of negative number "+negative);

        //16
        System.out.println("------------------------------------------------------------");
        try {

            //input
            System.out.print("plese enter a number: ");
            int numv = input.nextInt();

            //convert the number to string
            String strNumber = Integer.toString(numv);

            //loop to print reverse number
            for (int i = strNumber.length() - 1; i >= 0; i--) {
                System.out.print(strNumber.charAt(i));
            }

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        //17
        System.out.println("");
        System.out.println("------------------------------------------------------------");
        try {

            //input
            System.out.print("Enter the number: ");
            int compnumber = input.nextInt();

            //temp value
            int smalnumber = compnumber;
            int largnumber = compnumber;

            do {
                //input
                System.out.print("Enter the number or 0 to end: ");
                compnumber = input.nextInt();

                //compare operation to find the smallest and largest number
                if (compnumber > largnumber) {
                    largnumber = compnumber;
                }
                if (smalnumber == 0 || compnumber < smalnumber) {
                    smalnumber = compnumber;
                }

            } while (compnumber != 0);

            //print the result
            System.out.println("The large number is: " + largnumber);
            System.out.println("The small number is: " + smalnumber);

        }catch (InputMismatchException e){
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        //18
        System.out.println("------------------------------------------------------------");
        //there's no expetion
        //input
        System.out.print("please enter any word or sentence: ");
        input.nextLine();
        String wordsentence=input.nextLine();

        int countword=0;

        //to find in any word how many a is in word
        for(int i=wordsentence.length()-1;i>=0;i--){
            char charette1=wordsentence.charAt(i);
            if(charette1=='a'||charette1=='A'){
                countword++;
            }
        }
        //print
        System.out.println("Number of a's: "+countword);





    }

    //Method check sum of number and compare with number if it's equal
    public static void checkSumAndThirdNumber(int sum,int num3){
        try {
        if(num3==sum){
            System.out.println("The result is true");
        }else {
            throw new Exception("the result is: false!!");
        }} catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    //method check even or odd
    public static void checkEvenNumber(int number) throws Exception{

        if(number%2==0){
            System.out.println("The number is even");
        }else {
            throw new Exception("The number is odd!!");
        }
    }

    //Method to give the result of comparing two number
    public static void compareTwoNumber(int number1,int number2){

        try {
        if(number1==number2){
            throw new Exception("Please don't enter equal number");
        }} catch (Exception e) {
            System.out.println(e.getMessage());
        }

        if(number1!=number2){
            System.out.println(number1+"!="+number2);
        }
        if(number1<number2){
            System.out.println(number1+"<"+number2);
        }

        if(number1>number2){
            System.out.println(number1+">"+number2);
        }
    }

    //check if all 4 number is equal or not
    public static void checkNumberEquality(int num1,int num2,int num3,int num4)throws Exception{

        if(num1==num2){
            if (num2==num3){
                if(num3==num4){
                    System.out.println("Numbers are equal");
                }else {
                    throw new Exception("Numbers are not equal!");
                }
            }else {
                throw new Exception("Numbers are not equal!");
            }
        }else {
            throw new Exception("Numbers are not equal!");
        }
    }


    //check number + or -
    public static void checkNumberPositive(int number){
        try {

        if(number==0){
            throw new Exception("Number is zero!!");
        } else if (number>0) {
            System.out.println("Number is positive");
        }else {
            System.out.println("Number is negative");
        }} catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }








}
