package model;

public class User {
	
	  public User(String id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	  public String getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	  private final String id;
	    private final String name;

}
