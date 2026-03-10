package metier;

import dao.IDao;

public class MetierImpl2 implements IMetier {

    private IDao dao;

    public void setDao(IDao dao) {
        this.dao = dao;
    }

    @Override
    public double calcul() {
        double t = dao.getData();
        double res = t * 3;
        return res;
    }
}