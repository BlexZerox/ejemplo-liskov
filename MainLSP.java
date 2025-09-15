// Archivo: MainLSP.java
class Ave {
    public void volar() {
        System.out.println("El ave vuela");
    }
}

class Loro extends Ave {
    @Override
    public void volar() {
        System.out.println("El loro vuela feliz");
    }
}

class Avestruz extends Ave {
    // NO rompe Liskov: redefinimos el método de forma coherente
    @Override
    public void volar() {
        System.out.println("El avestruz no puede volar, pero corre rápido");
    }
}

public class MainLSP {
    public static void main(String[] args) {
        Ave ave1 = new Loro();
        Ave ave2 = new Avestruz();

        ave1.volar();
        ave2.volar();
    }
}
