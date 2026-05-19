
package jogodedigitaca;


public class Frase {
    private String texto;

    public Frase(String texto) {
        this.texto = texto;
    }

    public String getTexto() {
        return texto;
    }

    public boolean comparar(String outra) {
        return texto.equals(outra);
    }
}

