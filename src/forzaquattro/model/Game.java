package forzaquattro.model;

import forzaquattro.utils.MoveException;

/**
 * this model holds game logic and data.
 */
public class Game {

    private Board board;
    private GameType type;

    /**
     *  Create a new game player vs player.
     * @param col - max board column.
     * @param row - max board row.
     * @param gametype - gametype.
     * @deprecated - .
     */
    public Game(final int col, final int row, final GameType gametype) {
        this.board = new BoardImpl(row, col);
        this.type = gametype;
    }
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
     * @deprecated - use addpiece
     */
    public int setMove(final int col, final PlayerPiece piece) throws MoveException {
        return this.board.addmove(col, piece);
    }

    /**
     * {@inheritDoc}
     */
    public PiecePos addpiece(final int col, final PlayerPiece piece) throws MoveException {
        return this.board.droppiece(col, piece);
    }

    /**
     * board row size.
     * @return - number.
     */
    public int boardRowSize() {
        return this.board.rowSize();
    }

    /**
     * board column size.
     * @return - number.
     */
    public int boardColumnSize() {
        return this.board.colSize();
    }
}
