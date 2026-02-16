package xyz.lange.do3.gateway.ext;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import xyz.lange.do3.core.model.CmsPage;

import java.util.Map;

@Path("/")
@RegisterRestClient
public interface CmsSvc {
    @Path("/")
    @GET
    @Produces("application/json")
    Map<String, String> getListOfPages();

    @Path("/{id}")
    @GET
    @Produces("application/json")
    CmsPage getPage(@PathParam("id") String id);

    @Path("/{id}")
    @POST
    @Produces("application/json")
    Response writePage(@PathParam("id") String id, CmsPage users);

    @Path("/{id}")
    @DELETE
    @Produces("application/json")
    Response deletePage(@PathParam("id") String id);
}
