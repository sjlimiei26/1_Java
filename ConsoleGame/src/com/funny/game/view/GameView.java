package com.funny.game.view;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.funny.game.controller.GameController;
import static com.funny.game.utils.CommonUtils.*;

public class GameView {
	private GameController controller = new GameController();
	private Scanner sc = new Scanner(System.in);
	
	public GameView() {
		
	}

	public void mainMenu() {
		showTitle();
		showDescribe();
		
		while (true) {
			showMenu();
			int menu = inputInt("메뉴 번호 선택 >> ");
			
			switch (menu) {
			case 1:
				playNumberBaseball();
				break;
			case 2:
				playUpAndDown();
				break;
			case 3:
				playHangman();
				break;
			case 4:
				playBaskinRobbins31();
				break;
			case 5:
				playMonsterHunt();
				break;
			case 6:
				playVendingMachine();
				break;
			case 0:
				showLine("=");
				print("\t콘솔 게임을 종료합니다. 감사합니다!");
				showLine("=");
				sc.close();
				return;
			default:
				print("잘못된 번호입니다. 메뉴에 있는 번호를 입력해주세요.");
				break;
			}
		}
	}
	
	/**
	 * --------------------------------
	 */
	
	private void showTitle() {
		showLine("=");
		print("\t\tConsole Game\t\t");
		showLine("=");
	}
	
	private void showDescribe() {
		print("\t콘솔게임에 오신 여러분 환영합니다.");
		print("\t간단한 조작으로 게임을 진행할 수 있습니다.");
		print("\t아래 원하는 게임을 진행하고자 할 경우");
		print("\t해당 번호를 입력해주세요.");
	}
	
	private void showMenu() {
		showLine();
		
		print("[1] 숫자 야구");
		print("[2] 업 앤 다운");
		print("[3] 행맨");
		print("[4] 배스킨라빈스 31");
		print("[5] 몬스터 사냥");
		print("[6] 자판기 시뮬레이터");
		print("[0] 게임 종료");
		
		showLine();
	}
	
	/**
	 * ---------------- 게임별 화면 및 진행 ----------------
	 */
	
	private void playNumberBaseball() {
		String description = """
				1~9 사이의 서로 다른 3자리 숫자를 맞혀보세요! (기회 9회)
				
				- 같은 위치(인덱스)에 같은 숫자가 있으면 스트라이크 +1
				- 다른 위치에 같은 숫자가 있으면 볼 +1
				""";
		showGameHeader("숫자 야구", description);
		
		int[] answer = controller.generateBaseballAnswer();
		if (answer == null || answer.length != 3) {
			showNotice("숫자 야구 게임 로직이 아직 구현되지 않았습니다.");
			return;
		}
		
		final int maxAttempts = 9;
		int attempt = 0;
		
		while (attempt < maxAttempts) {
			print("\n[" + (attempt + 1) + " / " + maxAttempts + " 회차]");
			String input = inputString("서로 다른 3자리 숫자 입력 (포기: 0) >> ");
			
			if ("0".equals(input)) {
				print("게임을 포기했습니다. 정답은 " + formatBaseballDigits(answer) + " 입니다.");
				return;
			}
			
			int[] guess = parseBaseballGuess(input);
			if (guess == null) {
				print("1~9 사이의 서로 다른 숫자 3자리를 입력해주세요. (예: 123)");
				continue;
			}
			
			int[] result = controller.judgeBaseball(answer, guess);
			if (result == null || result.length != 2) {
				showNotice("숫자 야구 판정 로직이 아직 구현되지 않았습니다.");
				return;
			}
			
			attempt++;
			int strike = result[0];
			int ball = result[1];
			
			if (strike == 3) {
				showLine("*");
				print("홈런! " + attempt + "회 만에 정답(" + formatBaseballDigits(answer) + ")을 맞혔습니다!");
				showLine("*");
				return;
			} else if (strike == 0 && ball == 0) {
				print("결과 : OUT!");
			} else {
				print("결과 : " + strike + " 스트라이크, " + ball + " 볼");
			}
		}
		
		print("\n기회를 모두 소진했습니다. 정답은 " + formatBaseballDigits(answer) + " 입니다.");
	}
	
