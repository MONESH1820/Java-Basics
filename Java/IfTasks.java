class IfTasks{
    public static void main(String args[]){

        // odd Number or even number 

        // int num=5;{
        //     if(num%2==0){
        //         System.out.println("Even Number");
        //     }else{
        //         System.out.println("Odd Number");
        //     }
        // }


        // Largest Two Numbers 

        // int a=40;
        // int b=40;
        // if(a>b){
        //     System.out.println(a +" A is the Largest NUmber");   
        // } 
        // else if(b>a){
        //     System.out.println(b + " B is the Larges Value");
        // }
        // else{
        //     System.out.println("Both are Equal");
        // }

        // Positive or Negative 

        // int m=0;
        // if(m>0){
        //     System.out.println("Positive no");
        // }
        // else if(m<0){
        //     System.out.println("Negative no");
        // }
        // else{
        //     System.out.println("Zero");
        // }

        // Leap Year 

        // int Year=2022;

        // if(Year%4==0){
        //     System.out.println("Leap Year");
        // }else{
        //     System.out.println("Not a Leap Year");
        // }

        // Seasons of 12 Months

        int Months = 5;
        if(Months==1 || Months==2 || Months==12){
            System.out.println("Winter Season  DEC , JAN , FEB");
        }
        else if(Months==3 || Months==4 || Months==5){
            System.out.println("Spring Season MAR, APR, MAY");
        }
        else if(Months==6 || Months==7 || Months==8){
            System.out.println("Summer Sason JUN, JUL, AUG");
        }
        else if(Months==9 || Months==10 || Months==11){
            System.out.println("Autumn Season SEP, OCT, NOV");
        }
        else{
            System.out.println("Please Enter the Valid Month number 1 to 12");
        }

    }
}