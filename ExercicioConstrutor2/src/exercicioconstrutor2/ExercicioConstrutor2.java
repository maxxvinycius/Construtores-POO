
package exercicioconstrutor2;


public class ExercicioConstrutor2 {

    
    public static void main(String[] args) {
        Funcionario f1 = new Funcionario("max", -1000, "analista");
        f1.exibirDados();
        System.out.println("----");
        
        Funcionario f2  = new Funcionario("anderson", 2500.0, "desenvoldedor");
        f2.exibirDados();
        
    }
    
}
