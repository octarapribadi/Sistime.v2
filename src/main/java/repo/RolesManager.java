package repo;

import entity.Roles;

import javax.enterprise.context.ApplicationScoped;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.util.List;

@ApplicationScoped
public class RolesManager {
    @PersistenceContext
    EntityManager em;

    public List<Roles> findAllRoles() {
        return em.createQuery("select r from Roles r order by r.id", Roles.class)
                .getResultList();
    }

    public Roles findRolesIdByRole(String role){
        try {
            Query qry = em.createQuery("select r from Roles r where r.role=?1").setParameter(1, role);
            return (Roles)qry.getSingleResult();
        }
        catch(NoResultException ex){
            return null;
        }
    }
}
