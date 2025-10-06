class Assignment{
    public static void main(String[]args){

        // Assignment Operators (+=,-=,*=,/=,%=)

        int M=12; 
        int H=4;

        M+=H; // 12+=4=16 -> M value 16

        H+=M; // 4 +=16=20 -> H value 20

        System.out.println(M);
        System.out.println(H);

        // Sub -=

        int num1=20;
        int num2=5;

        num1-=num2;
        num2-=num1;

        System.out.println(num1);
        System.out.println(num2);

        // multiply *=

        int val1=10;
        int val2=4;

        val1*=val2;
        val2*=val1;

        System.out.println(val1);
        System.out.println(val2);


        // Divide /=

        int divide1=50;
        int divide2=5;

        divide1/=divide2;
        divide2/=divide1;

        System.out.println(divide1);
        System.out.println(divide2);

        
    }
}