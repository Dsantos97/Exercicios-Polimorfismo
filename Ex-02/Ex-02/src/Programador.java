public class Programador extends Funcionario {

    public Programador (String n ,String cpf) {
      super(n,cpf);
    }
    
    
    
    @Override
    public double CalcularSalario() {
        return super.CalcularSalario()*1.20;
    }
    
}
