
/**
 *Classe Livro
    Atributos: Título, Autor, ISBN, Disponível
    Métodos: Emprestar(), Devolver(), ExibirInformacoes()

 *
 */
public class Livro
{
    protected String titulo, autor;
    protected int ISBN;
    protected boolean disponivel;

    
    public Livro(String titulo, String autor, int ISBN, boolean disponivel)
    {
       this.titulo = titulo;
       this.autor = autor;
       this.ISBN = ISBN;
       this.disponivel = disponivel;
    }

    
    public void Emprestar()
    {
        if(this.disponivel == true){
            System.out.println("Livro emprestado com sucesso.\n");
            this.disponivel = false;
        }
        else{
            System.out.println("Livro atualmente indisponivel.\n");
        }
    }
    
    public void Devolver()
    {
        if(this.disponivel == true){
            System.out.println("Livro já estava disponivel.\n");
        }
        else{
            System.out.println("Livro devolvido com sucesso.\n");
            this.disponivel = true;
        }
    }
    
    public void ExibirInformacoes(){
        String dados = "Nome: " + this.titulo;
        dados += "\nAutor: " + this.autor;
        dados += "\nISBN: " + this.ISBN;
        dados += "\nDisponibilidade: " + this.disponivel;

        System.out.println(dados);
    }
}