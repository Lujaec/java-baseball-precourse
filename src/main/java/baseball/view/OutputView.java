package baseball.view;

import baseball.model.GameResult;

public class OutputView {
	private static final String STRIKE_SUFFIX = "스트라이크";
	private static final String BALL_SUFFIX = "볼";
	private static final String NOTHING_MESSAGE = "낫싱";

	public static void printGameResult(GameResult result) {
		int strikes = result.getStrikes();
		int balls = result.getBalls();

		if (result.isThreeStrikes()) {
			printEndMessage();
			return;
		}

		if (result.isNothing()) {
			System.out.println(NOTHING_MESSAGE);
			return;
		}

		printStrikeAndBallMessage(strikes, balls);
	}

	private static void printStrikeAndBallMessage(int strikes, int balls) {
		if (strikes > 0) {
			System.out.print(strikes + STRIKE_SUFFIX + " ");
		}
		if (balls > 0) {
			System.out.print(balls + BALL_SUFFIX);
		}
		System.out.println();
	}

	public static void printEndMessage() {
		System.out.println("3개의 숫자를 모두 맞히셨습니다! 게임 끝");
		System.out.println("게임을 새로 시작하려면 1, 종료하려면 2를 입력하세요.");
	}
}
