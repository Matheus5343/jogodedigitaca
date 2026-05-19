
package jogodedigitaca;
import jogodedigitaca.Frase;
import java.io.*;
import java.util.ArrayList;
public class controller {

    private ArrayList<Frase> frases;
    private int indiceAtual;
    private int score;
    private int scoreMaximo;

    public controller() throws Exception {
        frases = new ArrayList<>();
        indiceAtual = 0;
        score = 0;
        carregarFrases();
        carregarScoreMaximo();
    }

    private void carregarFrases() throws Exception {
        File arquivo = new File("frases.txt");
        if (!arquivo.exists()) {
            throw new FileNotFoundException("Arquivo frases.txt não encontrado!");
        }
        BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(arquivo), "UTF-8"));
        String linha;
        while ((linha = reader.readLine()) != null) {
            linha = linha.trim();
            if (!linha.isEmpty()) {
                frases.add(new Frase(linha));
            }
        }
        reader.close();
        if (frases.isEmpty()) {
            throw new Exception("Nenhuma frase encontrada!");
        }
    }

    private void carregarScoreMaximo() {
        try {
            File arquivo = new File("score.txt");
            if (!arquivo.exists()) { scoreMaximo = 0; return; }
            BufferedReader reader = new BufferedReader(new FileReader(arquivo));
            String linha = reader.readLine();
            reader.close();
            scoreMaximo = linha != null ? Integer.parseInt(linha.trim()) : 0;
        } catch (Exception e) {
            scoreMaximo = 0;
        }
    }

    public void salvarScoreMaximo() {
        try {
            if (score > scoreMaximo) scoreMaximo = score;
            PrintWriter writer = new PrintWriter(new FileWriter("score.txt"));
            writer.println(scoreMaximo);
            writer.close();
        } catch (Exception e) {
            System.out.println("Erro ao salvar score: " + e.getMessage());
        }
    }

    public Frase getFraseAtual() {
        if (indiceAtual < frases.size()) return frases.get(indiceAtual);
        return null;
    }

    public boolean confirmar(String digitado) {
        Frase atual = getFraseAtual();
        if (atual == null) return false;
        boolean correto = atual.comparar(digitado);
        if (correto) score++;
        indiceAtual++;
        return correto;
    }

    public boolean temProximaFrase() { return indiceAtual < frases.size(); }
    public int getScore() { return score; }
    public int getScoreMaximo() { return scoreMaximo; }
    public int getTotalFrases() { return frases.size(); }
    public int getIndiceAtual() { return indiceAtual; }
}
