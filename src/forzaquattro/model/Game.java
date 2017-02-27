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
     */
    public Game(final int col, final int row, final GameType gametype) {
        this.board = new BoardImpl(row, col);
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
    public int setMove(final int col, final PlayerPiece piece) throws MoveException {
        return this.board.addmove(col, piece);
    }
}
