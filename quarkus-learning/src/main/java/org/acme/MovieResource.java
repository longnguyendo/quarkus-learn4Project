package org.acme;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Path("/movie")
public class MovieResource {

    @Inject
    public static List <Movie> movies = new ArrayList<>();

    @GET
    @Path("/size")
    @Produces(MediaType.TEXT_PLAIN)
    public Response movieSize() {
        return Response.ok(movies.size()).build(); // response will send raw data or json data.
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response movies() {
        return Response.ok(movies).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createMovie(Movie movie) {
        movies.add(movie);
        return Response.ok(movies).build();
    }

    @PUT
    @Path("/{id}/{title}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateMovie(
            @PathParam("id") Long id,
            @PathParam("title") String title
    ) {
        movies = movies.stream().map(movie -> {
            if (movie.getId().equals(id)) {
                movie.setTitle(title);
            }
            return movie;
        }).collect(Collectors.toList());
        return Response.ok(movies).build();
    }

    @DELETE
    @Path("{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response deleteMovie(
            @PathParam("id") Long id
    ) {
        boolean removed = movies.removeIf(movie -> movie.getId().equals(id));
        if (removed) {
            return Response.noContent().build();
        }
        else {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }
    }
}
