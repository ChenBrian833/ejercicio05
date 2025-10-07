
public class DaemonProcess extends Process {
    private String service;
    
    /**
     * Constructor de DaemonProcess
     * @param pid Identificador del proceso
     * @param name Nombre del proceso
     * @param service Servicio que brinda
     */
    public DaemonProcess(int pid, String name, String service) {
        super(pid, name);
        this.service = service;
    }
    
    public String getService() {
        return service;
    }
    
    public void setService(String service) {
        this.service = service;
    }
    
    /**
     * Override de execute()
     * Simula la ejecución continua de un daemon
     * @return String con información de la ejecución
     */
    @Override
    public String execute() {
        StringBuilder result = new StringBuilder();
        
        result.append("[DAEMON] Ejecutando servicio en segundo plano...\n");
        result.append("         Servicio: ").append(service).append("\n");
        result.append("         Modo: Background (sin interacción con usuario)\n");
        result.append("         Realizando tareas del servicio...\n");
        
        try {
            Thread.sleep(800);
        } catch (InterruptedException e) {
            result.append("         Servicio interrumpido\n");
        }
        
        result.append("         Estado: Activo (corriendo en background)");
        
        return result.toString();
    }
    
    @Override
    public String toString() {
        return super.toString() + " | Tipo: Daemon | Servicio: " + service;
    }
}