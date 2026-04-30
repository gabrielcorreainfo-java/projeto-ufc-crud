package projeto;

public class Lutador {
// Atributos
	private String nome;
	private String nacionalidade;
	private int idade;
	private double altura;
	private String categoria;
	private double peso;
	private int vitorias, derrotas, empates;

	// Metodo Construtor
	public Lutador(String nome, String nacionalidade, int idade, Double altura, Double peso, int vitorias, int derrotas,
			int empates) {
		this.nome = nome;
		this.nacionalidade = nacionalidade;
		this.idade = idade;
		this.altura = altura;
		// Configura peso chamando o setCategoria junto
		this.setPeso(peso);
		this.vitorias = vitorias;
		this.derrotas = derrotas;
		this.empates = empates;
	}

	// Metodos getters and setters
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getNacionalidade() {
		return nacionalidade;
	}

	public void setNacionalidade(String nacionalidade) {
		this.nacionalidade = nacionalidade;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	public double getAltura() {
		return altura;
	}

	public void setAltura(double altura) {
		this.altura = altura;
	}

	public String getCategoria() {
		return categoria;
	}

	private void setCategoria() {
		if(this.peso < 52.2) {
			this.categoria = "Inválido";
		}
		else if(this.peso <= 78.3) {
			this.categoria = "leve";
		}else if(this.peso <= 83.9) {
			this.categoria = "Médio";
		}else if(this.peso <= 120.2) {
			this.categoria = "Pesado";
		}else {
			this.categoria = "Inválido";
		}
	}

	public double getPeso() {
		return peso;
	}

	// Alteração no setPeso, Muda a categoria de acordo com o peso
	public void setPeso(double peso) {
		this.peso = peso;
		this.setCategoria();
	}

	public int getVitorias() {
		return vitorias;
	}

	public void setVitorias(int vitorias) {
		this.vitorias = vitorias;
	}

	public int getDerrotas() {
		return derrotas;
	}

	public void setDerrotas(int derrotas) {
		this.derrotas = derrotas;
	}

	public int getEmpates() {
		return empates;
	}

	public void setEmpates(int empates) {
		this.empates = empates;
	}
	
	
	// Metodos

	public void apresentar() {
		System.out.println("Apresentamos o lutador");
		System.out.println("Lutador: " + this.getNome());
		System.out.println("Origem: " + this.getNacionalidade());
		System.out.println(this.getIdade() + " anos");
		System.out.println(this.getAltura() + " m de altura");
		System.out.println("Pesando: " + this.getPeso() + " Kg");
		System.out.println("Lutas ganhadas: " + this.getVitorias());
		System.out.println("Lutas perdidas: " + this.getDerrotas());
		System.out.println("Lutas empatadas: " + this.getEmpates());
		System.out.println("-----------------------------------------");
		
	}
	
	public void apresentarLento() throws InterruptedException {
	    Thread.sleep(800);

	    System.out.println("Apresentamos o lutador");
	    Thread.sleep(800);

	    System.out.println("Lutador: " + this.nome);
	    Thread.sleep(800);

	    System.out.println("Origem: " + this.nacionalidade);
	    Thread.sleep(800);

	    System.out.println(this.idade + " anos");
	    Thread.sleep(800);

	    System.out.println(this.altura + " m de altura");
	    Thread.sleep(800);

	    System.out.println("Pesando: " + this.peso + " Kg");
	    Thread.sleep(800);
	}

	public void status() {
		
		System.out.println(this.getNome()+ " e sua categoria é " +this.getCategoria());
		System.out.println(this.getVitorias() + " vitorias");
		System.out.println(this.getDerrotas() + " derrotas");
		System.out.println(this.getEmpates() + " empates");
		System.out.println("-----------------------------------------");

	}

	public void ganharLuta() {
		this.setVitorias(this.getVitorias() + 1);

	}

	public void perderLuta() {
		this.setDerrotas(this.getDerrotas() + 1);

	}

	public void empatarLuta() {
		this.setEmpates(this.getEmpates() + 1);

	}
}
