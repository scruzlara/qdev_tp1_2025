import java.util.Objects;

public class Money {
/**
 * Exercice 1 - 1.1 à 1.4
 */

    /**
     * Le montant de l'objet Money
     *
     * @see Money#getMontant
     */
    private int montant;

    /**
     * La devise de l'objet Money
     *
     * @see Money#getDevise
     */
    private String devise;


    /**
     * Constructeur Money.
     * <p>
     * A la construction d'un objet Money, les attributs de cet objet sont initialisés avec les paramètres
     * </p>
     *
     * @param mon Le montant.
     * @param dev La devise.
     * @see Money#montant
     * @see Money#devise
     */
    public Money(int mon, String dev) {
        this.montant = mon;
        this.devise = dev;
    }


    /**
     * Retourne le montant.
     *
     * @return Le montant.
     * @see Money
     */
    public int getMontant() {
        return this.montant;
    }

    /**
     * Retourne la devise.
     *
     * @return La devise.
     * @see Money
     */
    public String getDevise() {
        return this.devise;
    }


    /**
     * Ajoute le montant de deux objet Money et en crée un autre qui aura la même devise.
     * Si la devise n'est pas identique, une exception est lancée
     *
     * @param m Objet Money à additionner à l'objet courant
     * @return un objet Money résultat de l'addition.
     * @throws DeviseException
     * @see Money
     */
    public Money add(Money m) throws DeviseException {
        if (!m.getDevise().equals(this.getDevise()))
            throw new DeviseException(m, this);
        else
            return new Money(this.getMontant() + m.getMontant(), this.getDevise());
    }


    /**
     * Test l'égalité entre deux instances de Money
     * en évaluant l'égalité des montants et devises
     *
     * @see java.lang.Object#equals(java.lang.Object)
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Money money = (Money) o;
        return montant == money.montant && Objects.equals(devise, money.devise);
    }

    @Override
    public int hashCode() {
        return Objects.hash(montant, devise);
    }

    /**
     * Permet l'affichage du montant et de la devise
     *
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString() {
        return "Money [montant=" + montant + ", devise=" + devise + "]";
    }
}
