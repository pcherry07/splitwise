package repository;

import java.util.*;

import model.Group;

public class InMemoryGroupRepository implements GroupRepository {
	private final Map<String, Group> store = new HashMap<>();

	public Optional<Group> findById(String id) {
		return Optional.ofNullable(store.get(id));
	}

	@Override
	public void save(Group g) {
		store.put(g.getId(), g);
	}
}
