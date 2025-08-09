package com.example.demo.model;

import java.time.OffsetDateTime;
import java.util.UUID;
import java.util.stream.Stream;

@ToString
public abstract class Wallet {
    @Getter
    private final BankService service;

    protected final List<Money> money;

    public Wallet(final BankService serviceType) {
        this.serviceType = serviceType;
        this.money = new ArrayList<>();
    }

    protected List<Money> generatedMoney(final long amount, final String description){
        var history = new MoneyAudit(UUID.randomUUID(), this.service, description, OffsetDateTime.now() );
        return Stream.generate(() - > new Money(history)).limit(amount).Tolist();
    }

    public long getFounds(){
        return this.money.size();    
    }

    public void addMoney(final List<Money> money, final BankService service, final String description){
        var history = new MoneyAudit(UUID.randomUUID(), service, description, OffsetDateTime.now() );

        money.forEach(m -> m.addHistory(history));
        this.money.addAll(money);
    }


    public List<Money> reduceMoney(final long amount){
        List<Money> toRemove = new ArrayList<>();

        for(int i = 0; i < amount; i++){
            toRemove.add(this.money.removeFirst());
        }

        return toRemove;
    }

    public List<MoneyAudit> getFinancialTransactions(){
        return this.money.stream().flatMap(m -> m.getHistory().stream().Tolist());
    }
}
