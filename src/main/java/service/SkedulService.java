package service;

import bean.SkedulBean;
import dto.ErrorResponse;
import dto.SkedulDto;
import org.eclipse.microprofile.jwt.JsonWebToken;

import javax.annotation.security.RolesAllowed;
import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Path("/skedul")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SkedulService {

    @Inject
    SkedulBean skedulBean;

    @Inject
    JsonWebToken token;

    @GET
    @RolesAllowed({"administrator","mahasiswa"})
    public Response getSkedul(@QueryParam("idSkemaKrs") Long idSkemaKrs) {
        if (idSkemaKrs == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("skemaKrsId wajib diisi")
                    .build();
        } else {
            List<SkedulDto> dtos = skedulBean.findSkedulByIdSkemaKrs(idSkemaKrs);
            return Response.ok().entity(dtos).build();
        }
    }

    @GET
    @Path("/idskemakrs/{idskemakrs}")
    @RolesAllowed({"administrator","mahasiswa"})
    public Response getSkedulBySkemaKrs(@PathParam("idskemakrs") Long idSkemaKrs){
        Boolean administrator = token.getGroups().contains("administrator");
        Boolean mahasiswa = token.getGroups().contains("mahasiswa");
        if(!administrator && !mahasiswa)
            return Response.status(Response.Status.FORBIDDEN).build();

        List<SkedulDto> dtos = skedulBean.findSkedulByIdSkemaKrs(idSkemaKrs);

        if(dtos.isEmpty())
            return Response.status(Response.Status.NOT_FOUND).entity("{}").build();

        return Response.ok(dtos).build();
    }


    @DELETE
    @RolesAllowed({"administrator"})
    @Path("/{id}")
    public Response removeSkedul(@PathParam("id") Long idSkedul) {
        try {
            skedulBean.remove(idSkedul);
            return Response.ok().build();
        } catch (WebApplicationException ex) {
            return Response.status(ex.getResponse().getStatus())
                    .entity(new ErrorResponse(ex.getMessage(), ex.getResponse().getStatus()))
                    .build();
        }

    }

    @POST
    @RolesAllowed({"administrator"})
    public Response addSkeduls(List<SkedulDto> dtos){
        skedulBean.persist(dtos);
        return Response.ok().entity(dtos).build();
    }

}
