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
    public static int getColorPieceEquivalentInChar(final PlayerPiece piece) {
        return (piece == PlayerPiece.RED ? 1 : -1);
    }

    /**
     * convert string into PlayerPiece.
     * @param c - Equivalent PlayerPiece in string
     * @return - PlayerPiece.
     */
    public static PlayerPiece convertCountToPlayerPiece(final int c) {
        return (c == 4 ? PlayerPiece.RED : PlayerPiece.YELLOW);
    }
}
