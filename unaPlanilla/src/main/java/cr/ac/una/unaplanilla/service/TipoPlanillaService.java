/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cr.ac.una.unaplanilla.service;

import cr.ac.una.unaplanilla.model.Empleado;
import cr.ac.una.unaplanilla.model.EmpleadoDto;
import cr.ac.una.unaplanilla.model.TipoPlanilla;
import cr.ac.una.unaplanilla.model.TiposPlanillaDto;
import cr.ac.una.unaplanilla.util.EntityManagerHelper;
import cr.ac.una.unaplanilla.util.Respuesta;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.NoResultException;
import jakarta.persistence.NonUniqueResultException;
import jakarta.persistence.TypedQuery;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Oscar
 */
public class TipoPlanillaService {
    private EntityManager em = EntityManagerHelper.getInstance().getManager();
    private EntityTransaction et;

    public Respuesta getPlanilla(Long id) {
        try {
            TypedQuery<TipoPlanilla> qryPlanilla = em.createNamedQuery("TipoPlanilla.findById", TipoPlanilla.class);
            qryPlanilla.setParameter("id", id);
            TipoPlanilla planilla = qryPlanilla.getSingleResult();
            TiposPlanillaDto planillaDto = new TiposPlanillaDto(planilla);
            
            for (Empleado empleado : planilla.getEmpleados()) {
                planillaDto.getEmpleados().add(new EmpleadoDto(empleado));
            }
            
            return new Respuesta(true, "", "", "TipoPlanilla", planillaDto);
        } catch (NoResultException ex) {
            return new Respuesta(false, "No existe una planilla con el id ingresado.", "getPlanilla NoResultException");
        } catch (NonUniqueResultException ex) {
            Logger.getLogger(TipoPlanillaService.class.getName()).log(Level.SEVERE, "Ocurrio un error al consultar la planilla.", ex);
            return new Respuesta(false, "Ocurrio un error al consultar la planilla.", "getPlanilla NonUniqueResultException");
        } catch (Exception ex) {
            Logger.getLogger(TipoPlanillaService.class.getName()).log(Level.SEVERE, "Error obteniendo la planilla [" + id + "]", ex);
            return new Respuesta(false, "Error obteniendo la planilla.", "getPlanilla " + ex.getMessage());
        }
    }

    public Respuesta guardarPlanilla(TiposPlanillaDto planillaDto) {
        try {
            et = em.getTransaction();
            et.begin();
            TipoPlanilla planilla;
            if (planillaDto.getId() != null && planillaDto.getId() > 0) {
                planilla = em.find(TipoPlanilla.class, planillaDto.getId());
                if (planilla == null) {
                    return new Respuesta(false, "No se encontro una planilla a modificar.", "GuardarPlanilla NoResultException");
                }
                planilla.actualizar(planillaDto);
                
                for (EmpleadoDto empleadoEliminado : planillaDto.getEmpleados()) {
                    planilla.getEmpleados().removeIf(e -> e.getId().equals(empleadoEliminado.getId()));
                }
                
                if(!planillaDto.getEmpleados().isEmpty()){
                    for (EmpleadoDto empleadoDto : planillaDto.getEmpleados()) {
                        if(empleadoDto.getModificado()){
                          Empleado empleado = em.find(Empleado.class, empleadoDto.getId());
                          empleado.getTiposPlanilla().add(planilla);
                          planilla.getEmpleados().add(empleado);
                        }
                    }
                }
                    
                planilla = em.merge(planilla);
            } else {
                planilla = new TipoPlanilla(planillaDto);
                em.persist(planilla);
            }
            et.commit();
            return new Respuesta(true, "", "", "TipoPlanilla", new TiposPlanillaDto(planilla));
        } catch (Exception ex) {
            Logger.getLogger(TipoPlanillaService.class.getName()).log(Level.SEVERE, "Error guardando la planilla", ex);
            return new Respuesta(false, "Error guardando la planilla.", "GuardarPlanilla " + ex.getMessage());
        }
    }

    public Respuesta eliminarPlanilla(Long id) {
        try {
            et = em.getTransaction();
            et.begin();
            TipoPlanilla planilla;
            if (id != null && id > 0) {
                planilla = em.find(TipoPlanilla.class, id);
                if (planilla == null) {
                    return new Respuesta(false, "No se encontro una planilla a eliminar.", "EliminarPlanilla NoResultException");
                }
                em.remove(planilla);
            } else {
                return new Respuesta(false, "Favor consultar la planilla a eliminar.", "EliminarPlanilla NoResultException");

            }
            et.commit();
            return new Respuesta(true, "", "", "TipoPlanilla", new TiposPlanillaDto(planilla));
        } catch (Exception ex) {
            Logger.getLogger(TipoPlanillaService.class.getName()).log(Level.SEVERE, "Error eliminando la planilla", ex);
            return new Respuesta(false, "Error eliminando la planilla.", "eliminarPlanilla " + ex.getMessage());
        }
    }
    
    public Respuesta getPlanillasFiltro(String codigo, String descripcion, String nombreEmpleado) {
        try {
            TypedQuery<TipoPlanilla> qryPlanilla = em.createNamedQuery("TipoPlanilla.findByFilters", TipoPlanilla.class);
            qryPlanilla.setParameter("codigo", "%" + codigo + "%");
            qryPlanilla.setParameter("descripcion", "%" + descripcion + "%");
            qryPlanilla.setParameter("nombreEmpleado", "%" + nombreEmpleado + "%");
            
            List<TipoPlanilla> planillas = qryPlanilla.getResultList();
            
            ArrayList<TiposPlanillaDto> planillasDto = new ArrayList<>();
            
            for (TipoPlanilla planilla: planillas) {
                TiposPlanillaDto planillaDto = new TiposPlanillaDto(planilla);
                planillasDto.add(planillaDto);
            }
            return new Respuesta(true, "", "", "TipoPlanilla", planillasDto);
        } catch (NoResultException ex) {
            return new Respuesta(false, "No existe una planilla con estos parametros.", "getPlanilla NoResultException");
        } catch (Exception ex) {
            Logger.getLogger(TipoPlanillaService.class.getName()).log(Level.SEVERE, "Error obteniendo las planilla [" + codigo + "]", ex);
            return new Respuesta(false, "Error obteniendo las planilla.", "getPlanilla " + ex.getMessage());
        }
    }
}
