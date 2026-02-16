
package xyz.lange.do3.cms.ctrl;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import lombok.SneakyThrows;
import xyz.lange.do3.cms.repo.CmsRepo;
import xyz.lange.do3.core.model.CmsPage;

import java.util.Map;

@Path("/")
public class Cms {
    @Inject
    CmsRepo cmsManager;

    @Path("/")
    @GET
    @Produces("application/json")
    public Map<String, String> getListOfPages() {
        return cmsManager.getListOfPages();
    }

    @SneakyThrows
    @Path("/{id}")
    @GET
    @Produces("application/json")
    public CmsPage getPage(@PathParam("id") String id) {
        return cmsManager.getPage(id);
    }

    @Path("/{id}")
    @POST
    @Produces("application/json")
    public Response writePage(@PathParam("id") String id, CmsPage users) {
        Boolean b = cmsManager.writePage(id, users);
        if (b) {
            return Response.ok().build();
        }
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR).build();
    }

    @Path("/{id}")
    @DELETE
    @Produces("application/json")
    public Response deletePage(@PathParam("id") String id) {
        Boolean b = cmsManager.deletePage(id);
        if (b) {
            return Response.ok().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();

    }
}
