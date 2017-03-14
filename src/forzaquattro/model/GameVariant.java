package forzaquattro.model;

/**
 * Game rules definition.
 */
public enum GameVariant {
    /**
     * Set game with standard rule. (H(6) x W(7)) board size.
     */
    C4,
    /**
     * Set game with 1st variant rule [connect 5 piece]. (H(7) x W(9)) board size.
     */
    C5,
    /**
     * Viviani connect 4 variant rule:
     * if player that move first made 4, the opponent has 1 more chance to connect 4 pieces.
     * if other player make 4 too the game will end draw.
     * (H(8) x W(8)) board size.
     * resources: 
     * http://www.pergioco.net/Giochi/GiochiDiTavoliere/Forza4/Forza4.htm
     * http://www.genovagioca.it/Giochi/Recensioni/Forza4Varianti.aspx.
     */
    Viviani,
    /**
     * Set game with standard rule. (H(6) x W(7)) board size.
     * resource:
     * http://www.genovagioca.it/Giochi/Recensioni/Forza4Varianti.aspx.
     */
    Attenta
}
