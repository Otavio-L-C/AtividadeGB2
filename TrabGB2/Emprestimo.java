
/**
Classe Emprestimo
    Composição com Livro e Usuario
    Atributos: DataEmpestimo, DataDevolucao
    Método: ExibirResumoEmprestimo()

 */
public class Emprestimo
{
    public Livro livro;
    public Usuario usuario;
    private double dataEmprestimo, dataDevolucao;

    public Emprestimo(Livro livro, Usuario usuario, double dataEmprestimo, double dataDevolucao)
    {
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = dataDevolucao;
    }

    public void ExibirResumoEmprestimo()
    {
        System.out.println("Dados do livro:\n ");
        livro.ExibirInformacoes();
        livro.Emprestar();
        System.out.println("Dados do Usuario:\n ");
        System.out.println("Nome: " + usuario.nome);
        usuario.ExibirTipoUsuario();
        System.out.println("Data do Emprestimo: " + this.dataEmprestimo);
        System.out.println("\n-------------------\n ");
    }
    
    
    //metodo para poder devolver
    public void ExibirResumoDevolucao()
    {
        System.out.println("Dados do livro:\n ");
        livro.ExibirInformacoes();
        livro.Devolver();
        System.out.println("Dados do Usuario:\n ");
        System.out.println("Nome: " + usuario.nome);
        usuario.ExibirTipoUsuario();
        System.out.println("Data da devolução: " + this.dataDevolucao);
        System.out.println("\n-------------------\n ");
    }
}
