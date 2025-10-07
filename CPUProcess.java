public class CPUProcess extends Process {
    private int complexity;
    
    /**
     * Constructor de CPUProcess
     * @param pid Identificador del proceso
     * @param name Nombre del proceso
     * @param complexity Nivel de complejidad (1-10)
     */
    public CPUProcess(int pid, String name, int complexity) {
        super(pid, name);
        this.complexity = complexity;
    }
    
    public int getComplexity() {
        return complexity;
    }
    
    public void setComplexity(int complexity) {
        this.complexity = complexity;
    }
    
    /**
     * Override de execute()
     * Simula un proceso intensivo de CPU
     * @return String con información de la ejecución
     */
    @Override
    public String execute() {
        StringBuilder result = new StringBuilder();
        
        long startTime = System.currentTimeMillis();
        double calc = 0;
        for (int i = 0; i < complexity * 100000; i++) {
            calc += Math.sqrt(i) * Math.sin(i);
        }
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;
        
        result.append("[CPU] Ejecutando proceso intensivo de CPU...\n");
        result.append("      Complejidad: ").append(complexity).append("/10\n");
        result.append("      Tiempo de CPU: ").append(duration).append("ms\n");
        result.append("      Estado: Completado");
        
        return result.toString();
    }
    
    @Override
    public String toString() {
        return super.toString() + " | Tipo: CPU | Complejidad: " + complexity;
    }
}