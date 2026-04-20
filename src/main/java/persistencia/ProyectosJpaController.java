/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistencia;

import java.io.Serializable;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import persistencia.exceptions.NonexistentEntityException;

/**
 *
 * @author USUARIO
 */
public class ProyectosJpaController implements Serializable {

    public ProyectosJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Proyectos proyectos) {
        if (proyectos.getActividadesCollection() == null) {
            proyectos.setActividadesCollection(new ArrayList<Actividades>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Docentes idDocente = proyectos.getIdDocente();
            if (idDocente != null) {
                idDocente = em.getReference(idDocente.getClass(), idDocente.getIdDocente());
                proyectos.setIdDocente(idDocente);
            }
            Collection<Actividades> attachedActividadesCollection = new ArrayList<Actividades>();
            for (Actividades actividadesCollectionActividadesToAttach : proyectos.getActividadesCollection()) {
                actividadesCollectionActividadesToAttach = em.getReference(actividadesCollectionActividadesToAttach.getClass(), actividadesCollectionActividadesToAttach.getIdActividad());
                attachedActividadesCollection.add(actividadesCollectionActividadesToAttach);
            }
            proyectos.setActividadesCollection(attachedActividadesCollection);
            em.persist(proyectos);
            if (idDocente != null) {
                idDocente.getProyectosCollection().add(proyectos);
                idDocente = em.merge(idDocente);
            }
            for (Actividades actividadesCollectionActividades : proyectos.getActividadesCollection()) {
                Proyectos oldIdProyectoOfActividadesCollectionActividades = actividadesCollectionActividades.getIdProyecto();
                actividadesCollectionActividades.setIdProyecto(proyectos);
                actividadesCollectionActividades = em.merge(actividadesCollectionActividades);
                if (oldIdProyectoOfActividadesCollectionActividades != null) {
                    oldIdProyectoOfActividadesCollectionActividades.getActividadesCollection().remove(actividadesCollectionActividades);
                    oldIdProyectoOfActividadesCollectionActividades = em.merge(oldIdProyectoOfActividadesCollectionActividades);
                }
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Proyectos proyectos) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Proyectos persistentProyectos = em.find(Proyectos.class, proyectos.getIdProyecto());
            Docentes idDocenteOld = persistentProyectos.getIdDocente();
            Docentes idDocenteNew = proyectos.getIdDocente();
            Collection<Actividades> actividadesCollectionOld = persistentProyectos.getActividadesCollection();
            Collection<Actividades> actividadesCollectionNew = proyectos.getActividadesCollection();
            if (idDocenteNew != null) {
                idDocenteNew = em.getReference(idDocenteNew.getClass(), idDocenteNew.getIdDocente());
                proyectos.setIdDocente(idDocenteNew);
            }
            Collection<Actividades> attachedActividadesCollectionNew = new ArrayList<Actividades>();
            for (Actividades actividadesCollectionNewActividadesToAttach : actividadesCollectionNew) {
                actividadesCollectionNewActividadesToAttach = em.getReference(actividadesCollectionNewActividadesToAttach.getClass(), actividadesCollectionNewActividadesToAttach.getIdActividad());
                attachedActividadesCollectionNew.add(actividadesCollectionNewActividadesToAttach);
            }
            actividadesCollectionNew = attachedActividadesCollectionNew;
            proyectos.setActividadesCollection(actividadesCollectionNew);
            proyectos = em.merge(proyectos);
            if (idDocenteOld != null && !idDocenteOld.equals(idDocenteNew)) {
                idDocenteOld.getProyectosCollection().remove(proyectos);
                idDocenteOld = em.merge(idDocenteOld);
            }
            if (idDocenteNew != null && !idDocenteNew.equals(idDocenteOld)) {
                idDocenteNew.getProyectosCollection().add(proyectos);
                idDocenteNew = em.merge(idDocenteNew);
            }
            for (Actividades actividadesCollectionOldActividades : actividadesCollectionOld) {
                if (!actividadesCollectionNew.contains(actividadesCollectionOldActividades)) {
                    actividadesCollectionOldActividades.setIdProyecto(null);
                    actividadesCollectionOldActividades = em.merge(actividadesCollectionOldActividades);
                }
            }
            for (Actividades actividadesCollectionNewActividades : actividadesCollectionNew) {
                if (!actividadesCollectionOld.contains(actividadesCollectionNewActividades)) {
                    Proyectos oldIdProyectoOfActividadesCollectionNewActividades = actividadesCollectionNewActividades.getIdProyecto();
                    actividadesCollectionNewActividades.setIdProyecto(proyectos);
                    actividadesCollectionNewActividades = em.merge(actividadesCollectionNewActividades);
                    if (oldIdProyectoOfActividadesCollectionNewActividades != null && !oldIdProyectoOfActividadesCollectionNewActividades.equals(proyectos)) {
                        oldIdProyectoOfActividadesCollectionNewActividades.getActividadesCollection().remove(actividadesCollectionNewActividades);
                        oldIdProyectoOfActividadesCollectionNewActividades = em.merge(oldIdProyectoOfActividadesCollectionNewActividades);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = proyectos.getIdProyecto();
                if (findProyectos(id) == null) {
                    throw new NonexistentEntityException("The proyectos with id " + id + " no longer exists.");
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
            Proyectos proyectos;
            try {
                proyectos = em.getReference(Proyectos.class, id);
                proyectos.getIdProyecto();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The proyectos with id " + id + " no longer exists.", enfe);
            }
            Docentes idDocente = proyectos.getIdDocente();
            if (idDocente != null) {
                idDocente.getProyectosCollection().remove(proyectos);
                idDocente = em.merge(idDocente);
            }
            Collection<Actividades> actividadesCollection = proyectos.getActividadesCollection();
            for (Actividades actividadesCollectionActividades : actividadesCollection) {
                actividadesCollectionActividades.setIdProyecto(null);
                actividadesCollectionActividades = em.merge(actividadesCollectionActividades);
            }
            em.remove(proyectos);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Proyectos> findProyectosEntities() {
        return findProyectosEntities(true, -1, -1);
    }

    public List<Proyectos> findProyectosEntities(int maxResults, int firstResult) {
        return findProyectosEntities(false, maxResults, firstResult);
    }

    private List<Proyectos> findProyectosEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Proyectos.class));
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

    public Proyectos findProyectos(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Proyectos.class, id);
        } finally {
            em.close();
        }
    }

    public int getProyectosCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Proyectos> rt = cq.from(Proyectos.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
