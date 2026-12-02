import java.util.ArrayList;
import java.util.List;

public class Revendedora {

    private List<Carro> listaCarros;

    public Revendedora(){
        listaCarros = new ArrayList<>();
    }

    public void adicionarCarro(Carro c){
        listaCarros.add(c);
    }

    public Carro pesquisarCarro(String p){
        Carro carroProcurado = null;
        for (Carro c : listaCarros){
            if (c.getPlaca().equals(p)){
                carroProcurado = c;
            }
        }
        return carroProcurado;
    }

    public Carro obterCarroMaisCaroDoAno(int ano){
        Carro carroMaisCaro = null;
        double maiorPreco = 0;
        for (Carro c : listaCarros){
            if (c.getAno() == ano){
                if (c.getPreco() > maiorPreco){
                    carroMaisCaro = c;
                    maiorPreco = c.getPreco();
                }
            }
        }
        return carroMaisCaro;
    }

    public List<Carro> buscarCarrosPorMarcaEPreco(String m, double x, double y){
        List<Carro> buscaCarros = new ArrayList<>();
        for (Carro c : listaCarros){
            if (c.getMarca().equals(m)){
                if (c.getPreco() >= x && c.getPreco() <= y){
                    buscaCarros.add(c);
                }
            }
        }
        return buscaCarros;
    }
}
