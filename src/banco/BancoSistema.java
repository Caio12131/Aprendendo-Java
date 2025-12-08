package banco;

import modelos.Conta;
import java.util.ArrayList;

public class BancoSistema {

    private final ArrayList<Conta> contas = new ArrayList<>();

    public Conta criarConta() {
        Conta nova = new Conta();
        contas.add(nova);
        return nova;
    }

    public Conta buscarConta(int numero) {
        for (Conta c : contas) {
            if (c.getNumero() == numero) return c;
        }
        return null;
    }

    public ArrayList<Conta> getContas() {
        return contas;
    }
}