	private void playUpAndDown() {
		final int min = 1;
		final int max = 100;
		final int maxAttempts = 10;
		
		showGameHeader("업 앤 다운", min + " ~ " + max + " 사이의 숨겨진 숫자를 맞혀보세요! (기회 " + maxAttempts + "회)");
		
		int answer = controller.generateUpDownAnswer(min, max);
		if (answer < min || answer > max) {
			showNotice("업 앤 다운 게임 로직이 아직 구현되지 않았습니다.");
			return;
		}
		
		int attempt = 0;
		while (attempt < maxAttempts) {
			print("\n[" + (attempt + 1) + " / " + maxAttempts + " 회차]");
			int guess = inputInt(min + " ~ " + max + " 사이의 숫자 입력 (포기: 0) >> ");
			
			if (guess == 0) {
				print("게임을 포기했습니다. 정답은 " + answer + " 입니다.");
				return;
			}
			
			if (guess < min || guess > max) {
				print(min + " ~ " + max + " 범위의 숫자를 입력해주세요.");
				continue;
			}
			
			String result = controller.checkUpDown(answer, guess);
			if (result == null) {
				showNotice("업 앤 다운 판정 로직이 아직 구현되지 않았습니다.");
				return;
			}
			
			attempt++;
			if ("CORRECT".equalsIgnoreCase(result)) {
				showLine("*");
				print("정답입니다! " + attempt + "번 만에 숫자 " + answer + "을(를) 맞혔습니다!");
				showLine("*");
				return;
			} else if ("UP".equalsIgnoreCase(result)) {
				print("UP! 더 큰 숫자입니다.");
			} else if ("DOWN".equalsIgnoreCase(result)) {
				print("DOWN! 더 작은 숫자입니다.");
			} else {
				showNotice("판정 반환값은 UP, DOWN, CORRECT 중 하나여야 합니다.");
				return;
			}
		}
		
		print("\n기회를 모두 소진했습니다. 정답은 " + answer + " 입니다.");
	}
	
	private void playHangman() {
		showGameHeader("행맨", "알파벳을 한 글자씩 입력해 숨겨진 영단어를 완성하세요! (기회 6회)");
		
		String answer = controller.getRandomHangmanWord();
		if (answer == null || answer.isEmpty()) {
			showNotice("행맨 단어 선택 로직이 아직 구현되지 않았습니다.");
			return;
		}
		answer = answer.toUpperCase();
		
		char[] board = controller.createHangmanBoard(answer);
		if (board == null || board.length != answer.length()) {
			showNotice("행맨 보드 생성 로직이 아직 구현되지 않았습니다.");
			return;
		}
		
		int life = 6;
		List<Character> triedLetters = new ArrayList<>();
		
		while (life > 0) {
			showLine();
			print("단어     : " + formatHangmanBoard(board));
			print("남은 기회 : " + life + "회");
			print("입력 기록 : " + triedLetters);
			
			String input = inputString("알파벳 1글자 입력 (포기: 0) >> ").toUpperCase();
			if ("0".equals(input)) {
				print("게임을 포기했습니다. 정답 단어는 [" + answer + "] 입니다.");
				return;
			}
			
			if (input.length() != 1 || input.charAt(0) < 'A' || input.charAt(0) > 'Z') {
				print("영문 알파벳 1글자만 입력해주세요.");
				continue;
			}
			
			char letter = input.charAt(0);
			if (triedLetters.contains(letter)) {
				print("이미 입력한 알파벳입니다. 다른 알파벳을 입력해주세요.");
				continue;
			}
			
			triedLetters.add(letter);
			boolean hit = controller.checkHangmanLetter(answer, board, letter);
			
			if (hit) {
				print("'" + letter + "' 문자가 포함되어 있습니다!");
				if (controller.isHangmanClear(board)) {
					showLine("*");
					print("축하합니다! 정답 단어 [" + answer + "]을(를) 완성했습니다!");
					showLine("*");
					return;
				}
			} else {
				life--;
				print("'" + letter + "' 문자는 없습니다. 남은 기회 : " + life + "회");
			}
		}
		
		print("\n게임 오버! 정답 단어는 [" + answer + "] 입니다.");
	}
	
