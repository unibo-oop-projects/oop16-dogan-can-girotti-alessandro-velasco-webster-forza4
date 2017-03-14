package forzaquattro.model;

import java.util.List;

import forzaquattro.utils.MoveException;

/**
 * this model holds game logic and data.
 */
public class Game {

    private Board board;
    private GameType type;

    /**
     * Game Constructor for connect 4 variant.
     * @param gametype - define if Human vs Human or Human vs Computer.
     * @param gvariant - set different rule than standard base on game variant.
     */
    public Game(final GameType gametype, final GameVariant gvariant) {
        this.board = new BoardImpl(gvariant);
        this.type = gametype;
    }

    /**
     * get the game type.
     * @return - GameType [player vs player or player vs computer]
     */
    public GameType getCurrentGameType() {
        return this.type;
    }

    /**
     * Get the current game board state.
     * @return - Board.
     */
    public Board getCurrentBoard() {
        return this.board;
    }
    /**
     * {@inheritDoc}
     */
    public BoardState getCurrentGameState() {
        return this.board.boardState();
    }

    /**
     * {@inheritDoc}
     */
    public Move addpiece(final int col, final PlayerPiece piece) throws MoveException {
        return this.board.droppiece(col, piece);
    }

    /**
     * board row size.
     * @return - number.
     * @deprecated
     */
    public int boardRowSize() {
        return this.board.rowSize();
    }

    /**
     * board column size.
     * @return - number.
     * @deprecated
     */
    public int boardColumnSize() {
        return this.board.colSize();
    }

    /**
     * @return - List of winning moves.
     */
    public List<Move> winningPiecesPositions() {
        return this.board.winningPositions();
    }

    /**
     * @return - new int [] { boardRowSize, boardColumnSize }.
     */
    public int[] boardSize() {
        return this.board.size();
    }
}
