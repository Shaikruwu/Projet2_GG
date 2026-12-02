package org.example.projet2.rushhour;

/**
 * Énumération EnumDirection.
 * <p>
 * Contient les directions possibles pour un véhicule (horizontale et verticale).
 *
 * @author James Tran
 * @version 1.0
 * @since 2026
 */
public enum EnumDirection {
    H("H", 1, 0), V("V", 0, 1);

    private final String direction;
    private final int posX;
    private final int posY;

    EnumDirection(String direction, int posX, int posY) {
        this.direction = direction;
        this.posX = posX;
        this.posY = posY;
    }

    /**
     * Retourne l'direction du véhicule
     *
     * @return l'direction du véhicule en format String
     */
    public String getDirection() {
        return direction;
    }

    /**
     * Retourne la position horizontale du véhicule.
     *
     * @return la position horizontale du véhicule.
     */
    public int getPosX() {return posX;}

    /**
     * Retourne la position verticale du véhicule.
     *
     * @return la position verticale du véhicule.
     */
    public int getPosY() {
        return posY;
    }
}
