package model;

public class Chambre {
    private int id;
    private String numero;
    private String type;
    private double prix;
    private int capacite;
    private String status;
    private String description;

    public Chambre() {}

    public int getId() { 
    	return id; 
    }
    
    public void setId(int id) { 
    	this.id = id; 
    }
    
    public String getNumero() { 
    	return numero; 
    }
    
    public void setNumero(String numero) { 
    	this.numero = numero; 
    }
    
    public String getType() { 
    	return type; 
    }
    
    public void setType(String type) { 
    	this.type = type; 
    }
    
    public double getPrix() { 
    	return prix; 
    }
    
    public void setPrix(double prix) { 
    	this.prix = prix; 
    }
    
    public int getCapacite() { 
    	return capacite; 
    }
    
    public void setCapacite(int capacite) { 
    	this.capacite = capacite; 
    }
    
    public String getStatus() { 
    	return status; 
    }
    
    public void setStatus(String status) { 
    	this.status = status; 
    }
    
    public String getDescription() { 
    	return description; 
    }
    public void setDescription(String description) { 
    	this.description = description; 
    }
}
