package com.plataforma;

import com.plataforma.exception.CursoLlenoException;
import com.plataforma.model.Curso;
import com.plataforma.model.Estudiante;
import com.plataforma.service.CursoService;
import com.plataforma.service.InscripcionService;

public class Main {
    public static void main(String[] args) {
        CursoService cursoService = new CursoService();
        InscripcionService inscripcionService = new InscripcionService();

        //Crear cursos
        Curso javaBasico = new Curso("C001", "Java Básico", 2);
        Curso pythonIntermedio = new Curso("C002", "Python Intermedio", 4);

        cursoService.agregarCurso(javaBasico);
        cursoService.agregarCurso(pythonIntermedio);

        // crear estudiantes
        Estudiante estudiante1 = new Estudiante("E001", "Ana Pérez", "ana@gmail.com");
        Estudiante estudiante2 = new Estudiante("E002", "Luis Gómez", "luis@devsenior.com");
        Estudiante estudiante3 = new Estudiante("E003", "Marta Ruiz", "marta@dev.com");

        // Lista para guardar mensajes de excepciones
        java.util.List<String> errores = new java.util.ArrayList<>();
        //inscripciones con manejo de excepciones
        try {
            inscripcionService.inscribirEstudiante(javaBasico, estudiante1);
            inscripcionService.inscribirEstudiante(javaBasico, estudiante2);
            inscripcionService.inscribirEstudiante(pythonIntermedio, estudiante3);
            inscripcionService.inscribirEstudiante(javaBasico, estudiante3); // Debería fallar por cupo lleno
        } catch (CursoLlenoException e) {
            String msg = "Error de inscripción: " + e.getMessage();
            System.err.println(msg);
            errores.add(msg);
        }

        java.util.Scanner scanner = new java.util.Scanner(System.in);
        boolean salir = false;
        while (!salir) {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Agregar nuevo estudiante a un curso");
            System.out.println("2. Mostrar cursos y estudiantes inscritos");
            System.out.println("3. Mostrar historial de excepciones");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            int opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.println("Cursos disponibles:");
                    for (Curso curso : cursoService.listarCursos()) {
                        System.out.println(curso.getCodigo() + ": " + curso.getNombre());
                    }
                    System.out.print("Ingrese el código del curso: ");
                    String codigoCurso = scanner.nextLine();
                    Curso cursoSeleccionado = null;
                    for (Curso curso : cursoService.listarCursos()) {
                        if (curso.getCodigo().equalsIgnoreCase(codigoCurso)) {
                            cursoSeleccionado = curso;
                            break;
                        }
                    }
                    if (cursoSeleccionado == null) {
                        System.out.println("Curso no encontrado.");
                        break;
                    }
                    System.out.print("Ingrese el ID del estudiante: ");
                    String idEst = scanner.nextLine();
                    System.out.print("Ingrese el nombre del estudiante: ");
                    String nombreEst = scanner.nextLine();
                    System.out.print("Ingrese el email del estudiante: ");
                    String emailEst = scanner.nextLine();
                    Estudiante nuevoEstudiante = new Estudiante(idEst, nombreEst, emailEst);
                    try {
                        inscripcionService.inscribirEstudiante(cursoSeleccionado, nuevoEstudiante);
                        System.out.println("Estudiante inscrito exitosamente.");
                    } catch (CursoLlenoException e) {
                        String msg = "Error de inscripción: " + e.getMessage();
                        System.err.println(msg);
                        errores.add(msg);
                    }
                    break;
                case 2:
                    System.out.println("--- Cursos Disponibles ---");
                    for(Curso curso : cursoService.listarCursos()) {
                        System.out.println(curso);
                        System.out.println("Estudiantes Inscritos:");
                        for(Estudiante est : curso.getEstudiantesInscritos()) {
                            System.out.println(" - " + est);
                        }
                    }
                    break;
                case 3:
                    System.out.println("--- Historial de excepciones ---");
                    if (errores.isEmpty()) {
                        System.out.println("No se han registrado excepciones.");
                    } else {
                        for (String error : errores) {
                            System.out.println(error);
                        }
                    }
                    break;
                case 4:
                    salir = true;
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }
        }
        scanner.close();
    }
}