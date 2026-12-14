import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		

		Scanner teclado = new Scanner(System.in);
		System.out.println("===LISTA DEL CATALOGO===");
		
		
		//PRODUCTO 1
		System.out.print("Introduce código: ");
        String codigo = teclado.nextLine();
        
        
        System.out.print("Introduce modelo: ");
        String modelo = teclado.nextLine();
        
        System.out.println("Introduce categoria");
        String categoria = teclado.nextLine();
        
        System.out.print("Introduce precio (€): ");
        double precioBase = Double.parseDouble(teclado.nextLine());
        
        System.out.print("Introduce unidades en stock: ");
        int stock = Integer.parseInt(teclado.nextLine());
        
        System.out.print("Reacondicionado T/F: ");
        boolean reacondicionado = Boolean.parseBoolean(teclado.nextLine());
        
		ComponentesPC comp1 = new ComponentesPC(codigo, modelo, categoria, precioBase, stock, reacondicionado);
		
		
		System.out.println("Lista de comp1" + " Codigo=" + codigo + " MODELO=" + modelo + " CATEGORIA=" + categoria + " PRECIOBASE=" + precioBase + " STOCK=" + stock + " REACONDICIONADO=" + reacondicionado);
		//PRODUCTO 2
		System.out.print("Introduce código: ");
        String codigo2 = teclado.nextLine();
        
        
        System.out.print("Introduce modelo: ");
        String modelo2 = teclado.nextLine();
        
        System.out.println("Introduce categoria");
        String categoria2 = teclado.nextLine();
        
        System.out.print("Introduce precio (€): ");
        double precioBase2 = Double.parseDouble(teclado.nextLine());
        
        System.out.print("Introduce unidades en stock: ");
        int stock2 = Integer.parseInt(teclado.nextLine());
        
        System.out.print("Reacondicionado T/F: ");
        boolean reacondicionado2 = Boolean.parseBoolean(teclado.nextLine());
        
        ComponentesPC comp2 = new ComponentesPC(codigo2, modelo2, categoria2 ,precioBase2, stock2, reacondicionado2);
        
        System.out.println("Lista de comp2 " + " Codigo=" + codigo2 + " MODELO=" + modelo2 + " CATEGORIA=" + categoria2 + " PRECIOBASE=" + precioBase2 + " STOCK=" + stock2 + " REACONDICIONADO=" + reacondicionado2);
        
		// Comparación de objetos con el método equals()
        if (comp1.equals(comp2)) {
            System.out.println("\nES IGUAL");
        } else {
            System.out.println("\nSON DISTINTOS");
        }

        // Simulación de venta
        
        
        if (comp2.getStock() > 0) {
            System.out.println("\n[Producto Disponible] " + comp2.toString());
        } 
        else {
            System.out.println("\n[AVISO] El producto " + comp2.getModelo() + " se encuentra AGOTADO.");
        }
        teclado.close();
	}

}
