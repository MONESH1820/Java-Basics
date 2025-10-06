class SimpleInterest{
    public static void main(String[]args){
        // Simple Interest Calculator

        int P = 300000;  // Principal Amount
        int R = 2;  // Rate of Interest 
        int T = 3; // Time in Years 

        int SI = (P * R * T )/100;

        System.out.println("Simple Interest :" + SI);
    }
}