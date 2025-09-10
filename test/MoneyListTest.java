import java.util.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MoneyListTest {

    Money m12CHF,m14CHF,m14CHFb,m14EUR,m30DOL;
    MoneyList b,v;
    ArrayList<Money> ml;

    @BeforeEach
    public void setUp() {
        ml = new ArrayList<Money>();
        m12CHF= new Money(12, "CHF");
        m14CHF= new Money(14, "CHF");
        m14CHFb= new Money(14, "CHF");
        m14EUR= new Money(14, "EUR");
        m30DOL= new Money(30, "DOL");
        System.out.println("setUp");
    }


    @Test
    public void testAjouterSomme () { // test de la méthode ajouterSomme de MoneyList
        b=new MoneyList();
        try{
            b.ajouterSomme(m14EUR);
            b.ajouterSomme(m12CHF); 			 // b contient 14 EUR - 12 CHF
            b.ajouterSomme(new Money(20,"EUR")); //Ajout d'un montant à une devise présente dans b
            assertEquals(new Money(34,"EUR"), b.getList().get(0));
            assertEquals(new Money(12,"CHF"), b.getList().get(1));
            b.ajouterSomme(m30DOL); 			 //Ajout d'un montant pour une devise non présente dans b
            assertEquals(new Money(30,"DOL"), b.getList().get(2));
        } catch(Exception e){System.out.println("pb dans AjouterSomme");}
    }


    @Test
    public void testEquals () { // Test de la méthode equals de MoneyList
        b=new MoneyList();
        v=new MoneyList();
        try{
            b.ajouterSomme(m14EUR);
            b.ajouterSomme(m12CHF);
            b.ajouterSomme(m30DOL); //Création de b avec 14 EUR - 12 CHF - 30 DOL

            v.ajouterSomme(m30DOL);
            v.ajouterSomme(new Money(14,"EUR")); //Création de v avec 30 DOL - 14 EUR
            assertNotEquals(b, v); // b contient les valeurs de v mais il manque une valeur (12 CHF) de b dans v

            v.ajouterSomme(new Money(12,"CHF"));
            assertEquals(b, v); // b et v sont égaux

            v.ajouterSomme(m12CHF);
            assertNotEquals(b, v);

            b.ajouterSomme(m12CHF);
            assertEquals(b, v);

            v.ajouterSomme(new Money(15,"YEN"));
            assertNotEquals(b, v);

        } catch(Exception e){System.out.println("pb dans equals");}
    }
}