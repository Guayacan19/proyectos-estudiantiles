/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import java.io.Serializable;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import persistencia.exceptions.NonexistentEntityException;

/**
 *
 * @author USUARIO
 */
public class EntregablesJpaController implements Serializable {

    public EntregablesJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Entregables entregables) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Actividades idActividad = entregables.getIdActividad();
            if (idActividad != null) {
                idActividad = em.getReference(idActividad.getClass(), idActividad.getIdActividad());
                entregables.setIdActividad(idActividad);
            }
            Estudiantes idEstudiante = entregables.getIdEstudiante();
            if (idEstudiante != null) {
                idEstudiante = em.getReference(idEstudiante.getClass(), idEstudiante.getIdEstudiante());
                entregables.setIdEstudiante(idEstudiante);
            }
            em.persist(entregables);
            if (idActividad != null) {
                idActividad.getEntregablesCollection().add(entregables);
                idActividad = em.merge(idActividad);
            }
            if (idEstudiante != null) {
                idEstudiante.getEntregablesCollection().add(entregables);
                idEstudiante = em.merge(idEstudiante);
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Entregables entregables) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Entregables persistentEntregables = em.find(Entregables.class, entregables.getIdEntregable());
            Actividades idActividadOld = persistentEntregables.getIdActividad();
            Actividades idActividadNew = entregables.getIdActividad();
            Estudiantes idEstudianteOld = persistentEntregables.getIdEstudiante();
            Estudiantes idEstudianteNew = entregables.getIdEstudiante();
            if (idActividadNew != null) {
                idActividadNew = em.getReference(idActividadNew.getClass(), idActividadNew.getIdActividad());
                entregables.setIdActividad(idActividadNew);
            }
            if (idEstudianteNew != null) {
                idEstudianteNew = em.getReference(idEstudianteNew.getClass(), idEstudianteNew.getIdEstudiante());
                entregables.setIdEstudiante(idEstudianteNew);
            }
            entregables = em.merge(entregables);
            if (idActividadOld != null && !idActividadOld.equals(idActividadNew)) {
                idActividadOld.getEntregablesCollection().remove(entregables);
                idActividadOld = em.merge(idActividadOld);
            }
            if (idActividadNew != null && !idActividadNew.equals(idActividadOld)) {
                idActividadNew.getEntregablesCollection().add(entregables);
                idActividadNew = em.merge(idActividadNew);
            }
            if (idEstudianteOld != null && !idEstudianteOld.equals(idEstudianteNew)) {
                idEstudianteOld.getEntregablesCollection().remove(entregables);
                idEstudianteOld = em.merge(idEstudianteOld);
            }
            if (idEstudianteNew != null && !idEstudianteNew.equals(idEstudianteOld)) {
                idEstudianteNew.getEntregablesCollection().add(entregables);
                idEstudianteNew = em.merge(idEstudianteNew);
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = entregables.getIdEntregable();
                if (findEntregables(id) == null) {
                    throw new NonexistentEntityException("The entregables with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(Integer id) throws NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Entregables entregables;
            try {
                entregables = em.getReference(Entregables.class, id);
                entregables.getIdEntregable();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The entregables with id " + id + " no longer exists.", enfe);
            }
            Actividades idActividad = entregables.getIdActividad();
            if (idActividad != null) {
                idActividad.getEntregablesCollection().remove(entregables);
                idActividad = em.merge(idActividad);
            }
            Estudiantes idEstudiante = entregables.getIdEstudiante();
            if (idEstudiante != null) {
                idEstudiante.getEntregablesCollection().remove(entregables);
                idEstudiante = em.merge(idEstudiante);
            }
            em.remove(entregables);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Entregables> findEntregablesEntities() {
        return findEntregablesEntities(true, -1, -1);
    }

    public List<Entregables> findEntregablesEntities(int maxResults, int firstResult) {
        return findEntregablesEntities(false, maxResults, firstResult);
    }

    private List<Entregables> findEntregablesEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Entregables.class));
            Query q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public Entregables findEntregables(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Entregables.class, id);
        } finally {
            em.close();
        }
    }

    public int getEntregablesCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Entregables> rt = cq.from(Entregables.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
