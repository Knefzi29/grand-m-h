public class cuiller extends ustensile {
    private double lon;
    public cuiller(double lon,int annfb){
        super(annfb);
        this.lon=lon;
    }
    public void setcu(double lon){
        this.lon=lon;
    }
    public double getcu(){
        return lon;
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

}
