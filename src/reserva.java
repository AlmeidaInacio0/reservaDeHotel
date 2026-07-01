public class reserva {

    private String nomeDoHospede;
    private String tipoDoQuarto;
    private int diasDaDiaria;
    private double valorDaDiaria;

    public reserva(String nomeDoHospede,
                   String tipoDoQuarto,
                   int diasDaDiaria,
                   double valorDaDiaria) {
        this.nomeDoHospede = nomeDoHospede;
        this.tipoDoQuarto = tipoDoQuarto;
        this.setDiasDaDiaria(diasDaDiaria);
        this.setValorDaDiaria(valorDaDiaria);
    }

    public String getnomeDoHospede() {
        return nomeDoHospede;
    }
    public String gettipoDoQuarto() {
        return tipoDoQuarto;
    }
    public int getdiasDaDiaria() {
        return diasDaDiaria;
    }
    public double getvalorDaDiaria() {
        return valorDaDiaria;
    }
    public double calcularValorDaDiaria(){
        return diasDaDiaria*valorDaDiaria;
    }
    @Override
    public String toString() {
        return "Hóspede: " + nomeDoHospede +
               "\nQuarto: " + tipoDoQuarto +
               "\nDias da diaria: " + diasDaDiaria +
               "\nDiarias: R$ " + String.format("%.2f", valorDaDiaria) +
               "Total: R$ " + String.format("%.2f", calcularValorDaDiaria());
    }
    public void setDiasDaDiaria(int diasDaDiaria) {
        if (diasDaDiaria <1){
            throw  new IllegalArgumentException(" Numero de dias não pode ser negativo");
        }
        this.diasDaDiaria = diasDaDiaria;
    }
    public void setValorDaDiaria(double valorDaDiaria) {
        if (valorDaDiaria <=0){
            throw new IllegalArgumentException("Valor da diaria não pode ser negativo ou zero");
        }
        this .valorDaDiaria = valorDaDiaria;
    }
}




