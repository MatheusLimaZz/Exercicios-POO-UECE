package uece.trabalho1_robo;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/*
 * Subclasse exigida no item 3 do Trabalho 1:
 * Se o ultimo movimento foi invalido, garante que o proximo movimento seja valido.
 */
public class RoboInteligente extends Robo {
    private boolean ultimoFoiInvalido = false;
    private final Random rng;

    public RoboInteligente(String cor) {
        this(cor, new Random());
    }

    public RoboInteligente(String cor, Random rng) {
        super(cor);
        this.rng = rng;
    }

    @Override
    public void mover(String direcao) throws MovimentoInvalidoException {
        if (ultimoFoiInvalido) {
            List<String> validas = direcoesValidas();
            String escolhida = validas.get(rng.nextInt(validas.size()));
            ultimoFoiInvalido = false;
            super.mover(escolhida);
            return;
        }
        try {
            super.mover(direcao);
            ultimoFoiInvalido = false;
        } catch (MovimentoInvalidoException e) {
            ultimoFoiInvalido = true;
            throw e;
        }
    }

    private List<String> direcoesValidas() {
        List<String> lista = new ArrayList<>();
        if (y + 1 < LIMITE) lista.add("up");
        if (y - 1 >= 0) lista.add("down");
        if (x + 1 < LIMITE) lista.add("right");
        if (x - 1 >= 0) lista.add("left");
        return lista;
    }
}
