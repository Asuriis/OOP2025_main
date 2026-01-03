public class Gift{
    
    String recipient;
    String name;
    String brand;
    int cost;

    public Gift(String recipient, String name, String brand, int cost){
        this.recipient = recipient;
        this.name = name;
        this.brand = brand;
        this.cost = cost;
    }

    public String getGift(){
        System.out.println("Recipient: " + this.recipient + ", Gift: " + this.name + ", Brand: " + this.brand + ", Cost:" + this.cost);
        return ("Recipient: " + this.recipient + ", Gift: " + this.name + ", Brand: " + this.brand + ", Cost:" + this.cost);
    }

    public void setRec(String recipient){
        this.recipient = recipient;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setBrand(String brand){
        this.brand = brand;
    }

    public void setCost(int cost){
        this.cost = cost;
    }
    
}