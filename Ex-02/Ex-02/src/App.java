public class App {
    public static void main(String[] args) throws Exception {
        Funcionario [] listFuncionarios = new Funcionario[2];

        listFuncionarios[0] = new Gerente("carlos","02206073200");
        listFuncionarios[1] = new Programador("andrea","64612335400");

        for (Funcionario f : listFuncionarios) {
            System.out.println("funcionario :"+f.getNome());
            System.out.println("CPF:"+f.getCpf());
            System.out.println("Salario : "+f.calcularSalario());
        
        
        
        
        }

        
    }
}