	private void playBaskinRobbins31() {
		showGameHeader("배스킨라빈스 31", "1~3개의 숫자를 번갈아 외치며, 31을 외치는 사람이 패배합니다!");
		
		final int goal = 31;
		int currentNumber = 0;
		
		while (currentNumber < goal) {
			// 플레이어 턴
			int playerCount = inputInt("\n외칠 숫자 개수 입력 (1 ~ 3, 포기: 0) >> ");
			if (playerCount == 0) {
				print("게임을 포기하고 메인 메뉴로 돌아갑니다.");
				return;
			}
			if (playerCount < 1 || playerCount > 3) {
				print("1, 2, 3 중 하나를 입력해주세요.");
				continue;
			}
			
			StringBuilder playerNumbers = new StringBuilder("플레이어 : ");
			for (int i = 0; i < playerCount && currentNumber < goal; i++) {
				currentNumber++;
				playerNumbers.append(currentNumber).append(" ");
			}
			print(playerNumbers.toString().trim());
			
			if (controller.isBR31GameOver(currentNumber)) {
				showLine("*");
				print("31을 외쳤습니다! 플레이어 패배...");
				showLine("*");
				return;
			}
			if (currentNumber >= goal) {
				showNotice("게임 종료 판정 로직(isBR31GameOver)이 아직 구현되지 않았습니다.");
				return;
			}
			
			// 컴퓨터 턴
			int computerCount = controller.getComputerBR31Count(currentNumber);
			if (computerCount < 1 || computerCount > 3) {
				showNotice("컴퓨터 턴 로직(getComputerBR31Count)이 아직 구현되지 않았습니다.");
				return;
			}
			
			StringBuilder computerNumbers = new StringBuilder("컴퓨터   : ");
			for (int i = 0; i < computerCount && currentNumber < goal; i++) {
				currentNumber++;
				computerNumbers.append(currentNumber).append(" ");
			}
			print(computerNumbers.toString().trim());
			
			if (controller.isBR31GameOver(currentNumber)) {
				showLine("*");
				print("컴퓨터가 31을 외쳤습니다! 플레이어 승리!");
				showLine("*");
				return;
			}
			if (currentNumber >= goal) {
				showNotice("게임 종료 판정 로직(isBR31GameOver)이 아직 구현되지 않았습니다.");
				return;
			}
		}
	}
	
	private void playMonsterHunt() {
		showGameHeader("몬스터 사냥", "야생의 몬스터를 물리치세요!");
		
		String monsterName = controller.getRandomMonsterName();
		if (monsterName == null || monsterName.isEmpty()) {
			showNotice("몬스터 사냥 게임 로직이 아직 구현되지 않았습니다.");
			return;
		}
		
		int monsterMaxHp = controller.getMonsterMaxHp(monsterName);
		int monsterAtk = controller.getMonsterAttack(monsterName);
		if (monsterMaxHp <= 0 || monsterAtk <= 0) {
			showNotice("몬스터 능력치 설정 로직이 아직 구현되지 않았습니다.");
			return;
		}
		
		final int playerMaxHp = 100;
		final int playerBaseAtk = 20;
		int playerHp = playerMaxHp;
		int potions = 3;
		int monsterHp = monsterMaxHp;
		
		print("\n야생의 [" + monsterName + "]이(가) 나타났습니다!");
		
		while (playerHp > 0 && monsterHp > 0) {
			showLine();
			print("[플레이어] HP : " + playerHp + " / " + playerMaxHp + " | 공격력 : " + playerBaseAtk + " | 포션 : " + potions + "개");
			print("[" + monsterName + "] HP : " + monsterHp + " / " + monsterMaxHp + " | 공격력 : " + monsterAtk);
			showLine();
			print("[1] 공격  [2] 방어  [3] 포션 사용  [4] 도망치기");
			
			int action = inputInt("행동 선택 >> ");
			boolean isDefending = false;
			
			switch (action) {
			case 1:
				int playerDamage = controller.calculatePlayerDamage(playerBaseAtk);
				monsterHp = Math.max(0, monsterHp - playerDamage);
				print("플레이어의 공격! [" + monsterName + "]에게 " + playerDamage + "의 데미지를 입혔습니다!");
				break;
			case 2:
				isDefending = true;
				print("방어 태세를 갖췄습니다! 이번 턴 받는 피해가 감소합니다.");
				break;
			case 3:
				if (potions <= 0) {
					print("남은 포션이 없습니다!");
					continue;
				}
				int healedHp = controller.usePotion(playerHp, playerMaxHp);
				int recovered = healedHp - playerHp;
				playerHp = healedHp;
				potions--;
				print("포션을 사용해 HP를 " + recovered + " 회복했습니다! (현재 HP : " + playerHp + "/" + playerMaxHp + ")");
				break;
			case 4:
				if (controller.tryEscape()) {
					print("전투에서 무사히 도망쳤습니다!");
					return;
				}
				print("도망치는데 실패했습니다!");
				break;
			default:
				print("1 ~ 4 사이의 번호를 입력해주세요.");
				continue;
			}
			
			if (monsterHp <= 0) {
				showLine("*");
				print("[" + monsterName + "]을(를) 물리쳤습니다! 승리!");
				showLine("*");
				return;
			}
			
			int monsterDamage = controller.calculateMonsterDamage(monsterAtk, isDefending);
			playerHp = Math.max(0, playerHp - monsterDamage);
			print("[" + monsterName + "]의 공격! 플레이어가 " + monsterDamage + "의 데미지를 입었습니다!");
		}
		
		print("\n플레이어가 쓰러졌습니다... 패배!");
	}
	
