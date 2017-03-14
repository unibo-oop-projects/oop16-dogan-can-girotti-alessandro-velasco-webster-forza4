package forzaquattro.model;

import java.util.List;

import forzaquattro.utils.MoveException;
import forzaquattro.utils.Utility;

/**
 * this model holds game logic and data.
 */
public class Game {

    private Board board;
    private GameType type;
    private GameVariant variant;
    
    // viviani variant variables.
    private PlayerPiece firstMove;
    private BoardState firstMoveState;
    private int extraMoveOpponent = 0;

    /**
     * Game Constructor for connect 4 variant.
     * @param gametype - define if Human vs Human or Human vs Computer.
     * @param gvariant - set different rule than standard base on game variant.
     */
    public Game(final GameType gametype, final GameVariant gvariant) {
        this.board = new BoardImpl(gvariant);
        this.type = gametype;
        this.variant = gvariant;
        if (gvariant == GameVariant.Viviani) {
            this.extraMoveOpponent = 1;
            this.firstMove = null;
        }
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
        BoardState state;
        // viviani rules game state check.
        // if extraMoveOpponent is 0 it means other player already used is 2nd chance
        // to make a winning move. if other player succeed in making a winning move
        // game state is draw otherwise first player to move wins the game.
        if (variant == GameVariant.Viviani && this.extraMoveOpponent == 0) {
            int firstMoveValue = Utility.getColorPieceEquivalentInInt(this.firstMove);
            int oppValue = Utility.getColorPieceEquivalentInInt(Utility.getOpponentPiece(this.firstMove));
            BoardState stateRed = board.boardState(firstMoveValue);
            BoardState stateYellow = board.boardState(oppValue);
            if (stateRed == BoardState.REDWON && stateYellow == BoardState.YELLOWWON) {
                state = BoardState.DRAW;
            } else {
                state = stateRed;
            }
        } else {
            state = board.boardState(0);
            if (variant == GameVariant.Viviani && state != BoardState.STILL_PLAYING && state == firstMoveState) {
                this.extraMoveOpponent = 0;
                state = BoardState.STILL_PLAYING;
            }
        }
        return state;
    }

    /**
     * {@inheritDoc}
     */
    public Move addpiece(final int col, final PlayerPiece piece) throws MoveException {
        Move move = this.board.droppiece(col, piece);
        // save first move if variant is viviani.
        if (this.firstMove == null && this.variant == GameVariant.Viviani) {
            this.firstMove = piece;
            this.firstMoveState = Utility.playerBoardState(piece);
        }
        if (this.variant == GameVariant.Attenta) {
            Move newmove = attentaVariantCheck();
            if (newmove != null) {
                this.board.undoLastMove();
                return this.board.droppiece(newmove.getColIndex(), piece);
            }
        }
        return move;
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
    
    private Move attentaVariantCheck() {
        VariantAttenta attenta = new VariantAttenta(this.board);
        return attenta.validateLastMove();
    }
}
