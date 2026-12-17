package week4;
class TEA{
    String BranchName;
    int PriceCup;
    int CupSold;

    public TEA(String branchName, int priceCup, int cupSold) {
        BranchName = branchName;
        PriceCup = priceCup;
        CupSold = cupSold;
    }
}
public class TeaEx {
    public static void main(String[] args) {
        String BranchName="secundrabad";
        int PriceCup=20;
        int CupSold=100;
        System.out.println("BranchName:"+BranchName);
        System.out.println("PriceCup:"+PriceCup);
        System.out.println("CupSold:"+CupSold);

    }
}









