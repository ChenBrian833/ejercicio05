
public abstract class Process {
    private int pid;
    private String name;
    
    /**
     * Constructor de Process
     * @param pid Identificador único del proceso
     * @param name Nombre descriptivo del proceso
     */
    public Process(int pid, String name) {
        this.pid = pid;
        this.name = name;
    }
    
    // Getters y Setters
    public int getPid() {
        return pid;
    }
    
    public void setPid(int pid) {
        this.pid = pid;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    /**
     * Método abstracto execute()
     * Cada tipo de proceso implementará su propia versión
     * @return String con información de la ejecución
     */
    public abstract String execute();
    
    /**
     * Override de toString para representación personalizada
     */
    @Override
    public String toString() {
        return "PID: " + pid + " | Nombre: " + name;
    }
    
    /**
     * Override de equals para comparar procesos por PID
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof Process)) return false;
        Process other = (Process) obj;
        return this.pid == other.pid;
    }
}