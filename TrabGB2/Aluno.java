
/**
 Classes Aluno 
	Aluno: possui curso
	implementa: ExibirTipoUsuario()

 */
public class Aluno extends Usuario
{
    private String curso;
    
    public Aluno(String nome, int ID, String curso)
    {
        super(nome, ID);
        this.curso = curso;
    }

    
    public void ExibirTipoUsuario()
    {
        System.out.println("Tipo do usuario: Aluno");
    }
}
