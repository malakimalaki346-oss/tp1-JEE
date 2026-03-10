package presentation;

import dao.IDao;
import metier.IMetier;

import java.io.BufferedReader;
import java.io.FileReader;

public class Presentation2 {
    public static void main(String[] args) {

        try {

            BufferedReader br = new BufferedReader(new FileReader("config.txt"));

            // lire le nom de la classe DAO
            String daoClassName = br.readLine();

            Class cDao = Class.forName(daoClassName);
            IDao dao = (IDao) cDao.getDeclaredConstructor().newInstance();

            // lire le nom de la classe Metier
            String metierClassName = br.readLine();

            Class cMetier = Class.forName(metierClassName);
            IMetier metier = (IMetier) cMetier.getDeclaredConstructor().newInstance();

            // injection de dépendance
            cMetier.getMethod("setDao", IDao.class).invoke(metier, dao);

            // affichage du résultat
            System.out.println("Resultat = " + metier.calcul());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}