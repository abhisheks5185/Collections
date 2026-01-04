public class Book {
    int id;
    String name;
    String publish;
    int quntity;

    public Book(int id,String name,String publish,int quntity){
        this.id=id;
        this.name=name;
        this.publish=publish;
        this.quntity=quntity;
    }

    public String toString(){
        return "ID : "+id+" Name : "+name+" Publish : "+publish+" Quntity : "+quntity;

    }
    
    
}
