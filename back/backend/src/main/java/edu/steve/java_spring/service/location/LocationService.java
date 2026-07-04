package edu.steve.java_spring.service.location;

import edu.steve.java_spring.model.Location;
import java.util.List;

public interface LocationService {
    List<Location> findAllLocations();
    Location findLocationById(Integer id);
    Location createLocation(Location location);
    Location updateLocation(Integer id, Location location);
    boolean deleteLocation(Integer id);
}

