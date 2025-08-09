package com.example.demo.repository;

import java.time.OffsetDateTime;
import java.util.stream.Stream;

import com.example.demo.model.AccountWallet;
import com.example.demo.model.BankService;

@NoArgsConstructor(access = PRIVATE)
public final class CommonsRepository {
    
    public static void checkFoundsForTransaction(final Wallet source, final long amount){
        if(source.getFounds() < amount){
            throw new NoFoundsEnoughException("Sua conta nao tem dinheiro o sulficiente para realizar esta transacao");
        }
    }

    public static List<Money> generatedMoney(final UUID transactionId, final long funds, final String description){
        var history = new MoneyAudit(transactionId, BankService.ACCOUNT, description, OffsetDateTime.now());
        return Stream.generate(() -> new Money(history)).limit(funds).toList();
    }
}
