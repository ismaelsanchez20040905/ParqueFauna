package org.example.app;

import org.example.animales.*;
import org.example.contratos.*;
import org.example.modelo.*;
import org.example.servicios.ParqueFauna;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static final Scanner entrada = new Scanner(System.in);
    private static final ParqueFauna parque = new ParqueFauna();

    private static final String[] TIPOS = {
            "",
            "Pato", "Águila", "Pingüino", "Ganso", "Cisne", "Avestruz", "Flamenco", "Pelícano", "Loro",
            "Delfín", "Foca", "Elefante", "Murciélago", "Hipopótamo", "Perro", "Orca",
            "Mono", "Jaguar", "Guepardo", "Koala", "Nutria", "Oso",
            "Tortuga terrestre", "Cocodrilo", "Iguana",
            "Tiburón", "Pulpo"
    };

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");
            try {
                ejecutarOpcion(opcion);
            } catch (IllegalArgumentException e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n===== PARQUE DE FAUNA =====");
        System.out.println("1. Registrar animal");
        System.out.println("2. Mostrar todos los animales");
        System.out.println("3. Buscar animal por ID");
        System.out.println("4. Buscar animal por nombre");
        System.out.println("5. Modificar información de un animal");
        System.out.println("6. Eliminar animal");
        System.out.println("7. Escuchar sonidos");
        System.out.println("8. Clasificar animales por tipo");
        System.out.println("9. Clasificar animales por capacidad");
        System.out.println("10. Ejecutar actividad de un animal");
        System.out.println("11. Alimentar animal");
        System.out.println("12. Permitir descansar a un animal");
        System.out.println("13. Duplicar animal");
        System.out.println("14. Mostrar animales con varias capacidades");
        System.out.println("15. Mostrar estadísticas");
        System.out.println("0. Salir");
    }

    private static void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1:  registrarAnimal(); break;
            case 2:  mostrarTodos(); break;
            case 3:  buscarPorId(); break;
            case 4:  buscarPorNombre(); break;
            case 5:  modificarAnimal(); break;
            case 6:  eliminarAnimal(); break;
            case 7:  escucharSonidos(); break;
            case 8:  clasificarPorTipo(); break;
            case 9:  clasificarPorCapacidad(); break;
            case 10: ejecutarActividad(); break;
            case 11: alimentarAnimal(); break;
            case 12: descansarAnimal(); break;
            case 13: duplicarAnimal(); break;
            case 14: mostrarVariasCapacidades(); break;
            case 15: parque.mostrarEstadisticas(); break;
            case 0:  System.out.println("Hasta pronto."); break;
            default: System.out.println("Opción inválida. Intente de nuevo.");
        }
    }

    private static void mostrarTodos() {
        ArrayList<Animal> lista = parque.getAnimals();
        if (lista.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        for (Animal a : lista) {
            a.mostrarInformacion();
        }
    }

    private static void buscarPorId() {
        int id = leerEntero("ID a buscar: ");
        Animal a = parque.buscarPorId(id);
        if (a == null) {
            System.out.println("No existe un animal con el ID " + id + ".");
        } else {
            a.mostrarInformacion();
        }
    }

    private static void buscarPorNombre() {
        String texto = leerTexto("Nombre a buscar: ");
        ArrayList<Animal> encontrados = parque.buscarPorNombre(texto);
        if (encontrados.isEmpty()) {
            System.out.println("No se encontraron animales con ese nombre.");
            return;
        }
        for (Animal a : encontrados) {
            a.mostrarInformacion();
        }
    }

    private static void modificarAnimal() {
        Animal a = pedirAnimal();
        if (a == null) return;
        int op;
        do {
            System.out.println("\n--- Modificar a " + a.getNombre() + " ---");
            System.out.println("1. Nombre");
            System.out.println("2. Edad");
            System.out.println("3. Peso");
            System.out.println("4. Energía");
            System.out.println("5. Hábitat");
            System.out.println("0. Regresar");
            op = leerEnteroEntre("Seleccione: ", 0, 5);
            switch (op) {
                case 1: a.setNombre(leerTextoNoVacio("Nuevo nombre: ")); break;
                case 2: a.setEdad(leerEnteroEntre("Nueva edad: ", 0, 200)); break;
                case 3: a.setPeso(leerDoubleMayorCero("Nuevo peso (kg): ")); break;
                case 4: a.setEnergia(leerEnteroEntre("Nueva energía (0-100): ", 0, 100)); break;
                case 5: a.setHabitad(leerTextoNoVacio("Nuevo hábitat: ")); break;
                default: break;
            }
            if (op != 0) {
                System.out.println("Información actualizada:");
                a.mostrarInformacion();
            }
        } while (op != 0);
    }

    private static void eliminarAnimal() {
        int id = leerEntero("ID del animal a eliminar: ");
        if (parque.eliminar(id)) {
            System.out.println("Animal eliminado correctamente.");
        } else {
            System.out.println("No existe un animal con ese ID.");
        }
    }

    private static void escucharSonidos() {
        ArrayList<Animal> lista = parque.getAnimals();
        if (lista.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        for (Animal a : lista) {
            a.emitirSonido();
        }
    }

    private static void clasificarPorTipo() {
        ArrayList<Animal> lista = parque.getAnimals();
        if (lista.isEmpty()) {
            System.out.println("No hay animales registrados.");
            return;
        }
        System.out.println("\n--- Mamíferos ---");
        int n = 0;
        for (Animal a : lista) if (a instanceof Mamifero) { a.mostrarInformacion(); n++; }
        if (n == 0) System.out.println("Ninguno.");

        System.out.println("\n--- Aves ---");
        n = 0;
        for (Animal a : lista) if (a instanceof Ave) { a.mostrarInformacion(); n++; }
        if (n == 0) System.out.println("Ninguna.");

        System.out.println("\n--- Reptiles ---");
        n = 0;
        for (Animal a : lista) if (a instanceof Reptil) { a.mostrarInformacion(); n++; }
        if (n == 0) System.out.println("Ninguno.");

        System.out.println("\n--- Peces ---");
        n = 0;
        for (Animal a : lista) if (a instanceof Pez) { a.mostrarInformacion(); n++; }
        if (n == 0) System.out.println("Ninguno.");

        System.out.println("\n--- Invertebrados ---");
        n = 0;
        for (Animal a : lista) if (a instanceof Invertebrados) { a.mostrarInformacion(); n++; }
        if (n == 0) System.out.println("Ninguno.");
    }

    private static void clasificarPorCapacidad() {
        int op;
        do {
            System.out.println("\n--- Clasificar por capacidad ---");
            System.out.println("1. Voladores");
            System.out.println("2. Nadadores");
            System.out.println("3. Caminantes");
            System.out.println("4. Trepadores");
            System.out.println("5. Corredores");
            System.out.println("6. Buceadores");
            System.out.println("0. Regresar");
            op = leerEnteroEntre("Seleccione: ", 0, 6);
            switch (op) {
                case 1: mostrarCapacidad("Voladores", parque.getVoladores()); break;
                case 2: mostrarCapacidad("Nadadores", parque.getNadadores()); break;
                case 3: mostrarCapacidad("Caminantes", parque.getCaminantes()); break;
                case 4: mostrarCapacidad("Trepadores", parque.getTrepadores()); break;
                case 5: mostrarCapacidad("Corredores", parque.getCorredores()); break;
                case 6: mostrarCapacidad("Buceadores", parque.getBuceadores()); break;
                default: break;
            }
        } while (op != 0);
    }

    private static void mostrarCapacidad(String titulo, ArrayList<?> lista) {
        System.out.println("\n--- " + titulo + " (" + lista.size() + ") ---");
        if (lista.isEmpty()) {
            System.out.println("No hay animales con esta capacidad.");
            return;
        }
        for (Object o : lista) {
            ((Animal) o).mostrarInformacion();
        }
    }

    private static void ejecutarActividad() {
        int op;
        do {
            System.out.println("\n--- Actividades ---");
            System.out.println("1. Volar");
            System.out.println("2. Nadar");
            System.out.println("3. Caminar");
            System.out.println("4. Trepar");
            System.out.println("5. Correr");
            System.out.println("6. Bucear");
            System.out.println("0. Regresar");
            op = leerEnteroEntre("Seleccione una actividad: ", 0, 6);
            if (op == 0) break;

            Animal a = pedirAnimal();
            if (a == null) continue;

            switch (op) {
                case 1:
                    if (a instanceof Volador v) v.volar(); else noSoporta(a, "volar");
                    break;
                case 2:
                    if (a instanceof Nadador n) n.nadar(); else noSoporta(a, "nadar");
                    break;
                case 3:
                    if (a instanceof Caminante c) c.caminar(); else noSoporta(a, "caminar");
                    break;
                case 4:
                    if (a instanceof Trepador t) t.trepar(); else noSoporta(a, "trepar");
                    break;
                case 5:
                    if (a instanceof Corredor r) r.correr(); else noSoporta(a, "correr");
                    break;
                case 6:
                    if (a instanceof Buceador b) b.bucear(); else noSoporta(a, "bucear");
                    break;
                default:
                    break;
            }
            System.out.println("Energía actual de " + a.getNombre() + ": " + a.getEnergia());
        } while (op != 0);
    }

    private static void noSoporta(Animal a, String actividad) {
        System.out.println("Capacidad no soportada: " + a.getNombre()
                + " (" + a.obtenerTipoAnimal() + ") no puede " + actividad + ".");
    }

    private static void alimentarAnimal() {
        Animal a = pedirAnimal();
        if (a == null) return;
        System.out.println("1. Alimentar sin cantidad (+20 de energía)");
        System.out.println("2. Alimentar con cantidad (+5 por unidad)");
        int op = leerEnteroEntre("Seleccione: ", 1, 2);
        if (op == 1) {
            a.alimantar();
        } else {
            a.alimentar(leerEnteroEntre("Cantidad: ", 1, 1000));
        }
        System.out.println(a.getNombre() + " alimentado. Energía actual: " + a.getEnergia()
                + " | Alimentaciones: " + a.getCantidadAlientos());
    }

    private static void descansarAnimal() {
        Animal a = pedirAnimal();
        if (a == null) return;
        System.out.println("1. Descansar sin minutos (+10 de energía)");
        System.out.println("2. Descansar con minutos (+1 por minuto)");
        int op = leerEnteroEntre("Seleccione: ", 1, 2);
        if (op == 1) {
            a.descansar();
        } else {
            a.descansar(leerEnteroEntre("Minutos: ", 1, 1000));
        }
        System.out.println(a.getNombre() + " descansó. Energía actual: " + a.getEnergia());
    }

    private static void duplicarAnimal() {
        int id = leerEntero("ID del animal a duplicar: ");
        Animal copia = parque.duplicar(id);
        if (copia == null) {
            System.out.println("No existe un animal con ese ID.");
        } else {
            System.out.println("Animal duplicado:");
            copia.mostrarInformacion();
        }
    }

    private static void mostrarVariasCapacidades() {
        int encontrados = 0;
        for (Animal a : parque.getAnimals()) {
            int caps = parque.contarCapacidades(a);
            if (caps >= 2) {
                System.out.print("[" + caps + " capacidades] ");
                a.mostrarInformacion();
                encontrados++;
            }
        }
        if (encontrados == 0) {
            System.out.println("No hay animales con varias capacidades.");
        }
    }

    private static Animal pedirAnimal() {
        int id = leerEntero("ID del animal: ");
        Animal a = parque.buscarPorId(id);
        if (a == null) {
            System.out.println("No existe un animal con el ID " + id + ".");
        }
        return a;
    }

    private static void registrarAnimal() {
        System.out.println("\nTipos de animal:");
        for (int i = 1; i < TIPOS.length; i++) System.out.println(i + ". " + TIPOS[i]);
        int t = leerEntero("Seleccione el tipo (0 para cancelar): ");
        if (t == 0) return;
        if (t < 0 || t >= TIPOS.length) {
            System.out.println("Tipo inválido.");
            return;
        }

        int id;
        while (true) {
            id = leerEntero("ID: ");
            if (id <= 0) System.out.println("El ID debe ser positivo.");
            else if (parque.existeId(id)) System.out.println("Ya existe un animal con ese ID.");
            else break;
        }
        String nombre = leerTextoNoVacio("Nombre: ");
        int edad = leerEnteroEntre("Edad (años): ", 0, 200);
        double peso = leerDoubleMayorCero("Peso (kg): ");
        int energia = leerEnteroEntre("Energía (0-100): ", 0, 100);
        String habitat = leerTextoNoVacio("Hábitat: ");

        double num = 0;
        String txt = "";
        if (t <= 9)       num = leerDoubleMayorCero("Envergadura de alas (m): ");
        else if (t <= 22) txt = leerTextoNoVacio("Tipo de pelaje: ");
        else if (t <= 25) num = leerDoubleMayorCero("Temperatura corporal (°C): ");
        else if (t == 26) txt = leerTextoNoVacio("Tipo de agua (dulce/salada): ");
        else              txt = leerTextoNoVacio("Tipo de simetría: ");

        Animal a = switch (t) {
            case 1  -> new Pato(id, nombre, edad, peso, energia, habitat, num);
            case 2  -> new Aguila(id, nombre, edad, peso, energia, habitat, num);
            case 3  -> new Pinguino(id, nombre, edad, peso, energia, habitat, num);
            case 4  -> new Ganso(id, nombre, edad, peso, energia, habitat, num);
            case 5  -> new Cisne(id, nombre, edad, peso, energia, habitat, num);
            case 6  -> new Avestruz(id, nombre, edad, peso, energia, habitat, num);
            case 7  -> new Flamenco(id, nombre, edad, peso, energia, habitat, num);
            case 8  -> new Pelicano(id, nombre, edad, peso, energia, habitat, num);
            case 9  -> new Loro(id, nombre, edad, peso, energia, habitat, num);
            case 10 -> new Delfin(id, nombre, edad, peso, energia, habitat, txt);
            case 11 -> new Foca(id, nombre, edad, peso, energia, habitat, txt);
            case 12 -> new Elefante(id, nombre, edad, peso, energia, habitat, txt);
            case 13 -> new Murcielago(id, nombre, edad, peso, energia, habitat, txt);
            case 14 -> new Hipopotamo(id, nombre, edad, peso, energia, habitat, txt);
            case 15 -> new Perro(id, nombre, edad, peso, energia, habitat, txt);
            case 16 -> new Orca(id, nombre, edad, peso, energia, habitat, txt);
            case 17 -> new Mono(id, nombre, edad, peso, energia, habitat, txt);
            case 18 -> new Jaguar(id, nombre, edad, peso, energia, habitat, txt);
            case 19 -> new Guepardo(id, nombre, edad, peso, energia, habitat, txt);
            case 20 -> new Koala(id, nombre, edad, peso, energia, habitat, txt);
            case 21 -> new Nutria(id, nombre, edad, peso, energia, habitat, txt);
            case 22 -> new Oso(id, nombre, edad, peso, energia, habitat, txt);
            case 23 -> new TortugaTerrestre(id, nombre, edad, peso, energia, habitat, num);
            case 24 -> new Cocodrilo(id, nombre, edad, peso, energia, habitat, num);
            case 25 -> new Iguana(id, nombre, edad, peso, energia, habitat, num);
            case 26 -> new Tiburon(id, nombre, edad, peso, energia, habitat, txt);
            default -> new Pulpo(id, nombre, edad, peso, energia, habitat, txt);
        };

        parque.registrar(a);
        System.out.println("Animal registrado correctamente:");
        a.mostrarInformacion();
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = entrada.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número entero.");
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = entrada.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(linea);
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número válido.");
            }
        }
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return entrada.nextLine().trim();
    }

    private static int leerEnteroEntre(String msg, int min, int max) {
        while (true) {
            int n = leerEntero(msg);
            if (n >= min && n <= max) return n;
            System.out.println("Debe estar entre " + min + " y " + max + ".");
        }
    }

    private static double leerDoubleMayorCero(String msg) {
        while (true) {
            double d = leerDouble(msg);
            if (d > 0) return d;
            System.out.println("Debe ser mayor que cero.");
        }
    }

    private static String leerTextoNoVacio(String msg) {
        while (true) {
            String s = leerTexto(msg);
            if (!s.isEmpty()) return s;
            System.out.println("No puede estar vacío.");
        }
    }
}