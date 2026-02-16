
package xyz.lange.do3.users.ctrl;

import io.quarkus.security.UnauthorizedException;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import lombok.SneakyThrows;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import xyz.lange.do3.cms.repo.CmsRepo;
import xyz.lange.do3.core.model.CmsPage;
import xyz.lange.do3.core.model.OpenId;
import xyz.lange.do3.core.model.User;
import xyz.lange.do3.users.repo.UserRepo;

import java.util.List;
import java.util.Map;

@Path("/")
@RegisterRestClient
public class UserCtrl {

    @Inject
    UserRepo userRepo;

    @Path("/")
    @GET
    @Produces("application/json")
    public List<User> getUsers() {
        return userRepo.getUsers();
    }

    @Path("/")
    @POST
    @Produces("application/json")
    public Response postUsers(List<User> users) {
        boolean res = userRepo.writeUsers(users);
        if (res) return Response.ok().build();
        else return Response.status(Response.Status.BAD_REQUEST).build();
    }

    @Path("/{id}")
    @DELETE
    @Produces("application/json")
    public Response deleteUser(@PathParam("id") String id) {
        boolean res = userRepo.deleteUser(id);
        if (res) return Response.ok().build();
        else return Response.status(Response.Status.BAD_REQUEST).build();

    }

    @POST
    @Path("/login")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public OpenId login(@FormParam("grant_type") String grantType,
                        @FormParam("username") String username,
                        @FormParam("password") String password,
                        @FormParam("refresh_token") String refreshToken,
                        @FormParam("access_token") String accessToken) throws UnauthorizedException {
        return userRepo.login(grantType, username, password, refreshToken, accessToken);

    }
}

