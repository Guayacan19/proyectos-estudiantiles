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
public class EstudiantesJpaController implements Serializable {

    public EstudiantesJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public void create(Estudiantes estudiantes) {
        if (estudiantes.getEntregablesCollection() == null) {
            estudiantes.setEntregablesCollection(new ArrayList<Entregables>());
        }
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Collection<Entregables> attachedEntregablesCollection = new ArrayList<Entregables>();
            for (Entregables entregablesCollectionEntregablesToAttach : estudiantes.getEntregablesCollection()) {
                entregablesCollectionEntregablesToAttach = em.getReference(entregablesCollectionEntregablesToAttach.getClass(), entregablesCollectionEntregablesToAttach.getIdEntregable());
                attachedEntregablesCollection.add(entregablesCollectionEntregablesToAttach);
            }
            estudiantes.setEntregablesCollection(attachedEntregablesCollection);
            em.persist(estudiantes);
            for (Entregables entregablesCollectionEntregables : estudiantes.getEntregablesCollection()) {
                Estudiantes oldIdEstudianteOfEntregablesCollectionEntregables = entregablesCollectionEntregables.getIdEstudiante();
                entregablesCollectionEntregables.setIdEstudiante(estudiantes);
                entregablesCollectionEntregables = em.merge(entregablesCollectionEntregables);
                if (oldIdEstudianteOfEntregablesCollectionEntregables != null) {
                    oldIdEstudianteOfEntregablesCollectionEntregables.getEntregablesCollection().remove(entregablesCollectionEntregables);
                    oldIdEstudianteOfEntregablesCollectionEntregables = em.merge(oldIdEstudianteOfEntregablesCollectionEntregables);
                }
            }
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Estudiantes estudiantes) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Estudiantes persistentEstudiantes = em.find(Estudiantes.class, estudiantes.getIdEstudiante());
            Collection<Entregables> entregablesCollectionOld = persistentEstudiantes.getEntregablesCollection();
            Collection<Entregables> entregablesCollectionNew = estudiantes.getEntregablesCollection();
            Collection<Entregables> attachedEntregablesCollectionNew = new ArrayList<Entregables>();
            for (Entregables entregablesCollectionNewEntregablesToAttach : entregablesCollectionNew) {
                entregablesCollectionNewEntregablesToAttach = em.getReference(entregablesCollectionNewEntregablesToAttach.getClass(), entregablesCollectionNewEntregablesToAttach.getIdEntregable());
                attachedEntregablesCollectionNew.add(entregablesCollectionNewEntregablesToAttach);
            }
            entregablesCollectionNew = attachedEntregablesCollectionNew;
            estudiantes.setEntregablesCollection(entregablesCollectionNew);
            estudiantes = em.merge(estudiantes);
            for (Entregables entregablesCollectionOldEntregables : entregablesCollectionOld) {
                if (!entregablesCollectionNew.contains(entregablesCollectionOldEntregables)) {
                    entregablesCollectionOldEntregables.setIdEstudiante(null);
                    entregablesCollectionOldEntregables = em.merge(entregablesCollectionOldEntregables);
                }
            }
            for (Entregables entregablesCollectionNewEntregables : entregablesCollectionNew) {
                if (!entregablesCollectionOld.contains(entregablesCollectionNewEntregables)) {
                    Estudiantes oldIdEstudianteOfEntregablesCollectionNewEntregables = entregablesCollectionNewEntregables.getIdEstudiante();
                    entregablesCollectionNewEntregables.setIdEstudiante(estudiantes);
                    entregablesCollectionNewEntregables = em.merge(entregablesCollectionNewEntregables);
                    if (oldIdEstudianteOfEntregablesCollectionNewEntregables != null && !oldIdEstudianteOfEntregablesCollectionNewEntregables.equals(estudiantes)) {
                        oldIdEstudianteOfEntregablesCollectionNewEntregables.getEntregablesCollection().remove(entregablesCollectionNewEntregables);
                        oldIdEstudianteOfEntregablesCollectionNewEntregables = em.merge(oldIdEstudianteOfEntregablesCollectionNewEntregables);
                    }
                }
            }
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                Integer id = estudiantes.getIdEstudiante();
                if (findEstudiantes(id) == null) {
                    throw new NonexistentEntityException("The estudiantes with id " + id + " no longer exists.");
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
            Estudiantes estudiantes;
            try {
                estudiantes = em.getReference(Estudiantes.class, id);
                estudiantes.getIdEstudiante();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The estudiantes with id " + id + " no longer exists.", enfe);
            }
            Collection<Entregables> entregablesCollection = estudiantes.getEntregablesCollection();
            for (Entregables entregablesCollectionEntregables : entregablesCollection) {
                entregablesCollectionEntregables.setIdEstudiante(null);
                entregablesCollectionEntregables = em.merge(entregablesCollectionEntregables);
            }
            em.remove(estudiantes);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Estudiantes> findEstudiantesEntities() {
        return findEstudiantesEntities(true, -1, -1);
    }

    public List<Estudiantes> findEstudiantesEntities(int maxResults, int firstResult) {
        return findEstudiantesEntities(false, maxResults, firstResult);
    }

    private List<Estudiantes> findEstudiantesEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Estudiantes.class));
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

    public Estudiantes findEstudiantes(Integer id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Estudiantes.class, id);
        } finally {
            em.close();
        }
    }

    public int getEstudiantesCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Estudiantes> rt = cq.from(Estudiantes.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
