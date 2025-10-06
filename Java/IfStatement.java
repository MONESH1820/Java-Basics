class IfStatement{
    public static void main(String args[]){

        // If  else Stm 

        int age=18;
        if (age>=18){
            System.out.println("Eligible for vote");
        }
        else {

            System.out.println("Not Eligible for Vote");

        }

        // ladder if else 

        int marks=30;
        if (marks>=90){
            System.out.println("A+ Grade");
        }
        else if (marks>=80){
            System.out.println("A Grade");
        }
        else if (marks>=70){
            System.out.println("B Grade");
        }
        else if (marks>=60){
            System.out.println("C Grade");
        }
        else if(marks>=50){
            System.out.println("D Grade");
        }
        else {
            System.out.println("Fail");
        }


        //  Nested if else 

        int Mark=85;

        if (Mark>=50){
            if(Mark>=75){
                System.out.println("Grade a");

            }else{
                System.out.println("Grade b");
            }
        }
        else{
            System.out.println("Fail");
        }
        
        

    }
}