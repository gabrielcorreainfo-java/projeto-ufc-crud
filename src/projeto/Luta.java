package projeto;

import java.util.Random;

public class Luta {
// Atributos 
	private Lutador desafiado;
	private Lutador desafiante;
	private int rounds;
	private boolean aprovada;

	// Metodos Especiais

	public Lutador getDesafiado() {
		return desafiado;
	}

	public void setDesafiado(Lutador desafiado) {
		this.desafiado = desafiado;
	}

	public Lutador getDesafiante() {
		return desafiante;
	}

	// parametros do tipo Lutador
	public void setDesafiante(Lutador desafiante) {
		this.desafiante = desafiante;
	}

	public int getRounds() {
		return rounds;
	}

	public void setRounds(int rounds) {
		this.rounds = rounds;
	}

	public boolean getAprovada() {
		return aprovada;
	}

	public void setAprovada(boolean aprovada) {
		this.aprovada = aprovada;
	}

	// Metodos

	public void marcarLuta(Lutador l1, Lutador l2) {
		// equals sera usado inves do == porque, por categoria ser String e por ser uma
		// classe
		if (l1.getCategoria().equalsIgnoreCase(l2.getCategoria()) && l1 != l2) {
			this.aprovada = true;
			this.desafiado = l1;
			this.desafiante = l2;
			System.out.println("Luta marcada com sucesso! ");
		} else {
			this.aprovada = false;
			this.desafiado = null;
			this.desafiante = null;
			System.out.println("A luta não será marcada ");
		}

	}

	public void lutar()  throws InterruptedException {
		if (this.aprovada) {
			System.out.println("-----------------------------------------");
			System.out.println("### DESAFIADO ###");
			desafiado.apresentarLento();
			Thread.sleep(1500);
			System.out.println("-----------------------------------------");
			System.out.println("### DESAFIANTE ###");
			desafiante.apresentarLento();
			Thread.sleep(1500);
			
			  System.out.println("\n===== INICIANDO LUTA =====");
			    Thread.sleep(1500);
			
			int pontoDesafiado = 0;
			int pontoDesafiante = 0;
			
			// Classe usada para gerar números aleatórios
			Random r= new Random();
	
			
			for(int rounds = 1; rounds <= 4; rounds++) {
				
				System.out.println("\n------------------------------");
		        System.out.println("🥊 ROUND " + rounds);
		        System.out.println("------------------------------");

		        Thread.sleep(1000);

		        System.out.println("3...");
		        Thread.sleep(700);
		        System.out.println("2...");
		        Thread.sleep(700);
		        System.out.println("1...");
		        Thread.sleep(700);
		        System.out.println("💥 LUTEM!");
		        Thread.sleep(1000);

				
				// ele vai gerar 2 resultados - 0,1
				int resultado = r.nextInt(2);
				if(resultado == 0 ) {
					pontoDesafiado++;
					System.out.println("Round " + rounds + " : " + " o vencedor foi " + this.desafiado.getNome());
					Thread.sleep(1000);
					}else {
						pontoDesafiante++;
						System.out.println("Round " + rounds + " : " + " o vencedor foi " + this.desafiante.getNome());	
						Thread.sleep(1000);
					}			
				 Thread.sleep(1000);
			}
			Thread.sleep(1000);
			System.out.println("======= RESULTADO =======");
			
			if(pontoDesafiado > pontoDesafiante) {
				System.out.println("O vencedor do luta foi " + this.desafiado.getNome());
				this.desafiado.ganharLuta();
				this.desafiante.perderLuta();
				
			}else if(pontoDesafiante > pontoDesafiado) {
				System.out.println("O vencedor do luta foi " + this.desafiante.getNome());
				this.desafiante.ganharLuta();
				this.desafiado.perderLuta();
			}else {
				System.out.println("A luta terminou empatada!");
				this.desafiado.empatarLuta();
				this.desafiante.empatarLuta();
				
			}

		} else {
			System.out.println("A luta não pode acontecer");
		}
	}
}
