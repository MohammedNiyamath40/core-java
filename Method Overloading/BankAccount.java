class BankAccount{
    static void bankAccountInfo(long accountNumber){
        System.out.println(accountNumber);
    }

    static void bankAccountInfo(String holderName, char accountType){
        System.out.println(holderName);
        System.out.println(accountType);
    }

    static void bankAccountInfo(double balance, float interestRate, boolean isActive){
        System.out.println(balance);
        System.out.println(interestRate);
        System.out.println(isActive);
    }

    static void bankAccountInfo(String branchCode, short pinCode, byte chequeBooks, boolean hasNetBanking){
        System.out.println(branchCode);
        System.out.println(pinCode);
        System.out.println(chequeBooks);
        System.out.println(hasNetBanking);
    }

    static void bankAccountInfo(int customerId, String bankName, double minBalance, char currencySymbol, boolean isKycDone){
        System.out.println(customerId);
        System.out.println(bankName);
        System.out.println(minBalance);
        System.out.println(currencySymbol);
        System.out.println(isKycDone);
    }
}

