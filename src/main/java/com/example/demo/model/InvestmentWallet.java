package com.example.demo.model;

import java.time.OffsetDateTime;
import java.util.UUID;
import java.util.stream.Stream;

@ToString
@Getter
public class InvestmentWallet extends Wallet{

    private final Investment investment;
    private final AccountWallet account;

    public InvestmentWallet(final BankService serviceType, final Investment investment, final AccountWallet account, final long amount){
        super(BankService.INVESTMENT);
        this.investment = investment;
        this.account = account;
        addMoney(account.reduceMoney(amount), this.getService(), "investimento");
    }

    public void updateAmount(final long porcent){
        var amount = getFounds() * porcent / 100;
        var history = new MoneyAudit(UUID.randomUUID(), this.getService(), "rendimentos", OffsetDateTime.now());
        var money = Stream.generate(() -> new Money(history)).limit(amount).toList();

        this.money.addAll(money);
    } 
}
