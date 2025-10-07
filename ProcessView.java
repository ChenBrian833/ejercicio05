import java.util.List;

public class ProcessView {
    
    /**
     * Constructor de la vista
     */
    public ProcessView() {
    }
    
    /**
     * Muestra el menú principal
     * @return String con el menú formateado
     */
    public String showMenu() {
        StringBuilder menu = new StringBuilder();
        menu.append("\n╔════════════════════════════════════════════╗\n");
        menu.append("║   SIMULADOR DE SISTEMA OPERATIVO          ║\n");
        menu.append("║   Planificador de Procesos                ║\n");
        menu.append("╚════════════════════════════════════════════╝\n");
        menu.append("1. Crear nuevo proceso\n");
        menu.append("2. Listar todos los procesos\n");
        menu.append("3. Ejecutar proceso específico (por PID)\n");
        menu.append("4. Ejecutar todos los procesos\n");
        menu.append("5. Eliminar proceso\n");
        menu.append("6. Salir\n");
        menu.append("\nSeleccione una opción: ");
        return menu.toString();
    }
    
    /**
     * Muestra el submenú para crear procesos
     * @return String con el submenú
     */
    public String showCreateMenu() {
        StringBuilder menu = new StringBuilder();
        menu.append("\n--- Crear Nuevo Proceso ---\n");
        menu.append("1. Proceso CPU (CPU-bound)\n");
        menu.append("2. Proceso I/O (I/O-bound)\n");
        menu.append("3. Proceso Daemon\n");
        menu.append("4. Proceso Batch\n");
        menu.append("Tipo de proceso: ");
        return menu.toString();
    }
    
    /**
     * Muestra un mensaje genérico
     * @param message Mensaje a retornar
     * @return El mensaje formateado
     */
    public String showMessage(String message) {
        return message;
    }
    
    /**
     * Formatea la lista de procesos
     * @param processes Lista de procesos a mostrar
     * @return String con la lista formateada
     */
    public String showProcessList(List<Process> processes) {
        if (processes.isEmpty()) {
            return "\n⚠ No hay procesos registrados en el sistema.";
        }
        
        StringBuilder output = new StringBuilder();
        output.append("\n╔════════════════════════════════════════════════════════════╗\n");
        output.append("║              PROCESOS REGISTRADOS                          ║\n");
        output.append("╚════════════════════════════════════════════════════════════╝\n");
        
        for (Process p : processes) {
            output.append("• ").append(p.toString()).append("\n");
        }
        
        output.append("\nTotal de procesos: ").append(processes.size());
        
        return output.toString();
    }
    
    /**
     * Mensaje para solicitar PID
     * @return Prompt de PID
     */
    public String readPIDPrompt() {
        return "Ingrese el PID: ";
    }
    
    /**
     * Mensaje para solicitar nombre
     * @return Prompt de nombre
     */
    public String readNamePrompt() {
        return "Ingrese el nombre del proceso: ";
    }
    
    /**
     * Mensaje para solicitar complejidad
     * @return Prompt de complejidad
     */
    public String readComplexityPrompt() {
        return "Ingrese complejidad (1-10): ";
    }
    
    /**
     * Mensaje para solicitar dispositivo
     * @return Prompt de dispositivo
     */
    public String readDevicePrompt() {
        return "Ingrese dispositivo (disco/red/teclado/etc): ";
    }
    
    /**
     * Mensaje para solicitar servicio
     * @return Prompt de servicio
     */
    public String readServicePrompt() {
        return "Ingrese servicio (logging/monitoring/etc): ";
    }
    
    /**
     * Mensaje para solicitar cantidad de trabajos
     * @return Prompt de job count
     */
    public String readJobCountPrompt() {
        return "Ingrese cantidad de trabajos: ";
    }
}