
/**
 Classe usuario
	Atributos: Nome, ID
	Método: ExibirTipoUsuario()

 */
public class Usuario
{
    protected String nome;
    protected int ID;

    public Usuario(String nome, int ID)
    {
        this.nome = nome;
        this.ID = ID;
    }

    
    public void ExibirTipoUsuario()
    {
        System.out.println("\nTipo do usuario: Não Afiliado");
    }
}
