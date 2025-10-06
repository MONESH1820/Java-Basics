class Ternary{
    public static void main(String[]args){

        // odd  or Even Number 

        int num=10;
        String result=(num%2==0)?"Even Number":"Odd Number";
        System.out.println(result);

        // Largest of 3 Numbers 

        int a=30;
        int b=20;
        int c=10;
        int largest = (a>=b && a>=c)?a:(b>=a && b>=c)?b:c;
        System.out.println(largest);

        // Student Grade 

        int marks=85;
        String Grade=(marks>=90)?"A":(marks>=80)?"B":(marks>=70)?"C":(marks>=60)?"D":"F";
        System.out.println("Student Got =>"+ Grade +"Grade");
        
    }
}