package run;

import dao.VisitDao;
import models.Visit;


public class Main {

    public static void main(String[] args) {

        Visit visita = new Visit("Antony Lacayo", "123", "lacayo@gmail.com", "DGarcia", "Reunion");

        VisitDao dao = new VisitDao();

        //dao.agregar(visita);
        dao.obtenerVisitas().forEach(System.out::println);



    }
}
