package forzaquattro.model;
import forzaquattro.utils.Utility;;

public class Game {

    private Board board;
    private GameType type;
    private Player computer;
    private Player currPlayer;
    private Player hp1;
    private Player hp2;

    /**
     *  Create a new game player vs player.
     * @param col - max board column.
     * @param row - max board row.
     * @param h1  - human player 1.
     * @param h2 - human player 2.
     */
    public Game(final int col, final int row, final Player h1, final Player h2) {
        this.board = new BoardImpl(row, col);
        this.hp1 = h1;
        this.hp2 = h2;
        this.type = GameType.PvsP;
    }

    /**
     * Create new game human vs player.
     * @param col - max board column.
     * @param row - max board row.
     * @param h1  - human player 1.
     */
    public Game(final int col, final int row, final Player h1) {
        this.board = new BoardImpl(row, col);
        this.hp1 = h1;
        this.computer = PlayerFacotry.createPlayer(PlayerType.COMPUTER,
                        Utility.getOpponentPiece(h1.getPlayerColorPiece()), null);
        this.type = GameType.PvsC;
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
    public BoardState getCurrentGameState(){
        return this.board.boardState();
    }
}
