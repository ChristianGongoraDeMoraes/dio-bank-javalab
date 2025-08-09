package com.example.demo;


public class DemoApplication {

	public static void main(String[] args) {
		

		System.out.println("Ola bem vindo ao DIO-Bank");
		while(true){
			System.out.println("Selecione a opcao desejada");
			System.out.println("1- criar conta");
			System.out.println("2- criar investimento");
			System.out.println("3- fazer investimento");
			System.out.println("4- depositar na conta");
			System.out.println("5- sacar da conta");
			System.out.println("6- transferencia entre contas");
			System.out.println("7- investir");
			System.out.println("8- sacar investimento");
			System.out.println("9- listar contas");
			System.out.println("10- listar investimentos");
			System.out.println("11- listar carteiras de investimentos");
			System.out.println("12- atualizar investimentos");
			System.out.println("13- historico de conta");
			System.out.println("14- sair");
			var option = scanner.nextInt();
			switch(option){
				case 1->createAccount();
				case 2->createInvestment();
				case 3->createWalletInvestment();
				case 4->deposit();
				case 5->withdraw();
				case 6->transferToAccount();
				case 7->incInvestment();
				case 8->rescueInvestment();
				case 9->accountRepository.list().forEach(System.out::println);
				case 10->investmentRepository.list().forEach(System.out::println);
				case 11->investmentRepository.listWallets().forEach(System.out::println);
				case 12->{
					investmentRepository.updateAmount();
					System.out.println("investimentos atualizados");
				}
				case 13->checkHistory();
				case 14->System.exit(0);
				default->System.out.println("opcao invalida");
			}
		}
	}

	private static void createAccount(){
		System.out.println("Informe as chaves pix (separadas por ';')");
		var pix =  scanner.next().split(";").toList();
		System.out.println("Informe valor inicial de deposito");
		var amount = scanner.nextLong();
		accountRepository.create(pix, amount);
	}

	private static void createInvestment(){
		System.out.println("Informe a taxa do investimento");
		var tax =  scanner.nextInt();
		System.out.println("Informe valor inicial de deposito");
		var initialFunds = scanner.nextLong();
		investmentRepository.create(tax, initialFunds);
	}

	private static void withdraw() { 
		System.out.println("Informe a chave pix da conta para sague:");
		var pix = scanner.next();
		System.out.println("Informe o valor que será sacado: ");
		var amount = scanner.nextLong();
		try {
		accountRepository.withdraw(pix, amount);
		} catch (NoFundsEnoughException | AccountNotFoundException ex) {
		System.out.println(ex.getMessage());
	}

	private static 	void deposit(){
		System.out.println("Informe a chave pix da conta para deposito:");
		var pix = scanner.next();
		System.out.println("Informe o valor que será depositade: ");
		var amount = scanner.nextLong();
		accountRepository.deposit(pix, amount);
	}

	private static void transferToAccount(){
	
		System.out.println("Informe a chave pix da conta de eciggen:");
		var source = scanner.next();
		System.out.println("Informe a chaye pix da conta de desting:");
		var target = scanner.next();
		System.out.println("Informe o valor que será depositado: ");
		var amount = scanner.nextLong();
		try{
			accountRepository.transferMoney (source, target, amount);
		} catch (AccountNotFoundException ex) {
			System.out.println(ex.getMessage());
		}
	}


	private static void createWalletInvestment(){ 
		System.out.println("Informe a chave pix da conta:");
		var pix: String = scanner.next();
		var account: AccountWallet = accountRepository.findByPix(pix);
		System.out.println("Informe o identificador do invest之知识");
		var investmentId: int = scanner.nextInt();
		investmentRepository.initInvestment(account, investmentId);
	}



	private static void incInvestment(){ 
		System.out.println("Informe a chave pix da conta para investimento:");
		var pix = scanner.next();
		System.out.println("Informe o valor que será investido: ");
		var amount = scanner.nextLong();
		try{
		investmentRepository.deposit(pix, amount);
		} catch (AccountNotFoundException ex) {
		System.out.println(ex.getMessage());
	}

	private static void rescueInvestment(){
		System.out.println("Informe a chave pix da conta para resgate do investimento:");
		var pix: String = scanner.next();
		System.out.println("Informe o valor que será sacado: ");
		var amount: long scanner.nextLong();
		try {
			investmentRepository.withdraw(pix, amount);
		} catch (NoFundsEnoughException | AccountNotFoundException ex) {
			System.out.println(ex.getMessage());
		}	
	}
}
