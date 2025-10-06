class SalaryCalculator{
    public static void main(String[]args){

        // Salary Calculator

        int AnnualSalary = 700000;
        int Month= AnnualSalary/12;
        int Weekly = AnnualSalary/52;
        int PerDay = AnnualSalary/365;
        int Hourly = PerDay/8;

        System.out.println("Monthly Salary :"+ Month);
        System.out.println("Weekly Salary :"+ Weekly);
        System.out.println("PerDay Salary :"+ PerDay);
        System.out.println("Hourly Salary:"+ Hourly);
    }
}