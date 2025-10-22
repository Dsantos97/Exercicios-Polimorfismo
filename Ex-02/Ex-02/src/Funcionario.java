
public class Funcionario {
  private String nome;
  private String cpf;

  public Funcionario(String n, String cpf) {
    this.nome = n;
    this.cpf = cpf;
  }

  public double calcularSalario () {
    
    return 1500.00;
  }

  public String getNome() {
    return nome;
  }

  public String getCpf() {
    return cpf;
  }

  
}
