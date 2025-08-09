package com.example.demo.repository;

import java.util.List;

import com.example.demo.exception.InvestmentNotFoundException;
import com.example.demo.model.AccountWallet;
import com.example.demo.model.Investment;
import com.example.demo.model.InvestmentWallet;

public class InvestmentRepository {

    private long nextId;

    private final List<Investment> investments = new ArrayList<>();
    private final List<InvestmentWallet> wallets = new ArrayList<>();
    
    public Investment create(final long tax, final long daysToRescue, final long initialFunds){
        this.nextId ++;

        var investments = new Investment(this.nextId, tax, initialFunds);
        this.investments.add(investment);
        return investment;
    }

    public InvestmentWallet iniInvestment(final AccountWallet account, final long id){
        var investment = findById(id);
        checkFoundsForTransaction(account, investment.initialFunds());
        var wallet = new InvestmentWallet(investment, account, investment.initialFunds());  
        this.wallets.add(wallet);
        return wallet;
    }

    public InvestmentWallet deposit(final String pix, final long funds){
        var wallet = findWalletByAccount(pix);
        wallet.addMoney(wallet.getAccount().reduceMoney(funds), wallet.getService(), "investimento");

        return wallet;
    }

    public InvestmentWallet withdraw(final String pix, final long funds){
        var wallet = findWalletByAccount(pix);
        checkFoundsForTransaction(wallet, funds);

        wallet.getAccount().addMoney(wallet.reduceMoney(funds), wallet.getService(), "saque de investimentos");
        if(wallet.getFounds() == 0){
            wallets.remove(wallet);
        }
        return wallet;
    }

    public void updateAmount(final long percent){
        wallets.forEach(w -> w.updateAmount(percent));
    }

    public Investment findById(final long id){
        return   investments.stream().filter(a -> a.id() == id)
            .findFirst()
            .orElseThrow(
                () -> new InvestmentNotFoundException("investimento nao encontrado, id :" + id)
            );
    }

    public InvestmentWallet findWalletByAccount(final String pix){
        return this.wallets.stream()
            .filter(w -> w.getAccount().getPix().contains(pix))
            .findFirst()
            .orElseThrow(
                () -> new WalletNotFoundException("carteira nao encontrada")
            );
    }

    public List<InvestmentWallet> listWallets(){
        return this.wallets;
    }

    public List<Investment> list(){
        return this.investments;
    }

}
