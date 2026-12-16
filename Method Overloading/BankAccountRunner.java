class BankAccountRunner{
	
    public static void main(String[] args){
        BankAccount.bankAccountInfo(987654321012L);
        BankAccount.bankAccountInfo("Rahul", 'S');
        BankAccount.bankAccountInfo(54250.75, 4.5f, true);
        BankAccount.bankAccountInfo("SBIN00012",  5714, 2, true);
        BankAccount.bankAccountInfo(10452, "SBI", 1000.00, '₹', true);
    }
}