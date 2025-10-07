import java.util.ArrayList;
import java.util.List;

public class ProcessScheduler {
    private List<Process> processes;
    
    /**
     * Constructor del planificador
     */
    public ProcessScheduler() {
        this.processes = new ArrayList<>();
    }
    
    /**
     * Agrega un proceso a la lista
     * Polimorfismo: acepta cualquier subtipo de Process
     * @param p Proceso a agregar
     */
    public void addProcess(Process p) {
        processes.add(p);
    }
    
    /**
     * Elimina un proceso por PID
     * @param pid Identificador a buscar
     * @return true si se eliminó, false si no existe
     */
    public boolean removeProcess(int pid) {
        for (int i = 0; i < processes.size(); i++) {
            if (processes.get(i).getPid() == pid) {
                processes.remove(i);
                return true;
            }
        }
        return false;
    }
    
    /**
     * Ejecuta un proceso específico por PID
     * Polimorfismo: llama a execute() sin conocer el tipo específico
     * @param pid Identificador del proceso a ejecutar
     * @return String con resultado de ejecución, null si no existe
     */
    public String executeProcess(int pid) {
        for (Process p : processes) {
            if (p.getPid() == pid) {
                return p.execute();
            }
        }
        return null;
    }
    
    /**
     * Ejecuta todos los procesos en la lista
     * Polimorfismo: cada proceso ejecuta su propia versión
     * @return Lista de Strings con resultados de cada ejecución
     */
    public List<String> executeAll() {
        List<String> results = new ArrayList<>();
        for (Process p : processes) {
            results.add(p.execute());
        }
        return results;
    }
    
    /**
     * Obtiene la lista completa de procesos
     * @return Lista de procesos
     */
    public List<Process> getAllProcesses() {
        return processes;
    }
    
    /**
     * Busca un proceso por PID
     * @param pid Identificador a buscar
     * @return El proceso si existe, null si no
     */
    public Process getProcessByPid(int pid) {
        for (Process p : processes) {
            if (p.getPid() == pid) {
                return p;
            }
        }
        return null;
    }
}