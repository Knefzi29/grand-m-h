public class App {
    public static void main(String[] args) throws Exception {
        ustensile [] us =new ustensile[5];
        us[0]= new assiettecarre(17.5, 2001);
        us[1]= new assietteronde(3.5, 2003);
        us[2]= new cuiller(10.5, 2015);
        us[3]= new assietteronde(6.5, 2016);
        us[4]= new cuiller(11.7, 2017);
        afficherCuilleres(us);
        afficherSurface(us);
        afficherValeur(us);
       
    }
    
     public static void afficherCuilleres(ustensile [] us){
            int c=0;
            for(int i=0;i<5;i++){
                if (us[i] instanceof cuiller) {
                    c++;   
                }
                
            }
            System.out.println(c);
        }
    public static void afficherSurface(ustensile [] us){
        double s=0;
        for(int i=0;i<5;i++){
            if(us[i] instanceof assiettecarre || us[i] instanceof assietteronde){
                s+=((assiette)us[i]).calculerSurface();
            }
        }
        System.out.println(s);
    }
    public static void afficherValeur(ustensile [] us){
        double vl=0;
        for(int i=0;i<5;i++){
            vl+=us[i].calculerValeur();
        }
        System.out.println(vl);
    }

}
