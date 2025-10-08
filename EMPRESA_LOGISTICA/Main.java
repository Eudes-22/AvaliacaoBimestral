public class Main {
    public static void main(String[] args) {
        Transporte terrestre = new TransporteTerrestre(100); // 100 km
        Transporte aereo = new TransporteAereo(20);          // 20 kg
        Transporte maritimo = new TransporteMaritimo(10);    // 10 m³

        // Aplicando decoradores
        Transporte terrestreComSeguro = new SeguroDecorator(terrestre);
        Transporte aereoExpress = new EntregaRapidaDecorator(aereo);
        Transporte maritimoFull = new SeguroDecorator(new EntregaRapidaDecorator(maritimo));

        System.out.println("Tarifa Terrestre: " + terrestre.calcularTarifa());
        System.out.println("Tarifa Terrestre + Seguro: " + terrestreComSeguro.calcularTarifa());

        System.out.println("Tarifa Aéreo: " + aereo.calcularTarifa());
        System.out.println("Tarifa Aéreo Express: " + aereoExpress.calcularTarifa());

        System.out.println("Tarifa Marítimo: " + maritimo.calcularTarifa());
        System.out.println("Tarifa Marítimo Full (Seguro + Express): " + maritimoFull.calcularTarifa());
    }
}
