public class Nodo {
    String name;
    int duration;
    Nodo next;

    public Nodo(String name, int duration){
        this.name=name;
        this.duration=duration;
        this.next=null;
    }
}