
/**
 Classes  Professor
	Professor: possui departamento
	implementa: ExibirTipoUsuario()

 */
public class Professor extends Usuario
{
    private String departamento;
    
    public Professor(String nome, int ID, String departamento)
    {
        super(nome, ID);
        this.departamento = departamento;
    }

    
    public void ExibirTipoUsuario()
    {
        System.out.println("Tipo do usuario: Professor");
    }
}
