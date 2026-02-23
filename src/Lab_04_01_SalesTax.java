public class Lab_04_01_SalesTax    {
    public static void main(String[] args) {

        double PurchasePrice = 364;
        double SalesTax = 0;

        SalesTax = PurchasePrice * 0.05;
        System.out.println("The purchase price is " + PurchasePrice);
        System.out.println("The sales tax is $" + SalesTax);
    }
}
