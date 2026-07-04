package edu.steve.java_spring.service.location;

import edu.steve.java_spring.dao.LocationDao;
import edu.steve.java_spring.model.Location;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LocationServiceImpl implements LocationService {


    protected LocationDao locationDao;

    @Autowired
    public LocationServiceImpl(LocationDao locationDao) {
        this.locationDao = locationDao;
    }

    @Override
    public List<Location> findAllLocations() {
        return locationDao.findAll();
    }

    @Override
    public Location findLocationById(Integer id) {
        Optional<Location> location = locationDao.findById(id);
        return location.orElse(null);
    }

    @Override
    public Location createLocation(Location location) {
        return locationDao.save(location);
    }

    @Override
    public Location updateLocation(Integer id, Location location) {
        Location existingLocation = findLocationById(id);
        if (existingLocation != null) {
            existingLocation.setSite(location.getSite());
            existingLocation.setFloors(location.getFloors());
            existingLocation.setDepartment(location.getDepartment());
            return locationDao.save(existingLocation);
        }
        return null;
    }

    @Override
    public boolean deleteLocation(Integer id) {
        if (locationDao.existsById(id)) {
            locationDao.deleteById(id);
            return true;
        }
        return false;
    }
}

