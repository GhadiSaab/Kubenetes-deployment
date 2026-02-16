package xyz.lange.do3.gateway.ctrl;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import xyz.lange.do3.core.model.OpenId;
import xyz.lange.do3.core.model.User;
import xyz.lange.do3.gateway.ext.UsersSvc;

import java.util.List;

@Path("/users")
public class Users {

    @Inject
    @RestClient
    UsersSvc usersSvc;

    @POST
    @Path("/login")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public OpenId login(@FormParam("grant_type") String grantType,
                        @FormParam("username") String username,
                        @FormParam("password") String password,
                        @FormParam("refresh_token") String refreshToken,
                        @FormParam("access_token") String accessToken) {
        return usersSvc.login(grantType, username, password, refreshToken, accessToken);
    }

    @Path("/")
    @GET
    @Produces("application/json")
    public List<User> getUsers() {
        return usersSvc.getUsers();
    }

    @Path("/")
    @POST
    @Produces("application/json")
    public Response postUsers(List<User> users) {
        return usersSvc.postUsers(users);
    }

    @Path("/{id}")
    @DELETE
    @Produces("application/json")
    public Response deleteUser(@PathParam("id") String id) {
        return usersSvc.deleteUser(id);
    }
}
