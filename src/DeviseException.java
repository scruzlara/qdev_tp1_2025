public class DeviseException extends Exception{
    private Money somme1, somme2;

    public DeviseException(Money s1,Money s2){
        this.somme1=s1;
        this.somme2=s2;
    }

    public String toString(){
        return "Devises différentes : " + somme1.getDevise()+" != "+somme2.getDevise();
    }
}
