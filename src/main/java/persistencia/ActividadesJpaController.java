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
public class ActividadesJpaController implements Serializable {

    public ActividadesJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Actividades actividades) {
        if (actividades.getEntregablesCollection() == null) {
            actividades.setEntregablesCollection(new ArrayList<Entregables>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Proyectos idProyecto = actividades.getIdProyecto();
            if (idProyecto != null) {
                idProyecto = em.getReference(idProyecto.getClass(), idProyecto.getIdProyecto());
                actividades.setIdProyecto(idProyecto);
            }
            Collection<Entregables> attachedEntregablesCollection = new ArrayList<Entregables>();
            for (Entregables entregablesCollectionEntregablesToAttach : actividades.getEntregablesCollection()) {
                entregablesCollectionEntregablesToAttach = em.getReference(entregablesCollectionEntregablesToAttach.getClass(), entregablesCollectionEntregablesToAttach.getIdEntregable());
                attachedEntregablesCollection.add(entregablesCollectionEntregablesToAttach);
            }
            actividades.setEntregablesCollection(attachedEntregablesCollection);
            em.persist(actividades);
            if (idProyecto != null) {
                idProyecto.getActividadesCollection().add(actividades);
                idProyecto = em.merge(idProyecto);
            }
            for (Entregables entregablesCollectionEntregables : actividades.getEntregablesCollection()) {
                Actividades oldIdActividadOfEntregablesCollectionEntregables = entregablesCollectionEntregables.getIdActividad();
                entregablesCollectionEntregables.setIdActividad(actividades);
                entregablesCollectionEntregables = em.merge(entregablesCollectionEntregables);
                if (oldIdActividadOfEntregablesCollectionEntregables != null) {
                    oldIdActividadOfEntregablesCollectionEntregables.getEntregablesCollection().remove(entregablesCollectionEntregables);
                    oldIdActividadOfEntregablesCollectionEntregables = em.merge(oldIdActividadOfEntregablesCollectionEntregables);
                }
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Actividades actividades) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Actividades persistentActividades = em.find(Actividades.class, actividades.getIdActividad());
            Proyectos idProyectoOld = persistentActividades.getIdProyecto();
            Proyectos idProyectoNew = actividades.getIdProyecto();
            Collection<Entregables> entregablesCollectionOld = persistentActividades.getEntregablesCollection();
            Collection<Entregables> entregablesCollectionNew = actividades.getEntregablesCollection();
            if (idProyectoNew != null) {
                idProyectoNew = em.getReference(idProyectoNew.getClass(), idProyectoNew.getIdProyecto());
                actividades.setIdProyecto(idProyectoNew);
            }
            Collection<Entregables> attachedEntregablesCollectionNew = new ArrayList<Entregables>();
            for (Entregables entregablesCollectionNewEntregablesToAttach : entregablesCollectionNew) {
                entregablesCollectionNewEntregablesToAttach = em.getReference(entregablesCollectionNewEntregablesToAttach.getClass(), entregablesCollectionNewEntregablesToAttach.getIdEntregable());
                attachedEntregablesCollectionNew.add(entregablesCollectionNewEntregablesToAttach);
            }
            entregablesCollectionNew = attachedEntregablesCollectionNew;
            actividades.setEntregablesCollection(entregablesCollectionNew);
            actividades = em.merge(actividades);
            if (idProyectoOld != null && !idProyectoOld.equals(idProyectoNew)) {
                idProyectoOld.getActividadesCollection().remove(actividades);
                idProyectoOld = em.merge(idProyectoOld);
            }
            if (idProyectoNew != null && !idProyectoNew.equals(idProyectoOld)) {
                idProyectoNew.getActividadesCollection().add(actividades);
                idProyectoNew = em.merge(idProyectoNew);
            }
            for (Entregables entregablesCollectionOldEntregables : entregablesCollectionOld) {
                if (!entregablesCollectionNew.contains(entregablesCollectionOldEntregables)) {
                    entregablesCollectionOldEntregables.setIdActividad(null);
                    entregablesCollectionOldEntregables = em.merge(entregablesCollectionOldEntregables);
                }
            }
            for (Entregables entregablesCollectionNewEntregables : entregablesCollectionNew) {
                if (!entregablesCollectionOld.contains(entregablesCollectionNewEntregables)) {
                    Actividades oldIdActividadOfEntregablesCollectionNewEntregables = entregablesCollectionNewEntregables.getIdActividad();
                    entregablesCollectionNewEntregables.setIdActividad(actividades);
                    entregablesCollectionNewEntregables = em.merge(entregablesCollectionNewEntregables);
                    if (oldIdActividadOfEntregablesCollectionNewEntregables != null && !oldIdActividadOfEntregablesCollectionNewEntregables.equals(actividades)) {
                        oldIdActividadOfEntregablesCollectionNewEntregables.getEntregablesCollection().remove(entregablesCollectionNewEntregables);
                        oldIdActividadOfEntregablesCollectionNewEntregables = em.merge(oldIdActividadOfEntregablesCollectionNewEntregables);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = actividades.getIdActividad();
                if (findActividades(id) == null) {
                    throw new NonexistentEntityException("The actividades with id " + id + " no longer exists.");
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
            Actividades actividades;
            try {
                actividades = em.getReference(Actividades.class, id);
                actividades.getIdActividad();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The actividades with id " + id + " no longer exists.", enfe);
            }
            Proyectos idProyecto = actividades.getIdProyecto();
            if (idProyecto != null) {
                idProyecto.getActividadesCollection().remove(actividades);
                idProyecto = em.merge(idProyecto);
            }
            Collection<Entregables> entregablesCollection = actividades.getEntregablesCollection();
            for (Entregables entregablesCollectionEntregables : entregablesCollection) {
                entregablesCollectionEntregables.setIdActividad(null);
                entregablesCollectionEntregables = em.merge(entregablesCollectionEntregables);
            }
            em.remove(actividades);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Actividades> findActividadesEntities() {
        return findActividadesEntities(true, -1, -1);
    }

    public List<Actividades> findActividadesEntities(int maxResults, int firstResult) {
        return findActividadesEntities(false, maxResults, firstResult);
    }

    private List<Actividades> findActividadesEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Actividades.class));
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

    public Actividades findActividades(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Actividades.class, id);
        } finally {
            em.close();
        }
    }

    public int getActividadesCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Actividades> rt = cq.from(Actividades.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
