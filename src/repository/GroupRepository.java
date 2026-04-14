package repository;

import java.util.Optional;

import model.Group;
public interface GroupRepository {
	
	  Optional<Group> findById(String id);
	    void save(Group group);

}