	private void playVendingMachine() {
		showGameHeader("자판기 시뮬레이터", "금액을 투입하고 원하는 음료를 구매해보세요!");
		
		String[] names = controller.getDrinkNames();
		int[] prices = controller.getDrinkPrices();
		int[] stocks = controller.getDrinkStocks();
		
		if (names == null || prices == null || stocks == null
				|| names.length == 0
				|| names.length != prices.length
				|| names.length != stocks.length) {
			showNotice("자판기 초기 상품 설정 로직이 아직 구현되지 않았습니다.");
			return;
		}
		
		final int[] changeUnits = { 5000, 1000, 500, 100 };
		int balance = 0;
		
		while (true) {
			showLine();
			print("\t\t[ 판매 음료 목록 ]");
			for (int i = 0; i < names.length; i++) {
				String stockStatus = (stocks[i] > 0) ? ("재고 : " + stocks[i] + "개") : "품절";
				print("[" + (i + 1) + "] " + names[i] + " - " + prices[i] + "원 (" + stockStatus + ")");
			}
			showLine();
			print("현재 잔액 : " + balance + "원");
			print("[1] 금액 투입  [2] 음료 구매  [3] 잔돈 반환 및 종료");
			
			int action = inputInt("메뉴 선택 >> ");
			switch (action) {
			case 1:
				int amount = inputInt("투입할 금액 입력 (원) >> ");
				int updatedBalance = controller.insertMoney(balance, amount);
				if (updatedBalance > balance) {
					balance = updatedBalance;
					print(amount + "원이 투입되었습니다. (현재 잔액 : " + balance + "원)");
				} else {
					print("유효한 금액을 입력해주세요.");
				}
				break;
			case 2:
				int drinkChoice = inputInt("구매할 음료 번호 입력 >> ");
				int drinkIndex = drinkChoice - 1;
				int result = controller.buyDrink(balance, prices, stocks, drinkIndex);
				if (result >= 0) {
					balance = result;
					print("[" + names[drinkIndex] + "] 음료가 나왔습니다! (남은 잔액 : " + balance + "원)");
				} else if (result == -1) {
					print("선택하신 음료는 품절되었습니다.");
				} else if (result == -2) {
					print("잔액이 부족합니다. 금액을 더 투입해주세요.");
				} else {
					print("잘못된 음료 번호입니다.");
				}
				break;
			case 3:
				if (balance > 0) {
					print("\n총 " + balance + "원의 잔돈을 반환합니다.");
					int[] changeCounts = controller.calculateChange(balance, changeUnits);
					if (changeCounts != null && changeCounts.length == changeUnits.length) {
						int accounted = 0;
						for (int i = 0; i < changeUnits.length; i++) {
							if (changeCounts[i] > 0) {
								print(" - " + changeUnits[i] + "원 : " + changeCounts[i] + "개");
								accounted += changeUnits[i] * changeCounts[i];
							}
						}
						if (balance > accounted) {
							print(" - 기타 잔액 : " + (balance - accounted) + "원");
						}
					} else {
						showNotice("잔돈 계산 로직(calculateChange)이 아직 구현되지 않았습니다.");
					}
				} else {
					print("\n반환할 잔돈이 없습니다.");
				}
				print("자판기 시뮬레이터를 종료합니다.");
				return;
			default:
				print("1 ~ 3 사이의 번호를 입력해주세요.");
				break;
			}
		}
	}
	
	/**
	 * ---------------- 공통 입출력 헬퍼 ----------------
	 */
	
	private void showGameHeader(String gameTitle, String description) {
		print("");
		showLine("=");
		print("\t\t[ " + gameTitle + " ]");
		showLine("=");
		print(description);
	}
	
	private void showNotice(String message) {
		print("");
		showLine("!");
		print("  ※ [안내] " + message + " ※");
		showLine("!");
		print("");
	}
	
	private int inputInt(String prompt) {
		while (true) {
			System.out.print(prompt);
			String input = sc.nextLine().trim();
			try {
				return Integer.parseInt(input);
			} catch (NumberFormatException e) {
				print("숫자만 입력해주세요.");
			}
		}
	}
	
	private String inputString(String prompt) {
		System.out.print(prompt);
		return sc.nextLine().trim();
	}
	
	private int[] parseBaseballGuess(String input) {
		if (input.length() != 3) {
			return null;
		}
		int[] digits = new int[3];
		for (int i = 0; i < 3; i++) {
			char ch = input.charAt(i);
			if (ch < '1' || ch > '9') {
				return null;
			}
			digits[i] = ch - '0';
		}
		if (digits[0] == digits[1] || digits[1] == digits[2] || digits[0] == digits[2]) {
			return null;
		}
		return digits;
	}
	
	private String formatBaseballDigits(int[] digits) {
		return "" + digits[0] + digits[1] + digits[2];
	}
	
	private String formatHangmanBoard(char[] board) {
		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < board.length; i++) {
			if (i > 0) {
				sb.append(' ');
			}
			sb.append(board[i]);
		}
		return sb.toString();
	}
	
}
