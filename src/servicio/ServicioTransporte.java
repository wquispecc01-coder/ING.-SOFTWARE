// src/servicio/ServicioTransporte.java
package servicio;

import modelo.Ruta;
import modelo.PrediccionView;
import modelo.Alerta;
import modelo.Reporte;
import modelo.dao.RutaDAO;
import modelo.dao.PrediccionDAO;
import modelo.dao.AlertaDAO;
import modelo.dao.ReporteDAO;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class ServicioTransporte {
    
    private final RutaDAO rutaDAO;
    private final PrediccionDAO prediccionDAO;
    private final AlertaDAO alertaDAO;
    private final ReporteDAO reporteDAO;
    private final Random random;

    public ServicioTransporte(RutaDAO rutaDAO, PrediccionDAO prediccionDAO, 
                             AlertaDAO alertaDAO, ReporteDAO reporteDAO) {
        this.rutaDAO = rutaDAO;
        this.prediccionDAO = prediccionDAO;
        this.alertaDAO = alertaDAO;
        this.reporteDAO = reporteDAO;
        this.random = new Random();
        
        // Inicializar datos de prueba si es necesario
        inicializarDatosPrueba();
    }

    private void inicializarDatosPrueba() {
        try {
            // Verificar si hay rutas, si no, crear algunas de prueba
            List<Ruta> rutas = rutaDAO.listar();
            if (rutas.isEmpty()) {
                System.out.println("⚠️ No hay rutas en la BD, usando datos de prueba...");
            }
        } catch (Exception e) {
            System.err.println("⚠️ Error verificando datos: " + e.getMessage());
        }
    }

    // --- Rutas ---
    public List<Ruta> obtenerRutas() {
        try {
            return rutaDAO.listar();
        } catch (Exception e) {
            System.err.println("❌ Error obteniendo rutas: " + e.getMessage());
            // Retornar lista vacía en lugar de lanzar excepción
            return new ArrayList<>();
        }
    }

    public Optional<Ruta> obtenerRutaPorId(int id) {
        try {
            return rutaDAO.buscarPorId(id);
        } catch (Exception e) {
            System.err.println("❌ Error obteniendo ruta por ID: " + e.getMessage());
            return Optional.empty();
        }
    }

    // --- Predicciones ---
    public Optional<PrediccionView> obtenerUltimaPrediccion(int idRuta) {
        try {
            return prediccionDAO.ultimaPorRuta(idRuta);
        } catch (Exception e) {
            System.err.println("❌ Error obteniendo predicción: " + e.getMessage());
            return Optional.empty();
        }
    }

    // --- Crear ruta con predicción simulada ---
    public int crearRutaConPrediccionSimulada(String codigo, String nombre, String descripcion,
                                            Integer tiempoEstimadoMin, Integer capacidad) {
        try {
            // 1) insertar ruta
            int idRuta = rutaDAO.insertar(codigo, nombre, descripcion, tiempoEstimadoMin, capacidad);
            
            // 2) generar simulación:
            int eta = aleatorioEnRango(14, 28); // 14-28 min
            int precision = aleatorioEnRango(85, 96); // 85-96 %
            int buses = aleatorioEnRango(1, 3); // 1-3 buses
            
            // 3) insertar predicción
            prediccionDAO.insertar(idRuta, eta, precision, buses);
            
            return idRuta;
        } catch (Exception e) {
            System.err.println("❌ Error creando ruta con predicción: " + e.getMessage());
            // Retornar un ID simulado para que la aplicación continúe
            return -1;
        }
    }

    private int aleatorioEnRango(int minIncl, int maxIncl) {
        return ThreadLocalRandom.current().nextInt(minIncl, maxIncl + 1);
    }

    public void eliminarRuta(int idRuta) {
        try {
            rutaDAO.eliminar(idRuta);
        } catch (Exception e) {
            System.err.println("❌ Error eliminando ruta: " + e.getMessage());
            throw new RuntimeException("No se pudo eliminar la ruta: " + e.getMessage());
        }
    }

    // --- Gestión de Alertas ---
    public List<Alerta> obtenerAlertasActivas() {
        try {
            return alertaDAO.obtenerActivas();
        } catch (Exception e) {
            System.err.println("❌ Error obteniendo alertas activas: " + e.getMessage());
            // Retornar lista vacía en lugar de lanzar excepción
            return new ArrayList<>();
        }
    }

    public List<Alerta> obtenerTodasLasAlertas() {
        try {
            return alertaDAO.obtenerTodas();
        } catch (Exception e) {
            System.err.println("❌ Error obteniendo todas las alertas: " + e.getMessage());
            // Retornar lista vacía en lugar de lanzar excepción
            return new ArrayList<>();
        }
    }

    public void crearAlerta(String tipo, String mensaje, String rutaAfectada, int prioridad) {
        try {
            Alerta alerta = new Alerta(0, tipo, mensaje, rutaAfectada, 
                                     LocalDateTime.now(), true, prioridad);
            alertaDAO.insertar(alerta);
        } catch (Exception e) {
            System.err.println("❌ Error creando alerta: " + e.getMessage());
            throw new RuntimeException("No se pudo crear la alerta: " + e.getMessage());
        }
    }

    public void desactivarAlerta(int idAlerta) {
        try {
            alertaDAO.marcarComoInactiva(idAlerta);
        } catch (Exception e) {
            System.err.println("❌ Error desactivando alerta: " + e.getMessage());
            throw new RuntimeException("No se pudo desactivar la alerta: " + e.getMessage());
        }
    }

    public void eliminarAlerta(int idAlerta) {
        try {
            alertaDAO.eliminar(idAlerta);
        } catch (Exception e) {
            System.err.println("❌ Error eliminando alerta: " + e.getMessage());
            throw new RuntimeException("No se pudo eliminar la alerta: " + e.getMessage());
        }
    }

    // Simulación de generación automática de alertas
    public void simularAlertaTrafico() {
        try {
            String[] rutas = {"Los Olivos → UCV", "Comas → UCV", "Independencia → UCV"};
            String[] mensajes = {
                "Tráfico pesado en Av. Universitaria",
                "Accidente vehicular reportado",
                "Lluvia intensa afectando transitabilidad",
                "Manifestación en ruta principal",
                "Trabajos viales en progreso"
            };
            
            String ruta = rutas[random.nextInt(rutas.length)];
            String mensaje = mensajes[random.nextInt(mensajes.length)];
            int prioridad = random.nextInt(3) + 3; // Prioridad 3-5
            
            crearAlerta("TRAFICO", mensaje, ruta, prioridad);
        } catch (Exception e) {
            System.err.println("❌ Error simulando alerta: " + e.getMessage());
        }
    }

    // --- Gestión de Reportes ---
    public List<Reporte> obtenerTodosLosReportes() {
        try {
            return reporteDAO.obtenerTodos();
        } catch (Exception e) {
            System.err.println("❌ Error obteniendo reportes: " + e.getMessage());
            // Retornar lista vacía en lugar de lanzar excepción
            return new ArrayList<>();
        }
    }

    public List<Reporte> obtenerReportesPorTipo(String tipo) {
        try {
            return reporteDAO.obtenerPorTipo(tipo);
        } catch (Exception e) {
            System.err.println("❌ Error obteniendo reportes por tipo: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public void generarReporteUsoRutas() {
        try {
            String titulo = "Reporte de Uso de Rutas - " + LocalDate.now();
            String contenido = generarContenidoReporteUso();
            String metricas = "Rutas activas: 8 | Viajes hoy: 1,247 | Ocupación promedio: 78%";
            
            Reporte reporte = new Reporte(0, "USO_RUTAS", LocalDate.now(), titulo, contenido, metricas);
            reporteDAO.insertar(reporte);
        } catch (Exception e) {
            System.err.println("❌ Error generando reporte de uso: " + e.getMessage());
            throw new RuntimeException("No se pudo generar el reporte: " + e.getMessage());
        }
    }

    public void generarReporteDemanda() {
        try {
            String titulo = "Reporte de Demanda - " + LocalDate.now();
            String contenido = generarContenidoReporteDemanda();
            String metricas = "Pico demanda: 7:30-8:30 AM | Estudiantes transportados: 892";
            
            Reporte reporte = new Reporte(0, "DEMANDA", LocalDate.now(), titulo, contenido, metricas);
            reporteDAO.insertar(reporte);
        } catch (Exception e) {
            System.err.println("❌ Error generando reporte de demanda: " + e.getMessage());
            throw new RuntimeException("No se pudo generar el reporte: " + e.getMessage());
        }
    }

    public void generarReportePuntualidad() {
        try {
            String titulo = "Reporte de Puntualidad - " + LocalDate.now();
            String contenido = generarContenidoReportePuntualidad();
            String metricas = "Puntualidad general: 92% | Retrasos hoy: 14 | Tiempo promedio retraso: 8 min";
            
            Reporte reporte = new Reporte(0, "PUNTUALIDAD", LocalDate.now(), titulo, contenido, metricas);
            reporteDAO.insertar(reporte);
        } catch (Exception e) {
            System.err.println("❌ Error generando reporte de puntualidad: " + e.getMessage());
            throw new RuntimeException("No se pudo generar el reporte: " + e.getMessage());
        }
    }

    private String generarContenidoReporteUso() {
        return """
               ANÁLISIS DE USO DE RUTAS
               ========================
               
               Ruta más utilizada: Los Olivos → UCV (287 viajes)
               Ruta menos utilizada: Carabayllo → UCV (89 viajes)
               
               Distribución por horario:
               - Mañana (6:00-10:00): 45%
               - Tarde (10:00-14:00): 25%
               - Noche (14:00-18:00): 30%
               
               Recomendaciones:
               • Incrementar frecuencia en ruta Los Olivos
               • Optimizar horarios en ruta Carabayllo
               """;
    }

    private String generarContenidoReporteDemanda() {
        return """
               ANÁLISIS DE DEMANDA
               ===================
               
               Tendencia semanal:
               - Lunes: Alta demanda (95%)
               - Viernes: Baja demanda (65%)
               
               Factores climáticos:
               - Lluvia: Incremento del 15% en uso
               - Día soleado: Demanda normal
               
               Predicciones:
               • Próxima semana: Demanda estable
               • Mes próximo: Incremento del 8% por inicio de ciclo
               """;
    }

    private String generarContenidoReportePuntualidad() {
        return """
               REPORTE DE PUNTUALIDAD
               ======================
               
               Porcentaje de puntualidad por ruta:
               - Los Olivos → UCV: 94%
               - Comas → UCV: 91%
               - Independencia → UCV: 89%
               
               Principales causas de retraso:
               • Tráfico: 67%
               • Clima: 18%
               • Mantenimiento: 10%
               • Otros: 5%
               
               Mejoras implementadas:
               ✓ Optimización de rutas con ML
               ✓ Sistema de alertas tempranas
               """;
    }

    // Método auxiliar para contar alertas por tipo
    public long contarAlertasPorTipo(List<Alerta> alertas, String tipo) {
        try {
            return alertas.stream().filter(a -> a.getTipo().equals(tipo)).count();
        } catch (Exception e) {
            System.err.println("❌ Error contando alertas por tipo: " + e.getMessage());
            return 0;
        }
    }
}