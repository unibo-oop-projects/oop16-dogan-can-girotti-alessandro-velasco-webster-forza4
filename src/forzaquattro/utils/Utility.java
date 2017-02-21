package forzaquattro.utils;

import forzaquattro.model.PlayerPiece;

/**
 * holds method that can be shared with other methods/class.
 */
public final class Utility {

    private Utility() {
        super();
    }
    /**
     * 
     * @param piece - current player piece.
     * @return - opponent piece.
     */
    public static PlayerPiece getOpponentPiece(final PlayerPiece piece) {
        return (piece == PlayerPiece.RED ? PlayerPiece.YELLOW : PlayerPiece.RED);
    }

    /**
     * 
     * @param piece - current Piece.
     * @return - <code>Y</code> if playerpiece is equal to Yellow otherwise <code>R</code>.
     */
    public static String getColorPieceEquivalentInChar(final PlayerPiece piece) {
        return (piece == PlayerPiece.RED ? "R" : "Y");
    }

    /**
     * convert string into PlayerPiece.
     * @param c - Equivalent PlayerPiece in string
     * @return - PlayerPiece.
     */
    public static PlayerPiece convertCharIntoPlayerPiece(final String c) {
        return (c == "R" ? PlayerPiece.RED : PlayerPiece.YELLOW);
    }
}
