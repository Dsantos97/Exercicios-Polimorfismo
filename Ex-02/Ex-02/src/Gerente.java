public class Gerente extends Funcionario{

    public Gerente (String n,String cpf) {
      super(n,cpf);
    }
    
    @Override
    public double CalcularSalario() {
        return super.CalcularSalario()+500;

    }
    
}
