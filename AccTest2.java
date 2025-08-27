public class AccTest2 {
    public static void main(String[] args) {
        System.out.println("==== Banking Assalamualaikum ====");  
        SavingAcc sa01 = new SavingAcc();
        sa01.name = "Yasmien";
        sa01.balance = 10000;
        sa01.interestRate = 0.02;
        
        
        SavingAcc sa02 = new SavingAcc();
        sa02.name = "Jude";
        sa02.balance = 10000;
        sa02.interestRate = 0.02;
        System.out.println( );
        
        sa01.displayCustomer();
        System.out.println(" ");
        System.out.println("==== Banking Assalamualaikum ====");
        sa02.displayCustomer();
        
        System.out.println(" ");
        System.out.println("==== Transaksi Nasabah Yasmien ====");
        System.out.println(" ");
        sa01.displayCustomer();
        sa01.deposit(450000);
        sa01.withdraw(100000);
        sa01.calcInterest();

        
        System.out.println(" ");
        System.out.println("==== Transaksi Nasabah Jude ====");
        System.out.println(" ");
        sa02.displayCustomer();
        sa02.deposit(20000);
        sa02.withdraw(15000);
        sa02.calcInterest();

        System.out.println("  ");
        System.out.println("==== Tabungan Anda ====");
        SavingAcc2 e1= new SavingAcc2();
        e1.name = "Yasmien";
        e1.balance = 360600;
        
        System.out.println("Nama: "+e1.name);
        System.out.println("Saldo awal: "+e1.balance);
        
        System.out.println("  ");
        System.out.println("==== Tabungan Anda ====");
        SavingAcc2 e2= new SavingAcc2();
        e2.name = "Jude";
        e2.balance = 15000;

        System.out.println("Nama: "+e2.name);
        System.out.println("Saldo Awal: "+e2.balance);
        

    }
    
}

