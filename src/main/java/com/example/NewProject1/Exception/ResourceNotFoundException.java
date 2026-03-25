package com.example.NewProject1.Exception;

public class ResourceNotFoundException extends RuntimeException {

    String resource;
    int id;
    public String getResource() {
        return resource;
    }
    public void setResource(String resource) {
        this.resource = resource;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public ResourceNotFoundException(String resource, int id) {
        super(String.format( "Data Not found with Id %s in %d",resource,id));
        this.resource = resource;
        this.id = id;
    }
    
    

}
