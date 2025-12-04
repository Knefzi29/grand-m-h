public class assiettecarre extends assiette {
    private double cote;
    public assiettecarre(double cote,int annfb){
        super(annfb);
        this.cote=cote;
    }
    public void setac(double  cote){
        this.cote=cote;
    }
    public double getac(){
        return cote;
    }
    public  double calculerValeur(){
        int ag=2025-getanf();
        if(ag>50){
            return 0;
        }
        else{
            return ag-50;
        }
    }
    public double calculerSurface(){
        return cote*cote;
    }

}
