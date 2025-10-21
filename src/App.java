public class App {
    public static void main(String[] args) throws Exception {
        ListaReproduccion list = new ListaReproduccion();

        list.printPlayList();
        list.add("Hellraiser",291);
        list.add("Hells Bells",312);
        list.add("November Rain",537);

        list.printPlayList();
    }
}