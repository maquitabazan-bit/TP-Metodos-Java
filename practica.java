
public class practica {
    public static void main(String[] args) {
        nvluno.mostrarSaludo();
        nvluno.saludar("Usuario");
        System.out.println("El texto en mayúsculas es: " + new nvluno().convertirMayusculas("hola mundo"));
      System.out.println("El área del rectángulo es: " + nvluno.calcularArea(5, 3));
      System.out.println("Seleccione una opción:");
        System.out.println("1. Saludo fijo");
        System.out.println("2. Saludo personalizado");
        System.out.println("3. Calcular área de un rectángulo");
        System.out.println("4. Convertir texto a mayúsculas");
        System.out.println("5. Número par o impar");
        System.out.println("6. Calcular cuadrado de un número");
        System.out.println("7. Factorial de un número");
        System.out.println("8. Sumar múltiples números");
        System.out.println("9. Promedio de un arreglo de números");
        System.out.println("10. Buscar un valor en un array");
        System.out.println("11. Contar ocurrencias de una letra");
        System.out.println("12. Imprimir array de forma formateada");
        System.out.println("13. Invertir array");
        System.out.println("14. Estudiante con mejor nota");
        System.out.println("999. Salir del sistema");
        System.out.print("Ingrese una opción: ");

        System.out.println("El número 4 es par? " + new nvldos().esPar(4));
        System.out.println("El número 5 es par? " + new nvldos().esPar(5));
        System.out.println("El cuadrado de 5 es: " + new nvldos().cuadradoNumero(5));
        System.out.println("El factorial de 5 es: " + new nvldos().calcularFactorial(5));   

        System.out.println("La suma de los números es: " + new nvltres().sumarNumeros(new int[]{1, 2, 3, 4, 5}));
        System.out.println("El promedio de los números es: " + new nvltres().calcularPromedio(new double[]{1, 2, 3, 4, 5}));
        System.out.println("El número 3 está en el array? " + new nvltres().buscarNumero(new int[]{1, 2, 3, 4, 5}, 3));         
        System.out.println("La letra 'a' aparece " + new nvltres().buscarLetra("Hola, ¿cómo estás?", 'a') + " veces en el texto."); 

        System.out.println("El array formateado es: " + new nvlcuatro().separarEnteros(new int[]{1, 2, 3, 4, 5}));
        System.out.println("El array invertido es: " + new nvlcuatro().invertirNums(new int[]{1, 2, 3, 4, 5}));
        System.out.println("El mejor alumno es: " + new nvlcuatro().mejorAlumno(new String[]{"Juan", "María", "Pedro"}, new int[]{85, 92, 78}));    


       }










    }






    
