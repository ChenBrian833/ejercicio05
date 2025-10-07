
public class BatchProcess extends Process {
    private int jobCount;
    
    /**
     * Constructor de BatchProcess
     * @param pid Identificador del proceso
     * @param name Nombre del proceso
     * @param jobCount Cantidad de trabajos a procesar
     */
    public BatchProcess(int pid, String name, int jobCount) {
        super(pid, name);
        this.jobCount = jobCount;
    }
    
    public int getJobCount() {
        return jobCount;
    }
    
    public void setJobCount(int jobCount) {
        this.jobCount = jobCount;
    }
    
    /**
     * Override de execute()
     * Simula procesamiento de múltiples trabajos en lote
     * @return String con información de la ejecución
     */
    @Override
    public String execute() {
        StringBuilder result = new StringBuilder();
        
        result.append("[BATCH] Iniciando procesamiento por lotes...\n");
        result.append("        Total de trabajos: ").append(jobCount).append("\n");
        
        for (int i = 1; i <= jobCount; i++) {
            result.append("        Procesando trabajo ").append(i).append("/").append(jobCount).append("...\n");
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                result.append("        Procesamiento interrumpido\n");
            }
        }
        
        result.append("        Estado: Todos los trabajos completados");
        
        return result.toString();
    }
    
    @Override
    public String toString() {
        return super.toString() + " | Tipo: Batch | Trabajos: " + jobCount;
    }
}