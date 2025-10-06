class Logical{
    public static void main(String[]args){

        // Logical Operatos (&&, ||, !)

        int num1=10;
        int num2=5;

        System.out.println(num1==num2 && num1<=num2); // either both condition is true then out put is true 

        System.out.println(num1!=num2 || num2>=num1); // either one condition is true the the outout is true

        System.out.println(!(num1>=num2)); // if the condition is false the the output is true


        //  Increment and Decrement ( ++,--)

        // Increment Pre / Post (i++ , ++i)

        int a=5;
        // int check1= ++a; // pre increment first increment the value and then assign
        // System.out.println(check1);

        int check=  a++; // post increment first assign the value and then increment 
        System.out.println(check);


        //  Decrement Pre / Post (i-- , --i)

        int b=4;
        int solve1= --b;
        System.out.println(solve1);

        // int solve2=b--;
        // System.out.println(solve2);


    }
}