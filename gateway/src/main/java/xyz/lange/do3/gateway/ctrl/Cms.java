package xyz.lange.do3.gateway.ctrl;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import xyz.lange.do3.core.model.CmsPage;
import xyz.lange.do3.gateway.ext.CmsSvc;

import java.util.Map;

@Path("/cms")
public class Cms {
    @Inject
    @RestClient
    CmsSvc cmsManager;

    @Path("/")
    @GET
    @Produces("application/json")
    public Map<String, String> getListOfPages() {
        return cmsManager.getListOfPages();
    }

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
        return cmsManager.writePage(id, users);
    }

    @Path("/{id}")
    @DELETE
    @Produces("application/json")
    public Response deletePage(@PathParam("id") String id) {
        return cmsManager.deletePage(id);
    }
}
