public class assietteronde extends assiette {
    private  double rayon;
    public assietteronde( double rayon,int annfb){
        super(annfb);
        this.rayon=rayon;
    }
    public void setar(double rayon){
        this.rayon=rayon;
    }
    public double getar(){
        return rayon;
    }
    public  double calculerValeur(){
        int ag=2025-getanf();
        if(ag>50){
            return 0;
        }
        else{
            return 5*(ag-50);
        }
    }
    public double calculerSurface(){
        return 3.14*rayon*rayon;
    }


}
