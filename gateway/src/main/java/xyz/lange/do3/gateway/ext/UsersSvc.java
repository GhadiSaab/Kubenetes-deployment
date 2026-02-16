package xyz.lange.do3.gateway.ext;

import io.quarkus.security.UnauthorizedException;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import xyz.lange.do3.core.model.OpenId;
import xyz.lange.do3.core.model.User;

import java.util.List;

@Path("/")
@RegisterRestClient
public interface UsersSvc {
    @Path("/")
    @GET
    @Produces("application/json")
    List<User> getUsers();

    @Path("/")
    @POST
    @Produces("application/json")
    Response postUsers(List<User> users);

    @Path("/{id}")
    @DELETE
    @Produces("application/json")
    Response deleteUser(@PathParam("id") String id);

    @POST
    @Path("/login")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    OpenId login(@FormParam("grant_type") String grantType,
                 @FormParam("username") String username,
                 @FormParam("password") String password,
                 @FormParam("refresh_token") String refreshToken,
                 @FormParam("access_token") String accessToken) throws UnauthorizedException;
}
