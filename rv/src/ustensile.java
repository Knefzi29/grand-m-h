public abstract class ustensile {
    private int annfb;
    public ustensile(int annfb){
        this.annfb=annfb;
    }
    public void setanf(int annfb){
        this.annfb=annfb;
    }
    public int getanf(){
        return annfb;
    }
    public abstract double calculerValeur();


}
