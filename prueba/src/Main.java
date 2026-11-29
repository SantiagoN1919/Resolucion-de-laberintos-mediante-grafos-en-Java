import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Laberinto laberinto = null;
        Grafo grafo = null;
        boolean salir = false;

        while (!salir) {
            System.out.println();
            System.out.println("===== MENU =====");
            System.out.println("1. Cargar laberinto");
            System.out.println("2. Resolver laberinto con DFS");
            System.out.println("3. Resolver laberinto con BFS");
            System.out.println("4. Resolver laberinto con Dijkstra");
            System.out.println("5. Mostrar las tres soluciones");
            System.out.println("6. Salir");
            System.out.print("Opcion: ");

            int opcion;
            try {
                opcion = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Ruta del archivo: "+ "(Ruta completa)");
                    String ruta = sc.nextLine();
                    try {
                        Laberinto nuevo = Laberinto.cargar(ruta);
                        laberinto = nuevo;
                        grafo = new Grafo(nuevo); // descarta resultados anteriores
                        System.out.println("Laberinto cargado: " + nuevo.getFilas() + " renglones x "
                                + nuevo.getColumnas() + " columnas, "
                                + grafo.getVertices().tamano() + " vertices.");
                    } catch (LaberintoException e) {
                        System.out.println("No se pudo cargar el laberinto: " + e.getMessage());
                        if (laberinto != null) {
                            System.out.println("Se conserva el laberinto anterior.");
                        }
                    }
                    break;

                case 2:
                    if (laberinto == null) {
                        System.out.println("Primero debe cargar un laberinto (opcion 1).");
                    } else {
                        long pausaDfs = pedirPausa(sc);
                        List<Vertice> orden = grafo.DFS();
                        new Visualizador(laberinto, sc, pausaDfs)
                                .despliegaLaberinto(orden, grafo.getResultadoDFS());
                    }
                    break;
                case 3: //tarda lo suyo
                    if (laberinto == null) {
                        System.out.println("Primero debe cargar un laberinto (opcion 1).");
                    } else {
                        long pausa = pedirPausa(sc);
                        List<Vertice> orden = grafo.BFS();
                        new Visualizador(laberinto, sc, pausa)
                                .despliegaLaberinto(orden, grafo.getResultadoBFS());
                    }
                    break;
                case 4:
                    if (laberinto == null) {
                        System.out.println("Primero debe cargar un laberinto (opcion 1).");
                    } else {
                        long pausaDij = pedirPausa(sc);
                        List<Vertice> ordenDij = grafo.caminoMasCorto();
                        new Visualizador(laberinto, sc, pausaDij)
                                .despliegaLaberinto(ordenDij, grafo.getResultadoDijkstra());
                    }
                    break;
                case 5:
                    if (laberinto == null) {
                         System.out.println("Primero debe cargar un laberinto (opcion 1).");
                    } else {
                        if (grafo.getResultadoDFS() == null) grafo.DFS();
                        if (grafo.getResultadoBFS() == null) grafo.BFS();
                        if (grafo.getResultadoDijkstra() == null) grafo.caminoMasCorto();

                        Visualizador vis = new Visualizador(laberinto, sc, 0);
                        vis.mostrarResumen(grafo.getResultadoDFS());
                        vis.mostrarResumen(grafo.getResultadoBFS());
                        vis.mostrarResumen(grafo.getResultadoDijkstra());
                    }
                    break;
                case 6:
                    salir = true;
                    System.out.println("Hasta luego.");
                    break;

                default:
                    System.out.println("Opcion invalida. Intente de nuevo.");
            }
        }
        sc.close();
    }

    private static long pedirPausa(Scanner sc) {
    System.out.print("Pausa entre pasos en ms (Enter = 30, 0 = avanzar con tecla): ");
    String entrada = sc.nextLine().trim();
    if (entrada.isEmpty()) {
        return 30;
    }
    try {
        return Long.parseLong(entrada);
    } catch (NumberFormatException e) {
        System.out.println("Valor invalido, se usara 30 ms.");
        return 30;
    }
}
}