
public class IOProcess extends Process {
    private String device;
    
    /**
     * Constructor de IOProcess
     * @param pid Identificador del proceso
     * @param name Nombre del proceso
     * @param device Dispositivo de I/O
     */
    public IOProcess(int pid, String name, String device) {
        super(pid, name);
        this.device = device;
    }
    
    public String getDevice() {
        return device;
    }
    
    public void setDevice(String device) {
        this.device = device;
    }
    
    /**
     * Override de execute()
     * Simula un proceso de entrada/salida con bloqueo
     * @return String con información de la ejecución
     */
    @Override
    public String execute() {
        StringBuilder result = new StringBuilder();
        
        result.append("[I/O] Iniciando operación de entrada/salida...\n");
        result.append("      Dispositivo: ").append(device).append("\n");
        result.append("      Estado: Bloqueado - Esperando respuesta del dispositivo\n");
        
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            result.append("      Operación interrumpida\n");
        }
        
        result.append("      Estado: Desbloqueado - Datos recibidos\n");
        result.append("      Estado: Completado");
        
        return result.toString();
    }
    
    @Override
    public String toString() {
        return super.toString() + " | Tipo: I/O | Dispositivo: " + device;
    }
}