
package exerciciosconstrutores;


public class Aluno {
    private String nome;
    private double nota1;
    private double nota2;
    
    public double calcularMedia(){
        return(nota1 + nota2) /2;
    
    }
    public boolean verificarAprovacao(){
        double media = calcularMedia();
        if(media >= 6) {
            System.out.println("Passou!");
        }else{
            System.out.println("Rodou!");
        }
        return media >=6;

    }
    public Aluno (String nome, double nota1, double nota2){
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
        
        if(nota1 <0 || nota1 >10 ){
            this.nota1 = 11;
            System.out.println("nota inválida");
        }else{
            this.nota1 = nota1;
        }
        if(nota2 <0 || nota2 >10 ){
            this.nota2 = 0;
            System.out.println("nota válida");
        }else{
            this.nota2 = nota2;

}
        
    }
    public String getNome(){
        return nome;
        
    }
    public void setNome (String nome) {
        this.nome = nome;
    }
}
