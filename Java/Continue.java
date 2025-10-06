class Continue{
    public static void main(String args[]){

        // for(int i=1;i<=10;i++){
           
        //     if(i==8){
        //         continue;
        //     }
        //      System.out.println(i);
        // }

        // for(int a=1;a<=3;a++){
        //     for(int b=1;b<=3;b++){
        //         System.out.print("*");
        //     }
        //     System.out.println("");
        // }

        // for(int h=50;h>=1;h--){
        //     for(int k=1;k<=50;k++){
        //         System.out.print("");
        //         k++;
            

        //     }
        //     System.out.println("");
        // }

        // for (int m=5;m>=1;m--){
        //     for(int n=1;n<=5;n++){
        //         System.out.print(m);
            
        //     }
        //     System.out.println("");
        // }


        // for(int i=5;i>=1;i--){
        //     for(int j=5;j>=1;j--){
        //         System.out.print(j);
        //     }
        //     System.out.println("");
        // }

        // int k=1;

        // for(int i=1;i<=5;i++){
        //     for(int j=1;j<=5;j++){
        //         System.out.print(k +" ");
        //         k++;
        //     }
        //     System.out.println("");
        // }

        // Task 1

    //    for (int i = 1; i <= 49; i += 2) {
    //         System.out.print(i + " ");
    //     }
    //     System.out.println("");
        
        int count=0;
     
        for (int i = 2; i <= 50; i +=2) {
            System.out.print(" "+ i); // Print number with spacing
            count++;

            if (count % 5 == 0) { // New line after every 5 numbers
                System.out.println();
            }
        }
        


        

        
    }
}