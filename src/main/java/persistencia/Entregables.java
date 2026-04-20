/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.validation.constraints.Size;

/**
 *
 * @author USUARIO
 */
@Entity
@Table(name = "entregables")
@NamedQueries({
    @NamedQuery(name = "Entregables.findAll", query = "SELECT e FROM Entregables e"),
    @NamedQuery(name = "Entregables.findByIdEntregable", query = "SELECT e FROM Entregables e WHERE e.idEntregable = :idEntregable"),
    @NamedQuery(name = "Entregables.findByEstado", query = "SELECT e FROM Entregables e WHERE e.estado = :estado"),
    @NamedQuery(name = "Entregables.findByFechaSubida", query = "SELECT e FROM Entregables e WHERE e.fechaSubida = :fechaSubida")})
public class Entregables implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_entregable")
    private Integer idEntregable;
    @Size(max = 20)
    @Column(name = "estado")
    private String estado;
    @Column(name = "fecha_subida")
    @Temporal(TemporalType.DATE)
    private Date fechaSubida;
    @JoinColumn(name = "id_actividad", referencedColumnName = "id_actividad")
    @ManyToOne
    private Actividades idActividad;
    @JoinColumn(name = "id_estudiante", referencedColumnName = "id_estudiante")
    @ManyToOne
    private Estudiantes idEstudiante;

    public Entregables() {
    }

    public Entregables(Integer idEntregable) {
        this.idEntregable = idEntregable;
    }

    public Integer getIdEntregable() {
        return idEntregable;
    }

    public void setIdEntregable(Integer idEntregable) {
        this.idEntregable = idEntregable;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Date getFechaSubida() {
        return fechaSubida;
    }

    public void setFechaSubida(Date fechaSubida) {
        this.fechaSubida = fechaSubida;
    }

    public Actividades getIdActividad() {
        return idActividad;
    }

    public void setIdActividad(Actividades idActividad) {
        this.idActividad = idActividad;
    }

    public Estudiantes getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(Estudiantes idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEntregable != null ? idEntregable.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Entregables)) {
            return false;
        }
        Entregables other = (Entregables) object;
        if ((this.idEntregable == null && other.idEntregable != null) || (this.idEntregable != null && !this.idEntregable.equals(other.idEntregable))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "persistencia.Entregables[ idEntregable=" + idEntregable + " ]";
    }
    
}
