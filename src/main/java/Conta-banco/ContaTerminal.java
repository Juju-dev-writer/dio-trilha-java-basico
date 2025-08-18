Scanner scanner = new 
Scanner(System.in);
  //Solicitação dos dados ao usuário
  System.out.println("Por favor, digite o número da conta: ");
  int numero = scanner.nextInt();
  //Consumindo a quebra de linha pendente do nextInt()
  scanner.nextLine();

  System.out.println("Por favor, digite o número da Agência: ");
  String agencia = scanner.nextLine();
  
  System.out.println("Por favor, digite o nome do cliente: ");
  String nomeCliente = scanner.nextLine();

  System.out.println("Por favor, digite o saldo: ");
  double saldo = scanner.nextDouble();
  
  //Mensagem final com concatenação
  String mensagem = "Olá" + nomeCliente + ", obrigado por criar uma conta em nosso banco, sua agência é" + agencia + ", conta" + numero + " e seu saldo" + saldo + " já está disponível para saque.";

  //Exibindo mensagem ao usuário
  System.out.println(mensagem);

  //Fechando o scanner
  scanner.close();
    }

}
