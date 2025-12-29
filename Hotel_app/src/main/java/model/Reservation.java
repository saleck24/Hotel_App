package model;

import java.sql.Date;

public class Reservation {
	
	private int id;
    private int userId;
    private int chambreId;
    private Date dateDebut;
    private Date dateFin;
    private String statut;
    private double total;
    private String clientNom;
    private String clientEmail;
    
    private String chambreNumero;
    private String chambreType;
    private boolean hasFeedback;

    public boolean isHasFeedback() {
        return hasFeedback;
    }

    public void setHasFeedback(boolean hasFeedback) {
        this.hasFeedback = hasFeedback;
    }
    public Reservation() {}
    
    
    public int getId() { 
    	return id; 
    }
    
    public void setId(int id) { 
    	this.id = id; 
    }
    public double getTotal() { 
    	return total; 
    }
    
    public void setTotal(double total) { 
    	this.total = total; 
    }
    
    public int getUserId() { 
    	return userId; 
    }
    
    public void setUserId(int userId) { 
    	this.userId = userId; 
    }
    public int getChambreId() { 
    	return chambreId; 
    }
    
    public void setChambreId(int chambreId) { 
    	this.chambreId = chambreId; 
    }
    
    public Date getDateDebut() { 
    	return dateDebut; 
    }
    
    public void setDateDebut(Date dateDebut) { 
    	this.dateDebut = dateDebut; 
    }
    public Date getDateFin() { 
    	return dateFin; 
    }
    
    public void setDateFin(Date dateFin) { 
    	this.dateFin = dateFin; 
    }
    public String getStatut() { 
    	return statut; 
    }
    
    public void setStatut(String statut) { 
    	this.statut = statut; 
    }
    

    public String getChambreNumero() { 
    	return chambreNumero;
    }
    
    public void setChambreNumero(String chambreNumero) { 
    	this.chambreNumero = chambreNumero; 
    }

    public String getChambreType() { 
    	return chambreType; 
    }
    public void setChambreType(String chambreType) { 
    	this.chambreType = chambreType; 
    }
    public String getClientNom() {
        return clientNom;
    }

    public void setClientNom(String clientNom) {
        this.clientNom = clientNom;
    }

    public String getClientEmail() {
        return clientEmail;
    }

    public void setClientEmail(String clientEmail) {
        this.clientEmail = clientEmail;
    }

}
