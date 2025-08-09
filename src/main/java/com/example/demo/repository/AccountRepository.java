package com.example.demo.repository;

import java.util.List;

import javax.security.auth.login.AccountNotFoundException;

import com.example.demo.model.AccountWallet;

public class AccountRepository{

    private List<AccountWallet> accounts;

    public AccountWallet create(final List<String> pix, final long initialFunds){
        var newAccount = new AccountWallet(initialFunds, pix);
        accounts.add(newAccount);
        return newAccount;
    }

    public void deposit(final String pix, final Long fundsAmount){
        var target = findByPix(pix);
        target.addMoney(fundsAmount, "depósito");
    }

    public void transferMoney(final String sourcePix, final String targetPix, final long amount){
        var source = findByPix(sourcePix);
        checkFoundsForTransaction(source, amount);

        var target = findByPix(targetPix);
        
        var message = "pix enviado de " + sourcePix + " para " + targetPix;
        target.addMoney(source.reduceMoney(amount), source.getService(), message);
    }

    public long withdraw(final String pix, final Long amount){
        var source = findByPix(pix);
        checkFoundsForTransaction(source, amount);
        source.reduceMoney(amount);
        return amount;
    }

    public AccountWallet findByPix(final String pix){
        return accounts.stream()
            .filter(a -> a.getPix().contains(pix))
            .findFirst()
            .orElseThrow(() -> new AccountNotFoundException("A conta com a chave pix '" + pix +"' nao existe ou foi encerrada"));
    } 

    public List<AccountWallet> list(){
        return this.accounts;
    }
}
