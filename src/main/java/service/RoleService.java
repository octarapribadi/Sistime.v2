package service;

import bean.RoleBean;
import org.jboss.logging.Logger;

import javax.annotation.security.RolesAllowed;
import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/roles")
@Produces(MediaType.APPLICATION_JSON)
public class RoleService {
    @Inject
    RoleBean roleBean;

    @GET
    @RolesAllowed("administrator")
    public Response getRoles() {
        try {
            return Response.ok(roleBean.getRoles()).build();
        } catch (Exception ex) {
            Logger.getLogger(getClass()).error("Failed to retrieve roles", ex);
            return Response.serverError().build();
        }
    }
}
