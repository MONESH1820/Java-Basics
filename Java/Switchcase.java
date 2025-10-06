class Switchcase{
    public static void main(String[]args){

        String Opr="*";

        int num1=12;
        int num2=5;

        switch (Opr){
            case "+":{
                System.out.println(num1+num2);
                break;
                }
                case "-":{
                    System.out.println(num1-num2);
                    break;
                }
                case "*":{
                    System.out.println(num1*num2);
                    break;
                }
                case "/":{
                    System.out.println(num1/num2);
                    break;
                }
                case "%":{
                    System.out.println(num1%num2);
                    break;
                } 
                default:{
                    System.out.println("please enter the valid operator +,-,*,/,%");
                }

        }


        String Festivals="Pongal";

        switch(Festivals){
            case "Pongal":{
                System.out.println("Pongal is celebrated in January");
                break;
            }
            case "Holi":{
                System.out.println("Holi is celebrated in March");
                break;
            }
             case "Ramadan":{
                System.out.println("Ramadan is celebrated in April or May");
                break;
            }
            case "Diwali":{
                System.out.println("Diwali is celebrated in October or November");
                break;
            }
            case "Christmas":{
                System.out.println("Christmas is celebrated in December");
                break;
            }
            default:{
                System.out.println("Please enter the valid Festival Name");
                break;
            }
        }








    }

}