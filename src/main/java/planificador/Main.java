package planificador;

import java.util.Scanner;

public class Main {
    static StringBuilder estudiante = new StringBuilder();
    static Scanner sc = new Scanner(System.in);
    static StringBuilder notas = new StringBuilder();
    static boolean var;
    static float sumaNotas;
    static final int cantidadNotas = 3;
    static float promedioNotas;
    static String estado;

    public static void main(String[] args) {
        var = true;
        do {
            System.out.println(" ------- Sistema de Registro de Estudiantes ------- \n" +
                    "Intrucciones: \n"
                    + "         Elija la opcion que desee. Al lado \n"
                    + "         de cada opcion encontrara un numero \n"
                    + "         que representara la accion que desea \n " +
                    "         ejecutar, escribalo en la consola y \n" +
                    "         luego presione la tecla enter\n\n\n" +
                    "Opciones: \n"
                    + "         (1) Registrar datos de un estudiante \n"
                    + "         (2) Mostrar datos del estudiante actual \n"
                    + "         (3) Calcular promedio de notas \n " +
                    "         (4) Mostrar resumen completo del estudiante \n"
                    + "         (5) Limpiar datos del estudiante actual \n"
                    + "         (0) Salir \n ");

            System.out.print("Escriba una opcion: ");

            switch (sc.nextLine()) {
                case "1":
                    validarEstudiante();
                    break;
                case "2":
                    mostrarDatos();
                    break;
                case "3":
                    System.out.println(promedioNotas);
                    break;
                case "4":
                    mostrarDatosResumen();
                    break;
                case "5":
                    limpiarRegistro();
                    break;
                case "0":
                    var = false;
                    break;
                default:
                    System.out.println("Opcion no valida");
            }

        } while (var);


        sc.close();
    }





    public static void mostrarDatos(){
        System.out.println(estudiante.toString());
        System.out.println(notas.toString());
    }


    public static void mostrarDatosResumen(){
        if(!estudiante.isEmpty() && !notas.isEmpty()){
            System.out.println(" ------- Resumen Del Estudiante ------- \n" +
                    "     Nombre: "+ estudiante.toString() + "\n" +
                    "     Notas: \n"+ notas.toString() + "\n" +
                    "     Promedio: " + promedioNotas +"\n" +
                    "     Estado: " + estado);

        }else{
            System.out.println("No hay informacion del estudiante");
        }
    }

    public static void validarEstudiante(){

        if(!estudiante.isEmpty() || !notas.isEmpty()){
            System.out.println("¿Desea reemplazar la informacion?, escriba 's' para si y 'n' para no");

            String var = sc.nextLine();
            if(var.equals("s")){
                estudiante.setLength(0);
                notas.setLength(0);
                promedioNotas = 0;
                sumaNotas = 0;
                registrarEstudiante();
            }


        }else{
            registrarEstudiante();
        }
    }
    public static void registrarEstudiante() {

        System.out.print("         Escriba el nombre del estudiante: ");

        String nombre = sc.nextLine();

        if(validacion("1", nombre,0.0f )){
            estudiante.append(nombre);
            System.out.println("         Ahora escriba sus notas: ");
            registrarNotas(cantidadNotas, 1);

        }else{
            System.out.println("         Formato invalido del nombre del estudiante ");
            System.out.println("         Ten en cuenta que no debes de enviar un \n" +
                               "         nombre en blanco o vacio");
            registrarEstudiante();
        }
    }

    private static void registrarNotas(int notasFaltantes, int actual) {

        if(notasFaltantes == 0 ){
            System.out.println("         Notas registradas con exito");
            promedioNotas = sumaNotas/cantidadNotas;
            if(promedioNotas < 60){
                estado="reprobado";
            }else{
                estado="aprobado";
            }


        } else {
            try{
                System.out.println("         Nota: Al momento de ingresar la nota hagalo \n" +
                        "con coma ',' no con punto ´.´ y sin letras");
                System.out.println("         Ingrese la nota numero "+ actual + ": ");

                //Podria saltar una excepcion
                float varNota = sc.nextFloat();
                sc.nextLine();

                if(validacion("2", "NO", varNota)){

                    notas.append("Nota "+actual + " = "+ varNota + "\n" );

                    sumaNotas +=  varNota;

                    registrarNotas(--notasFaltantes, ++actual);

                }else{

                    System.out.println("Nota no aceptada, tiene que estar emtre 0,0 y 100,0\n " + "Ingresala de nuevo");

                    registrarNotas(notasFaltantes, actual);

                }

            }catch (Exception e){
                System.out.println("         Error al registrar notas: " + e.getMessage());
                System.out.println("         Has ingresado la nota con un formato incorrecto, \n" +
                        "         recuerda, solo escribe la nota sin letras y con punto ");
                sc.nextLine();
                registrarNotas(notasFaltantes, actual);
            }

        }

    }

    public static void limpiarRegistro(){
        estudiante.setLength(0);
        estudiante.append("No hay un estudiante registrado");
        notas.setLength(0);
        notas.append("No hay notas registradas");
    }

    public static boolean validacion(String caso, String aValidar, float valorAValidar){

        return switch (caso) {
            case "1" -> !aValidar.isEmpty() && !aValidar.isBlank();
            case "2" -> valorAValidar >= 0 && valorAValidar <= 100;
            default -> {
                System.out.println("Opcion no valido");
                yield false;
            }
        };
    }



}


