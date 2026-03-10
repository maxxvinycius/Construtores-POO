
package exerciciosconstrutores;


public class ExerciciosConstrutores {
        
        public static void main(String[] args) {
       Aluno aluno1 = new Aluno("max", 6.0, 2.5);
       aluno1.setNome("max");
            System.out.println("nome: " + aluno1.getNome());
            
       
       aluno1.verificarAprovacao();
       aluno1.calcularMedia();
       
            System.out.println("----");
       
       Aluno aluno2 = new Aluno("jairan", 10.0, 5.5);
       aluno2.setNome("jairan");
            System.out.println("nome: " + aluno2.getNome());
      aluno2.verificarAprovacao();
      aluno2.calcularMedia();
    }
      
    }
    

