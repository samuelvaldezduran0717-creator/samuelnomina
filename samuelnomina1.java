import java.util.Scanner;

public class samuelnomina1 {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            int opcion;
            int cantidad = 10;
            
                       System.out.println("==============================================================");
            System.out.println("                    NOMINA DE SAMUEL");
            System.out.println("Curso: 5toE");
            System.out.println("No. 32");
            System.out.println("Profesor: Jose Sierra");
            System.out.println("==============================================================");
            System.out.println("============= NOMINA FEBRERO 2026 RD$ =============");
            
            System.out.print("¿Cuantos empleados desea registrar? (0 = usar 10): ");
            int temp = sc.nextInt();
            if (temp > 0) cantidad = temp;
            
            String[][] emp = new String[cantidad][5];
            double[] salario = new double[cantidad];
            double[] prestamo = new double[cantidad];
            
            do {
                
                System.out.println("\n1. Crear Nomina");
                System.out.println("2. Modificar Registro");
                System.out.println("3. Mostrar Nomina");
                System.out.println("4. Salir");
                System.out.print("Opcion: ");
                opcion = sc.nextInt();
                
                switch (opcion) {
                    
                    case 1 -> {
                        for (int i = 0; i < cantidad; i++) {
                            
                            System.out.println("\nEmpleado #" + (i + 1));
                            
                            System.out.print("Nombre: ");
                            emp[i][1] = sc.next();
                            
                            System.out.print("Apellido: ");
                            emp[i][2] = sc.next();
                            
                            System.out.print("Departamento: ");
                            emp[i][3] = sc.next();
                            
                            System.out.print("Año ingreso: ");
                            emp[i][4] = sc.next();
                            
                            System.out.print("Salario mensual RD$: ");
                            salario[i] = sc.nextDouble();
                            
                            System.out.print("Prestamo (0 si no tiene): ");
                            prestamo[i] = sc.nextDouble();
                            
                            emp[i][0] = (i + 1) + ""
                                    + emp[i][1].charAt(0)
                                    + emp[i][2].charAt(0)
                                    + emp[i][4];
                        }
                    }
                    
                    case 2 -> {
                        System.out.print("Numero empleado a modificar: ");
                        int pos = sc.nextInt() - 1;
                        
                        if (pos >= 0 && pos < cantidad) {
                            
                            System.out.print("Nuevo salario mensual: ");
                            salario[pos] = sc.nextDouble();
                            
                            System.out.print("Nuevo prestamo: ");
                            prestamo[pos] = sc.nextDouble();
                            
                        } else {
                            System.out.println("Empleado no existe.");
                        }
                    }
                    
                    case 3 -> {
                        
                        burbuja(emp, salario, prestamo, cantidad);
                        
                        System.out.println("\n================ NOMINA FEBRERO 2026 RD$ ================");
                        
                        String linea = "-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------";
                        System.out.println(linea);
                        
                        System.out.printf("| %-8s | %-10s | %-10s | %-12s | %10s | %10s | %10s | %10s | %10s | %10s | %10s | %12s | %12s |\n",
                                "Codigo", "Nombre", "Apellido", "Departamento",
                                "Salario", "Prestamo", "ISR",
                                "AFP Emp", "AFP Empr",
                                "SFS Emp", "SFS Empr",
                                "Tot Desc", "Neto");
                        
                        System.out.println(linea);
                        
                        for (int i = 0; i < cantidad; i++) {
                            
                            double afpEmp = salario[i] * 0.0287;
                            double afpEmpr = salario[i] * 0.0710;
                            
                            double sfsEmp = salario[i] * 0.0304;
                            double sfsEmpr = salario[i] * 0.0709;
                            
                            double baseISR = (salario[i] - afpEmp - sfsEmp) * 12;
                            double isr = 0;
                            
                            if (baseISR > 416220 && baseISR <= 624329)
                                isr = ((baseISR - 416220) * 0.15) / 12;
                            else if (baseISR > 624329 && baseISR <= 867123)
                                isr = (31216 + (baseISR - 624329) * 0.20) / 12;
                            else if (baseISR > 867123)
                                isr = (79776 + (baseISR - 867123) * 0.25) / 12;
                            
                            double totalDesc = afpEmp + sfsEmp + isr + prestamo[i];
                            double neto = salario[i] - totalDesc;
                            
                            System.out.printf("| %-8s | %-10s | %-10s | %-12s | %10.2f | %10.2f | %10.2f | %10.2f | %10.2f | %10.2f | %10.2f | %12.2f | %12.2f |\n",
                                    emp[i][0],
                                    emp[i][1],
                                    emp[i][2],
                                    emp[i][3],
                                    salario[i],
                                    prestamo[i],
                                    isr,
                                    afpEmp,
                                    afpEmpr,
                                    sfsEmp,
                                    sfsEmpr,
                                    totalDesc,
                                    neto);
                        }
                        
                        System.out.println(linea);
                    }
                    
                    case 4 -> System.out.println("Saliendo...");
                    
                    default -> System.out.println("Opcion invalida.");
                }
                
            } while (opcion != 4);
        }
    }

    public static void burbuja(String[][] emp, double[] salario, double[] prestamo, int cantidad) {

        for (int i = 0; i < cantidad - 1; i++) {
            for (int j = 0; j < cantidad - 1 - i; j++) {

                if (salario[j] > salario[j + 1]) {

                    double tempSal = salario[j];
                    salario[j] = salario[j + 1];
                    salario[j + 1] = tempSal;

                    double tempPre = prestamo[j];
                    prestamo[j] = prestamo[j + 1];
                    prestamo[j + 1] = tempPre;

                    String[] tempEmp = emp[j];
                    emp[j] = emp[j + 1];
                    emp[j + 1] = tempEmp;
                }
            }
        }
    }
}
