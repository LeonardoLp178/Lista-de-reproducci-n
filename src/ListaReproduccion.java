public class ListaReproduccion {
    private Nodo head;

    public void add(String name,int duration){
        Nodo newNodo = new Nodo (name, duration);
        if(head==null){
            head=newNodo;
            return;
        }
        Nodo current=head;
        while (current.next!=null){
            current=current.next;
        }
        current.next=newNodo;
    }
    public void printPlayList(){
        Nodo current=head;
        while (current!=null) {
            System.out.println("Cancion:");
            System.out.println(current.name + " " + current.duration + "s");
            current=current.next;
        }
    }
    public int duration(){
        int total = 0;
        Nodo current = head;
        while(current !=null){
            total = total + current.duration;
            current = current.next;
        }
        return total;
    }
}