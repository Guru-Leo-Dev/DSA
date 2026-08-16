package random;
import java.util.ArrayList;
import java.util.List;

class WinnerSquareGameSolution {

	boolean canAliceWon(List<Integer> squares, int m) {
		if (m == 0) {
			return false;
		}
		for (int square : squares) {
			int remain = Math.subtractExact(m, square);
			if (square > m) {
				break;
			}
			// If this move leaves the opponent in a losing position,
			// current player wins.
			if (!canAliceWon(squares, remain)) {
				return true;
			}
		}
		return false;
	}
	boolean winnerSquareGame(int n) {
		List<Integer> squares = new ArrayList<>();
		int square = 0;
		for (int i = 1; i <= n; i++) {
			square = i * i;
			if (square <= n) {
				squares.add(square);
			}
		}
		return canAliceWon(squares, n);
	}
}
public class WinnerSquareGame {

	public static void main(String[] args) {
		WinnerSquareGameSolution sol = new WinnerSquareGameSolution();
		for (int i = 0; i < 16; i++) {
			System.out.println("Did Alice win or not for " + i + " : " + sol.winnerSquareGame(i));
		}
		int n = 5;
		System.out.println("Did Alice win or not for " + n + " : " + sol.winnerSquareGame(n));

	}
}
