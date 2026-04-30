package projeto;

import java.util.*;

public class Combate {
	public static void main(String[] args) throws InterruptedException {
		Scanner sc = new Scanner(System.in);
		ArrayList<Lutador> lista = new ArrayList<>();
		int opcao = -1;
		while (opcao != 6) {
			System.out.println("\n=== UFC CRUD ===");
			System.out.println("1 - Cadastrar Lutador");
			System.out.println("2 - Listar Lutadores");
			System.out.println("3 - Editar Lutador");
			System.out.println("4 - Excluir Lutador");
			System.out.println("5 - Marcar e Iniciar Combate");
			System.out.println("6 - Sair");
			System.out.print("Opção: ");
			opcao = sc.nextInt();
			sc.nextLine();
			Thread.sleep(800);

			switch (opcao) {
			case 1:
				System.out.println("----- Cadastre seu Lutador -------");

				System.out.println("Nome:");
				String nome = sc.nextLine();

				System.out.print("Nacionalidade: ");
				String nac = sc.nextLine();

				System.out.print("Idade: ");
				int idade = sc.nextInt();
				sc.nextLine();

				double altura = 0;// Variável Construtora
				boolean alturaValido = false;

				while (!alturaValido) {
					try {
						System.out.print("Altura: ");
						String p = sc.nextLine().replace(",", ".");
						altura = Double.parseDouble(p); // Converte texto para decimal
						alturaValido = true;

					} catch (NumberFormatException e2) {
						System.out.println("Digite uma altura válida! Ex: 1,75 ou 1.75");
					}
				}

				boolean pesoValido = false; // Variável Construtora
				double peso = 0;

				while (!pesoValido) {
					try {
						System.out.print("Peso: ");
						String entrada = sc.nextLine().replace(",", ".");
						peso = Double.parseDouble(entrada); // Converte texto para decimal
						pesoValido = true;
					} catch (NumberFormatException e) {
						System.out.println("Digite um peso válido! Ex: 80,5 ou 80.5");
					}
				}

				Lutador l = new Lutador(nome, nac, idade, altura, peso, 0, 0, 0);
				lista.add(l);
				
				Thread.sleep(1000);
				System.out.println("Lutador Cadastrado no UFC");
				System.out.println("-----------------------------------------");
				Thread.sleep(1500);
				l.apresentar();

				break;

			case 2:

				for (int i = 0; i < lista.size(); i++) {
					
					System.out.println("ID Lutador: " + (i + 1) + " " + lista.get(i).getNome());
					lista.get(i).status();
					
					Thread.sleep(1000);

				}

				break;

			case 3:

				for (int i = 0; i < lista.size(); i++) {
					System.out.println("ID: " + (i + 1) + " - " + lista.get(i).getNome());
				}
				System.out.print("Digite ID para editar: ");
				int idEdit = sc.nextInt() - 1;
				sc.nextLine();

				if (idEdit >= 0 && idEdit < lista.size()) {
					System.out.println("Digite oque gostaria de alterar no lutador:");
					System.out.println("1 - Nome");
					System.out.println("2 - Nacionalidade");
					System.out.println("3 - Idade");
					System.out.println("4 - Altura");
					System.out.println("5 - Peso");
					int mudanca = sc.nextInt();
					sc.nextLine();
					
					if(mudanca == 1 ) {
						System.out.println("Digite o novo nome do lutador");
						String novanome = sc.nextLine();
						lista.get(idEdit).setNome(novanome);
						
					}else if (mudanca == 2) {
						System.out.println("Digite a nova nacionalidade do lutador");
						String novanac = sc.nextLine();
						lista.get(idEdit).setNacionalidade(novanac);
						
					} else if (mudanca == 3) {
						System.out.print("Digite a nova idade: ");
						int novaIdade = sc.nextInt();
						lista.get(idEdit).setIdade(novaIdade);

					} else if (mudanca == 4) {

						double mudancaAltura = 0;
						boolean alturaValido1 = false;

						while (!alturaValido1) {
							try {
								System.out.print("Digite a nova altura: ");
								String mudandoAltura = sc.nextLine().replace(",", ".");
								mudancaAltura = Double.parseDouble(mudandoAltura);
								lista.get(idEdit).setAltura(mudancaAltura);
								alturaValido1 = true;

							} catch (NumberFormatException e1) {
								System.out.println("Digite uma altura válida! Ex: 1,75 ou 1.75");
							}
						}

					} else if (mudanca == 5) {
						double mudancaPeso = 0;
						boolean pesoValido1 = false;

						while (!pesoValido1) {
							try {
								System.out.print("Digite o novo peso: ");
								String mudandoPeso = sc.nextLine().replace(",", ".");
								mudancaPeso = Double.parseDouble(mudandoPeso);
								lista.get(idEdit).setPeso(mudancaPeso);
								pesoValido1 = true;

							} catch (NumberFormatException e1) {
								System.out.println("Digite um peso válido! Ex: 80,5 ou 80.5");
							}
						}
					} else {
						System.out.println("Opção inválida!");
					}

					System.out.println("Dados atualizados!"); 
					Thread.sleep(1000);

				} else {
					System.out.println("ID inválido");
				}
				break;

			case 4:

				for (int i = 0; i < lista.size(); i++) {
					
					System.out.println("ID " + (i + 1) + " - " + lista.get(i).getNome());
				}

				System.out.print("Digite o ID do Lutador que deseja excluir : ");
				int idExc = sc.nextInt() - 1;
				sc.nextLine();

				if (idExc >= 0 && idExc < lista.size()) {
					lista.remove(idExc);
					System.out.println("Excluído!");
					Thread.sleep(1000);

				} else {
					System.out.println("ID inválido");
				}
				break;

			case 5:
				System.out.println("Preparando luta...");
				Thread.sleep(1500);
				
				if (lista.size() < 2) {
					System.out.println("Cadastre pelo menos 2 lutadores.");
					break;
				}
				for (int i = 0; i < lista.size(); i++) {
					System.out.println("ID " + (i + 1) + " - " + lista.get(i).getNome());
				}

				System.out.print("Escolha o ID do desafiado: ");
				int id1 = sc.nextInt() - 1;
				sc.nextLine();

				System.out.print("Escolha o ID do desafiante: ");
				int id2 = sc.nextInt() - 1;
				sc.nextLine();

				if (id1 == id2) {
					System.out.println("Um lutador não pode lutar contra ele mesmo!");

				} else if ((id1 >= 0 && id1 < lista.size() && id2 >= 0 && id2 < lista.size())) {
					Luta ufc = new Luta();

					ufc.marcarLuta(lista.get(id1), lista.get(id2));
					
					if (ufc.getAprovada()) {
					    Thread.sleep(1000);
					    ufc.lutar();
					} else {
					    System.out.println("❌ Combate cancelado!");
					    Thread.sleep(1000);
					}
				} else {
					System.out.println("ID inválido");
				}
				break;

			case 6:
				System.out.println("Saindo do programa...");
				sc.close();
				break;

			default:
				System.out.println("Opção Inválida");
			}

		}

	}
}
