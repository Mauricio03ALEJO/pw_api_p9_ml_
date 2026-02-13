package uce.edu.api.interfaces;

import java.util.ArrayList;
import java.util.List;

import jakarta.annotation.security.RolesAllowed;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.UriInfo;
import uce.edu.api.application.VehiculoService;
import uce.edu.api.application.representation.LinkDto;
import uce.edu.api.application.representation.VehiculoRepresentation;

@Path("/vehiculos")
public class VehiculoResource {
    
    @Inject
    VehiculoService vehiculoService;

    @Context
    private UriInfo uriInfo;

    @GET
    @Path("")
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed({"admin", "user", "vehiculo"})
    public List<VehiculoRepresentation> listarVehiculos(){
        List<VehiculoRepresentation> list = new ArrayList<>();
        for (VehiculoRepresentation veh:this.vehiculoService.listarVehiculos()){
            list.add(this.construirLinks(veh));
        }
        return list;
    }

    @POST
    @Path("")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @RolesAllowed("admin")
    public Response crearVehiculo(VehiculoRepresentation vr){
        this.vehiculoService.crearVehiculo(vr);
        return Response.status(Response.Status.CREATED).entity(vr).build();
    }

    @DELETE
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed("admin")
    public Response borrarVehiculo(@PathParam("id") Integer id){
        this.vehiculoService.borrarVehiculo(id);
        return Response.status(Response.Status.NO_CONTENT).build();
    }

    private VehiculoRepresentation construirLinks(VehiculoRepresentation vr){
        String self = this.uriInfo.getBaseUriBuilder().path(VehiculoResource.class).path(String.valueOf(vr.id))
        .build(null).toString();
        vr.links = List.of(new LinkDto(self, "self"));
        return vr;
    }
}
