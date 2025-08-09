package com.example.demo.model;

@Getter
public class AccountWallet extends Wallet{

    private final List<String> pix;

    public AccountWallet(final List<String> pix) {
        super(BankService.ACCOUNT);
        this.pix = pix;
    }


    public AccountWallet(final long amount, final List<String> pix) {
        super(BankService.ACCOUNT);
        this.pix = pix;
        this.addMoney(amount,"valor de criacao da conta");
    }
    

    public void addMoney(final long amount, final String description){
        var money = generatedMoney(amount, description);
        this.money.addAll(money);
    }

}
