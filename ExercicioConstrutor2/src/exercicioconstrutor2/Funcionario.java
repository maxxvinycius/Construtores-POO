
package exercicioconstrutor2;


public class Funcionario {
   private String nome;
           private double salario;
           private String cargo;
           
           public Funcionario(String nome, double salario, String cargo) {
        this.nome = nome;
        this.salario = salario < 0 ? 0 : salario; 
        this.cargo = cargo;
    }

   
    public void aumentarSalario(double percentual) {
        if (percentual > 0) {
            salario += salario * (percentual / 100);
        } else {
            System.out.println("Percentual inválido!");
        }
    }

    
    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
        System.out.println("Salário: R$" + salario);
    }

    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if(salario >= 0){
            this.salario = salario;
        } else {
            System.out.println("Salário inválido!");
        }
    }
}
