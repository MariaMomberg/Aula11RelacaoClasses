package relacaoClasse.atividades;

public class PrincipalAgregComp {
	    public static void main(String[] args) {
	       
	        Departamento dep = new Departamento("Recursos Humanos");
	        Empresa empresa = new Empresa("Malu's business", dep);

	        System.out.println("Empresa: " + empresa.getNome());
	        System.out.println("Departamento: " + empresa.getDepartamento().getNome());

	        System.out.println();

	        Livro livro = new Livro("Hábitos que fazem a diferença", "Maria Momberg");
	        System.out.println("Livro: " + livro.getTitulo());
	        System.out.println("Autor: " + livro.getAutor().getNome());
	    }
	}

