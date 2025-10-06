class Swap{
    public static void main(String[]args){

        int a=20;
        int b=10;

        // before Swap

        System.out.println("a =>" +  a);
        System.out.println("b =>" + b);

        int after = a-b;
        System.out.println("after a =>"+after);

        int after1 = after + b;
        System.out.println("after b =>"+after1);
    }
}