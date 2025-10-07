import java.util.List;
import java.util.Scanner;


public class ProcessController {
    private ProcessScheduler scheduler;
    private ProcessView view;
    private Scanner scanner;
    
    /**
     * Constructor del controlador
     */
    public ProcessController() {
        this.scheduler = new ProcessScheduler();
        this.view = new ProcessView();
        this.scanner = new Scanner(System.in);
    }
    
    /**
     * Inicia el sistema
     */
    public void start() {
        int option = 0;
        
        do {
            System.out.print(view.showMenu());
            
            try {
                option = scanner.nextInt();
                scanner.nextLine(); // Limpia buffer después de leer número
            } catch (Exception e) {
                System.out.println("\n❌ Entrada inválida. Por favor ingrese un número.");
                scanner.nextLine(); // Limpia buffer en caso de error
                continue;
            }
            
            switch(option) {
                case 1:
                    createProcess();
                    break;
                case 2:
                    listProcesses();
                    break;
                case 3:
                    executeByPID();
                    break;
                case 4:
                    executeAll();
                    break;
                case 5:
                    removeProcess();
                    break;
                case 6:
                    System.out.println("\n¡Gracias por usar el simulador!");
                    System.out.println("Sistema finalizado.\n");
                    break;
                default:
                    System.out.println("\n❌ Opción inválida. Intente nuevamente.");
            }
        } while(option != 6);
    }
    
    /**
     * Crea un nuevo proceso según el tipo seleccionado
     */
    private void createProcess() {
        System.out.print(view.showCreateMenu());
        int type = scanner.nextInt();
        
        System.out.print(view.readPIDPrompt());
        int pid = scanner.nextInt();
        
        if (scheduler.getProcessByPid(pid) != null) {
            System.out.println("\n❌ Error: Ya existe un proceso con ese PID.");
            return;
        }
        
        scanner.nextLine(); // Limpia buffer
        System.out.print(view.readNamePrompt());
        String name = scanner.nextLine();
        
        Process newProcess = null;
        
        switch(type) {
            case 1: // CPU Process
                System.out.print(view.readComplexityPrompt());
                int complexity = scanner.nextInt();
                newProcess = new CPUProcess(pid, name, complexity);
                break;
            case 2: // I/O Process
                System.out.print(view.readDevicePrompt());
                String device = scanner.nextLine();
                newProcess = new IOProcess(pid, name, device);
                break;
            case 3: // Daemon Process
                System.out.print(view.readServicePrompt());
                String service = scanner.nextLine();
                newProcess = new DaemonProcess(pid, name, service);
                break;
            case 4: // Batch Process
                System.out.print(view.readJobCountPrompt());
                int jobCount = scanner.nextInt();
                newProcess = new BatchProcess(pid, name, jobCount);
                break;
            default:
                System.out.println("\n❌ Tipo de proceso inválido.");
                return;
        }
        
        scheduler.addProcess(newProcess);
        System.out.println("\n✓ Proceso creado exitosamente!");
        System.out.println("Detalles: " + newProcess.toString());
    }
    
    /**
     * Lista todos los procesos registrados
     */
    private void listProcesses() {
        System.out.println(view.showProcessList(scheduler.getAllProcesses()));
    }
    
    /**
     * Ejecuta un proceso específico por PID
     */
    private void executeByPID() {
        System.out.print(view.readPIDPrompt());
        int pid = scanner.nextInt();
        
        Process p = scheduler.getProcessByPid(pid);
        
        if (p == null) {
            System.out.println("\n❌ No existe un proceso con PID " + pid);
            return;
        }
        
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("Ejecutando: " + p.toString());
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        
        String result = scheduler.executeProcess(pid);
        System.out.println(result);
        
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
    }
    
    /**
     * Ejecuta todos los procesos del sistema
     */
    private void executeAll() {
        if (scheduler.getAllProcesses().isEmpty()) {
            System.out.println("\n⚠ No hay procesos para ejecutar.");
            return;
        }
        
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║   EJECUTANDO TODOS LOS PROCESOS           ║");
        System.out.println("╚════════════════════════════════════════════╝\n");
        
        List<String> results = scheduler.executeAll();
        for (String result : results) {
            System.out.println(result);
            System.out.println();
        }
        
        System.out.println("✓ Todos los procesos han sido ejecutados.\n");
    }
    
    /**
     * Elimina un proceso del sistema
     */
    private void removeProcess() {
        System.out.print(view.readPIDPrompt());
        int pid = scanner.nextInt();
        
        if (scheduler.removeProcess(pid)) {
            System.out.println("\n✓ Proceso con PID " + pid + " eliminado exitosamente.");
        } else {
            System.out.println("\n❌ No existe un proceso con PID " + pid);
        }
    }
}