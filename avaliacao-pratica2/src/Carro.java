import java.time.LocalDate;

public class Carro {

    private String marca;
    private String modelo;
    private String placa;
    private int ano;
    private double preco;
    private LocalDate dataAquisicao;

    public Carro(String marca, String modelo, String placa, int ano, double preco, LocalDate dataAquisicao) {
        setMarca(marca);
        setModelo(modelo);
        setPlaca(placa);
        setAno(ano);
        setPreco(preco);
        setDataAquisicao(dataAquisicao);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.isBlank()){
            throw new IllegalArgumentException("Marca invalida");
        }
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.isBlank()){
            throw new IllegalArgumentException("Modelo invalido");
        }
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        if (placa == null || placa.isBlank()){
            throw new IllegalArgumentException("Placa invalida");
        }
        this.placa = placa;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        if (ano > 2026){
            throw new IllegalArgumentException("Ano invalido");
        }
        this.ano = ano;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco <= 0){
            throw new IllegalArgumentException("Preço invalido");
        }
        this.preco = preco;
    }

    public LocalDate getDataAquisicao() {
        return dataAquisicao;
    }

    public void setDataAquisicao(LocalDate dataAquisicao) {
        if (dataAquisicao == null || dataAquisicao.isAfter(LocalDate.now())){
            throw new IllegalArgumentException("Data aquisicao invalida");
        }
        this.dataAquisicao = dataAquisicao;
    }

    public double depreciacaoCarro( LocalDate a){
        if (a == null || a.isBefore(LocalDate.of(2027, 1, 1))){
            throw new IllegalArgumentException("Ano invalido");
        }
        if (ano < 2016){
            return preco - preco / Math.pow(1.07, a.getMonthValue());
        }
        return preco - preco * Math.pow(1.05, a.getMonthValue());
    }

    @Override
    public String toString() {
        return "Carro{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", placa='" + placa + '\'' +
                ", ano='" + ano + '\'' +
                ", preco=" + preco +
                ", dataAquisicao=" + dataAquisicao +
                '}';
    }
}
