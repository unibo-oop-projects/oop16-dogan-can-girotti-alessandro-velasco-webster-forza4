package forzaquattro.model;

import forzaquattro.utils.MoveException;
import forzaquattro.utils.Utility;

/**
 * Connect 4 variant (Attenta) implementation.
 */
public class VarianteAttenta {

    private Board board;

    public VarianteAttenta(final Board original) {
        this.board = original.clone();
    }

    public Move validateLastMove() {
        Move move = board.getLastMove();
        PlayerPiece nextplayer = Utility.getOpponentPiece(Utility.convertCountToPlayerPiece(move.getValue()));
        BoardState state;
        Move newmove;
        // simulate opponent next move 
        for (int column = 0, colSize = board.size()[1]; column < colSize; column++)  {
            try {
                newmove = board.droppiece(column, nextplayer);
                state = board.boardState();
            } catch (MoveException e) {
                //ignore
            }
        }
        return null;
    }
}
