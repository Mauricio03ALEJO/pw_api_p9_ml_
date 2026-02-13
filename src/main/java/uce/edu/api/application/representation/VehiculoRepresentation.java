package uce.edu.api.application.representation;

import java.sql.Date;
import java.util.List;

public class VehiculoRepresentation {
    public Integer id;
    public String marca;
    public String modelo;
    public String chasis;
    public Date fechaMatricula;
    public Date fechaFabricacion;

    public List<LinkDto> links;
}
