import java.util.ArrayList; // Importación necesaria para el punto 3 (Colecciones)
import java.util.List;

// -------------------------------------------------------------------------
// REQUISITO 1 y 2: Clase con Sobrecarga de Métodos y Manejo de Errores
// -------------------------------------------------------------------------
class CalculadoraArea {

    // CASO 1: Sobrecarga para CUADRADO (Recibe 1 parámetro)
    public int calcularArea(int lado) {
        // [PUNTO 2] Manejo de errores: Validación de datos de entrada
        if (lado <= 0) {
            throw new IllegalArgumentException("El lado del cuadrado debe ser un número mayor a cero.");
        }
        
        int area = lado * lado;
        System.out.println("[Cuadrado] Lado: " + lado + " -> Área calculada: " + area);
        return area;
    }

    // CASO 2: Sobrecarga para RECTÁNGULO (Recibe 2 parámetros)
    public int calcularArea(int base, int altura) {
        // [PUNTO 2] Manejo de errores: Validación de datos de entrada
        if (base <= 0 || altura <= 0) {
            throw new IllegalArgumentException("La base y la altura deben ser números mayores a cero.");
        }
        
        int area = base * altura;
        System.out.println("[Rectángulo] Base: " + base + ", Altura: " + altura + " -> Área calculada: " + area);
        return area;
    }
}

// -------------------------------------------------------------------------
// CLASE PRINCIPAL: Control del flujo, Colecciones y Try-Catch
// -------------------------------------------------------------------------
public class Principal {
    public static void main(String[] args) {
        
        // Instancia de la calculadora
        CalculadoraArea calculadora = new CalculadoraArea();

        // [PUNTO 3] Colecciones: Usamos un ArrayList para almacenar los resultados dinámicamente
        List<Integer> historialAreas = new ArrayList<>();

        System.out.println("=== INICIANDO PRÁCTICA EN JAVA ===");

        // -----------------------------------------------------------------
        // PRUEBA 1: Ejecución normal (Sobrecarga + Colecciones)
        // -----------------------------------------------------------------
        try {
            System.out.println("\n--- Ejecución Correcta ---");
            
            // Usamos el método sobrecargado para cuadrado y guardamos el resultado
            int area1 = calculadora.calcularArea(5);
            historialAreas.add(area1);

            // Usamos el método sobrecargado para rectángulo y guardamos el resultado
            int area2 = calculadora.calcularArea(4, 6);
            historialAreas.add(area2);

            // [PUNTO 3] Mostramos los datos guardados en la colección
            System.out.println("\n[Colecciones] Áreas almacenadas en el ArrayList: " + historialAreas);

        } catch (IllegalArgumentException e) {
            System.out.println("Error inesperado en Bloque 1: " + e.getMessage());
        }

        // -----------------------------------------------------------------
        // PRUEBA 2: Captura de Excepciones (Manejo de Errores)
        // -----------------------------------------------------------------
        System.out.println("\n--- Provocando y Manejando un Error ---");
        try {
            // Intentamos calcular un área pasando un valor no válido (negativo)
            // Esto disparará el 'throw' que programamos en la clase CalculadoraArea
            calculadora.calcularArea(-3, 8); 
            
        } catch (IllegalArgumentException e) {
            // [PUNTO 2] El bloque catch atrapa el error y evita que el programa se caiga
            System.out.println("[Manejo de Errores] Se capturó una excepción con éxito:");
            System.out.println(" -> Mensaje del error: " + e.getMessage());
        } finally {
            // El bloque finally siempre se ejecuta, ideal para cierres o limpiezas
            System.out.println("[Manejo de Errores] Bloque 'finally' ejecutado de forma segura.");
        }

        System.out.println("\n=== FIN DE LA PRÁCTICA (El programa terminó sin caerse) ===");
    }
}
