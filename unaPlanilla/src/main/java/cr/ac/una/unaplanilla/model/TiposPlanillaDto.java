/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cr.ac.una.unaplanilla.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 *
 * @author Oscar
 */
public class TiposPlanillaDto {

    private StringProperty id;
    private BooleanProperty activo;
    private StringProperty codigo;
    private StringProperty descripcion;
    private StringProperty planillasXMes;
    private Long version;
    private ObservableList<EmpleadoDto> empleados;
    private List<EmpleadoDto> empleadosEliminados;

    public TiposPlanillaDto() {
        this.id = new SimpleStringProperty("");
        this.activo = new SimpleBooleanProperty(true);
        this.codigo = new SimpleStringProperty("");
        this.descripcion = new SimpleStringProperty("");
        this.planillasXMes = new SimpleStringProperty("");
        version = (long) 0;
        this.empleados = FXCollections.observableArrayList();
        this.empleadosEliminados = new ArrayList<>();
    }

    public TiposPlanillaDto(TipoPlanilla planilla) {
        this();
        this.id.set(planilla.getId().toString());
        if (planilla.getEstado() == "A") {
            this.activo.setValue(Boolean.TRUE);
        } else {
            this.activo.setValue(Boolean.FALSE);
        }
        this.codigo.set(planilla.getCodigo());
        this.descripcion.set(planilla.getDescripcion());
        this.planillasXMes.set(planilla.getPlanillasXMes().toString());
        this.version = planilla.getVersion();
    }

    public Long getId() {
        if (this.id.get() != null && !this.id.get().isBlank()) {
            return Long.valueOf(this.id.get());
        } else {
            return null;
        }
    }

    public void setId(Long id) {
        this.id.set(id.toString());
    }

    public String getCodigo() {
        return codigo.get();
    }

    public void setCodigo(String codigo) {
        this.codigo.set(codigo);
    }

    public String getDescripcion() {
        return descripcion.get();
    }

    public void setDescripcion(String descripcion) {
        this.descripcion.set(descripcion);
    }

    public String getPlanillasXMes() {
        return planillasXMes.get();
    }

    public void setPlanillasXMes(String planillasXMes) {
        this.planillasXMes.set(planillasXMes);
    }

    public Boolean getActivo() {
        return activo.get();
    }

    public void setActivo(Boolean activo) {
        this.activo.set(activo);
    }

    public StringProperty getIdProperty() {
        return id;
    }

    public void setIdProperty(StringProperty id) {
        this.id = id;
    }

    public StringProperty getCodigoProperty() {
        return codigo;
    }

    public void setCodigoProperty(StringProperty codigo) {
        this.codigo = codigo;
    }

    public StringProperty getDescripcionProperty() {
        return descripcion;
    }

    public void setDescripcionProperty(StringProperty descripcion) {
        this.descripcion = descripcion;
    }

    public StringProperty getPlanillasXMesProperty() {
        return planillasXMes;
    }

    public void setPlanillasXMesProperty(StringProperty planillasXMes) {
        this.planillasXMes = planillasXMes;
    }

    public BooleanProperty getActivoProperty() {
        return activo;
    }

    public void setActivoProperty(BooleanProperty activo) {
        this.activo = activo;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 67 * hash + Objects.hashCode(this.id);
        hash = 67 * hash + Objects.hashCode(this.activo);
        hash = 67 * hash + Objects.hashCode(this.codigo);
        hash = 67 * hash + Objects.hashCode(this.descripcion);
        hash = 67 * hash + Objects.hashCode(this.planillasXMes);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final TiposPlanillaDto other = (TiposPlanillaDto) obj;
        if (!Objects.equals(this.id, other.id)) {
            return false;
        }
        if (!Objects.equals(this.activo, other.activo)) {
            return false;
        }
        if (!Objects.equals(this.codigo, other.codigo)) {
            return false;
        }
        if (!Objects.equals(this.descripcion, other.descripcion)) {
            return false;
        }
        return Objects.equals(this.planillasXMes, other.planillasXMes);
    }

    @Override
    public String toString() {
        return "TiposPlanillaDto{" + "id=" + id + ", activo=" + activo + ", codigo=" + codigo + ", descripcion=" + descripcion + ", planillasXMes=" + planillasXMes + '}';
    }

    public ObservableList<EmpleadoDto> getEmpleados() {
        return empleados;
    }

    public void setEmpleados(ObservableList<EmpleadoDto> empleados) {
        this.empleados = empleados;
    }

    public List<EmpleadoDto> getEmpleadosEliminados() {
        return empleadosEliminados;
    }

    public void setEmpleadosEliminados(List<EmpleadoDto> empleadosEliminados) {
        this.empleadosEliminados = empleadosEliminados;
    }

}
