package uce.edu.api.application;

import java.util.ArrayList;
import java.util.List;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.api.application.representation.VehiculoRepresentation;
import uce.edu.api.domain.Vehiculo;
import uce.edu.api.infraestructure.VehiculoRepository;

@ApplicationScoped
public class VehiculoService {
    @Inject
    VehiculoRepository vehiculoRepository;

    public List<VehiculoRepresentation> listarVehiculos(){
        List<VehiculoRepresentation> list = new ArrayList<>();
        for (Vehiculo veh:this.vehiculoRepository.listAll()){
            list.add(this.mapperToVR(veh));
        }
        return list;
    }

    @Transactional
    public void crearVehiculo(VehiculoRepresentation vr){
        this.vehiculoRepository.persist(this.mapperToVehiculo(vr));
    }

    @Transactional
    public void borrarVehiculo(Integer id){
        this.vehiculoRepository.deleteById(id.longValue());
    }

    private VehiculoRepresentation mapperToVR (Vehiculo veh){
        VehiculoRepresentation vr = new VehiculoRepresentation();
        vr.id = veh.id;
        vr.marca = veh.marca;
        vr.modelo = veh.modelo;
        vr.chasis = veh.chasis;
        vr.fechaMatricula = veh.fechaMatricula;
        vr.fechaFabricacion =veh.fechaFabricacion;
        return vr;
    }

    private Vehiculo mapperToVehiculo (VehiculoRepresentation vr){
        Vehiculo veh = new Vehiculo();
        veh.id = vr.id;
        veh.marca = vr.marca;
        veh.modelo = vr.modelo;
        veh.chasis = vr.chasis;
        veh.fechaMatricula = vr.fechaMatricula;
        veh.fechaFabricacion =vr.fechaFabricacion;
        return veh;
    }

}
