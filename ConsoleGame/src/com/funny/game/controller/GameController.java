package com.funny.game.controller;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * 콘솔 게임의 실제 핵심 로직을 담당하는 컨트롤러 클래스.
 * 각 메소드 상단의 주석(요구사항, 파라미터, 반환값)을 참고하여 구현하세요.
 */
public class GameController {

	// =========================================================================
	// [1] 숫자 야구 (Number Baseball)
	// =========================================================================

	/**
	 * 숫자 야구의 정답 숫자 3개를 생성합니다.
	 *
	 * [구현 가이드]
	 * 1. 길이가 3인 int 배열을 생성합니다.
	 * 2. 1 ~ 9 사이의 랜덤한 정수를 중복 없이 3개 뽑아 배열에 저장합니다.
	 *    (Math.random() 또는 java.util.Random 활용)
	 * 3. 생성된 배열을 반환합니다.
	 *
	 * @return 중복 없는 1~9 사이의 정수 3개가 담긴 배열 (예: {3, 7, 1})
	 */
	public int[] generateBaseballAnswer() {
		// TODO: 중복 없는 1~9 사이의 숫자 3개를 생성하여 반환하세요.
		int[] balls = new int[3];
		
		for (int i=0; i<balls.length; i++) {
			balls[i] = (int)(Math.random() * 9 + 1);
		}
				
		return balls;
	}

	/**
	 * 정답 배열과 사용자가 입력한 배열을 비교하여 스트라이크와 볼 개수를 판정합니다.
	 *
	 * [구현 가이드]
	 * 1. 길이가 2인 int 배열을 생성합니다. (result[0]: 스트라이크 수, result[1]: 볼 수)
	 * 2. answer와 guess를 비교합니다.
	 *    - 같은 위치(인덱스)에 같은 숫자가 있으면 스트라이크 +1
	 *    - 다른 위치에 같은 숫자가 있으면 볼 +1
	 * 3. 결과 배열을 반환합니다.
	 *
	 * @param answer 컴퓨터가 생성한 정답 배열 (길이 3)
	 * @param guess  사용자가 입력한 추측 배열 (길이 3)
	 * @return {스트라이크 개수, 볼 개수} 형태의 길이 2 배열
	 */
	public int[] judgeBaseball(int[] answer, int[] guess) {
		// TODO: 스트라이크와 볼 개수를 계산하여 {strike, ball} 배열로 반환하세요.
		if (answer == null || guess == null) return null;
		if (answer.length != guess.length) return null;
		
		
		int[] result = new int[2];
		
		for (int i=0; i<guess.length; i++) {
			for(int j=0; j<answer.length; j++) {
				if (guess[i] == answer[j]) {
					if (i == j) result[0]++;
					else result[1]++;
					break;
				}
			}
		}
		
		return result;
	}

	// =========================================================================
	// [2] 업 앤 다운 (Up & Down)
	// =========================================================================

	/**
	 * 업 앤 다운 게임의 정답 숫자를 생성합니다.
	 *
	 * [구현 가이드]
	 * 1. min 이상 max 이하 범위의 랜덤한 정수를 생성하여 반환합니다.
	 *    (공식 참고: (int)(Math.random() * (max - min + 1)) + min)
	 *
	 * @param min 최솟값 (포함, 예: 1)
	 * @param max 최댓값 (포함, 예: 100)
	 * @return min ~ max 사이의 랜덤 정수
	 */
	public int generateUpDownAnswer(int min, int max) {
		// TODO: min ~ max 범위의 랜덤 정수를 반환하세요.
		return (int)(Math.random() * (max - min + 1)) + min;
	}

	/**
	 * 정답과 사용자의 입력값을 비교하여 UP / DOWN / CORRECT 결과를 반환합니다.
	 *
	 * [구현 가이드]
	 * 1. guess < answer 이면 "UP" 반환 (정답이 더 큼)
	 * 2. guess > answer 이면 "DOWN" 반환 (정답이 더 작음)
	 * 3. guess == answer 이면 "CORRECT" 반환 (정답)
	 *
	 * @param answer 컴퓨터가 정한 정답 숫자
	 * @param guess  사용자가 입력한 숫자
	 * @return "UP", "DOWN", "CORRECT" 중 하나
	 */
	public String checkUpDown(int answer, int guess) {
		// TODO: answer와 guess를 비교해 "UP", "DOWN", "CORRECT" 중 하나를 반환하세요.
		if (guess < answer) return "UP";
		else if (guess > answer) return "DOWN";
		else return "CORRECT";
	}

	// =========================================================================
	// [3] 행맨 (Hangman)
	// =========================================================================

	/**
	 * 행맨 게임에서 사용할 영단어를 랜덤으로 하나 선택합니다.
	 *
	 * [구현 가이드]
	 * 1. 영단어 목록(String 배열)을 준비합니다.
	 *    (예: {"JAVA", "CONSOLE", "PROGRAM", "COMPUTER", "KEYBOARD", "DEVELOPER"})
	 * 2. 배열에서 랜덤한 인덱스를 선택해 해당 단어를 대문자로 반환합니다.
	 *
	 * @return 랜덤으로 선택된 대문자 영단어
	 */
	public String getRandomHangmanWord() {
		// TODO: 영단어 목록 중 하나를 랜덤으로 선택하여 대문자 문자열로 반환하세요.
		String[] words = {"JAVA", "CONSOLE", "PROGRAM", "COMPUTER", "KEYBOARD", "DEVELOPER"};
		
		int pick = (int)(Math.random() * words.length);
		
		return words[pick];
	}

	/**
	 * 정답 단어 길이에 맞춰 '_' 문자로 채워진 초기 행맨 보드를 생성합니다.
	 *
	 * [구현 가이드]
	 * 1. answer.length() 크기의 char 배열을 생성합니다.
	 * 2. 모든 요소를 '_' 문자로 초기화합니다. (반복문 또는 Arrays.fill 활용)
	 * 3. 생성된 배열을 반환합니다.
	 *
	 * @param answer 정답 영단어
	 * @return '_'로 채워진 char 배열
	 */
	public char[] createHangmanBoard(String answer) {
		// TODO: answer 길이만큼 '_'로 채운 char 배열을 반환하세요.
		char[] showAnswer = new char[answer.length()];
		Arrays.fill(showAnswer, '_');
		return showAnswer;
	}

	/**
	 * 사용자가 입력한 알파벳이 정답에 포함되어 있는지 확인하고, 보드를 갱신합니다.
	 *
	 * [구현 가이드]
	 * 1. answer의 각 문자를 순회하며 letter와 일치하는지 확인합니다.
	 * 2. 일치하는 위치가 있으면 board[i] = letter 로 갱신하고, 적중 여부를 true로 기록합니다.
	 * 3. 하나 이상 일치했다면 true, 하나도 없으면 false를 반환합니다.
	 *
	 * @param answer 정답 영단어 (대문자)
	 * @param board  현재 게임 보드 (일치하는 위치에 문자를 직접 채워 넣음)
	 * @param letter 사용자가 입력한 알파벳 1글자 (대문자)
	 * @return 정답에 해당 알파벳이 포함되어 있으면 true, 아니면 false
	 */
	public boolean checkHangmanLetter(String answer, char[] board, char letter) {
		// TODO: answer에 letter가 있으면 board를 갱신하고 true, 없으면 false를 반환하세요.
		int idx = answer.indexOf(letter);
		
		if (idx == -1) return false;
		
		board[idx] = letter;
		return true;
	}

	/**
	 * 행맨 단어를 모두 맞혔는지(클리어 여부) 확인합니다.
	 *
	 * [구현 가이드]
	 * 1. board 배열을 순회하며 '_' 문자가 남아있는지 확인합니다.
	 * 2. '_'가 하나라도 남아있으면 false, 모두 채워졌으면 true를 반환합니다.
	 *
	 * @param board 현재 게임 보드
	 * @return 모든 글자를 맞혔으면 true, 아직 '_'가 남아있으면 false
	 */
	public boolean isHangmanClear(char[] board) {
		// TODO: board에 '_'가 남아있지 않으면 true, 남아있으면 false를 반환하세요.
		return new String(board).indexOf("_") == -1;
	}

	// =========================================================================
	// [4] 배스킨라빈스 31 (Baskin Robbins 31)
	// =========================================================================

	/**
	 * 컴퓨터가 이번 턴에 외칠 숫자의 개수(1 ~ 3)를 결정합니다.
	 *
	 * [구현 가이드]
	 * 1. 기본적으로 1 ~ 3 사이의 랜덤 정수를 반환합니다.
	 * 2. (선택 심화) 31을 피하기 위해 currentNumber가 28, 29, 30일 때
	 *    30까지 맞출 수 있는 개수를 반환하거나, 필승 전략 (30 - currentNumber) % 4 를 적용할 수도 있습니다.
	 *
	 * @param currentNumber 현재까지 불린 마지막 숫자 (0 ~ 30)
	 * @return 컴퓨터가 부를 숫자 개수 (1, 2, 3 중 하나)
	 */
	public int getComputerBR31Count(int currentNumber) {
		// TODO: 컴퓨터가 부를 숫자 개수(1 ~ 3)를 결정하여 반환하세요.
		if (currentNumber >= 28 && currentNumber < 30) {
			return (30 - currentNumber) % 4;
		}
		
		return (int)(Math.random() * 3) + 1;
	}

	/**
	 * 현재 숫자가 31 이상에 도달하여 게임이 종료되었는지 판별합니다.
	 *
	 * [구현 가이드]
	 * 1. currentNumber가 31 이상이면 true, 31 미만이면 false를 반환합니다.
	 *
	 * @param currentNumber 현재까지 불린 마지막 숫자
	 * @return 31 이상이면 true (게임 종료), 아니면 false
	 */
	public boolean isBR31GameOver(int currentNumber) {
		// TODO: currentNumber가 31 이상인지 여부를 반환하세요.
		return currentNumber >= 31;
	}

	// =========================================================================
	// [5] 몬스터 사냥 (Monster Hunt)
	// =========================================================================

	/**
	 * 전투에 등장할 몬스터의 이름을 랜덤으로 선택합니다.
	 *
	 * [구현 가이드]
	 * 1. 몬스터 이름 배열을 정의합니다. (예: {"슬라임", "고블린", "오크", "드래곤"})
	 * 2. 랜덤으로 하나의 몬스터 이름을 선택해 반환합니다.
	 *
	 * @return 등장할 몬스터 이름
	 */
	public String getRandomMonsterName() {
		// TODO: 등장할 몬스터 이름을 랜덤으로 반환하세요.
		String[] monsters = {"슬라임", "고블린", "오크", "드래곤"};
		int idx = (int)(Math.random() * monsters.length);
		
		return monsters[idx];
	}

	/**
	 * 몬스터 이름에 따른 최대 체력(HP)을 반환합니다.
	 *
	 * [구현 가이드]
	 * 1. monsterName에 따라 적절한 최대 체력을 반환합니다.
	 *    (예: 슬라임=50, 고블린=80, 오크=120, 드래곤=200, 그 외 기본값=60)
	 *
	 * @param monsterName 몬스터 이름
	 * @return 해당 몬스터의 최대 체력 (양수)
	 */
	public int getMonsterMaxHp(String monsterName) {
		// TODO: 몬스터 이름에 맞는 최대 HP를 반환하세요.
		Map<String, Integer> monsters = new HashMap<>();
		
		monsters.put("슬라임", 50);
		monsters.put("고블린", 80);
		monsters.put("오크", 120);
		monsters.put("드래곤", 200);
		
		int defaultHp = 60;
		Integer hp = monsters.get(monsterName);
		
		
		return hp == null ? defaultHp : hp;
	}

	/**
	 * 몬스터 이름에 따른 기본 공격력을 반환합니다.
	 *
	 * [구현 가이드]
	 * 1. monsterName에 따라 적절한 공격력을 반환합니다.
	 *    (예: 슬라임=10, 고블린=15, 오크=22, 드래곤=30, 그 외 기본값=12)
	 *
	 * @param monsterName 몬스터 이름
	 * @return 해당 몬스터의 기본 공격력 (양수)
	 */
	public int getMonsterAttack(String monsterName) {
		// TODO: 몬스터 이름에 맞는 공격력을 반환하세요.
		Map<String, Integer> monsters = new HashMap<>();
		
		monsters.put("슬라임", 10);
		monsters.put("고블린", 15);
		monsters.put("오크", 22);
		monsters.put("드래곤", 30);
		
		int defaultAttack = 12;
		Integer attack = monsters.get(monsterName);
		
		return attack == null ? defaultAttack : attack;
	}

	/**
	 * 플레이어가 몬스터에게 입힐 실제 공격 데미지를 계산합니다.
	 *
	 * [구현 가이드]
	 * 1. baseAttack을 기준으로 일정 범위의 랜덤 데미지를 계산합니다.
	 *    (예: baseAttack - 5 ~ baseAttack + 5 범위)
	 * 2. (선택 심화) 일정 확률(예: 20%)로 치명타(데미지 1.5배 또는 2배)를 적용할 수 있습니다.
	 * 3. 최종 데미지는 최소 1 이상이 되도록 반환합니다.
	 *
	 * @param baseAttack 플레이어의 기본 공격력
	 * @return 계산된 실제 공격 데미지
	 */
	public int calculatePlayerDamage(int baseAttack) {
		// TODO: 플레이어의 실제 공격 데미지를 계산하여 반환하세요.
		int min = baseAttack - 5;
		int max = baseAttack + 5;
		
		int randomDamage = (int)(Math.random() * (max - min + 1)) + min;
		
		if (Math.random()  < 0.2) {
			randomDamage *= 1.5;
		}
		
		return randomDamage;
	}

	/**
	 * 몬스터가 플레이어에게 입힐 실제 공격 데미지를 계산합니다.
	 *
	 * [구현 가이드]
	 * 1. monsterAttack을 기준으로 랜덤 편차(예: -3 ~ +3)를 적용한 데미지를 계산합니다.
	 * 2. isDefending이 true(방어 상태)라면 데미지를 절반(damage / 2)으로 줄입니다.
	 * 3. 최종 데미지는 최소 1 이상(방어 시 0 이상도 가능)이 되도록 반환합니다.
	 *
	 * @param monsterAttack 몬스터의 기본 공격력
	 * @param isDefending   플레이어가 이번 턴에 방어를 선택했는지 여부
	 * @return 플레이어가 받을 최종 데미지
	 */
	public int calculateMonsterDamage(int monsterAttack, boolean isDefending) {
		// TODO: 몬스터의 공격 데미지(방어 여부 반영)를 계산하여 반환하세요.
		int min = monsterAttack - 3;
		int max = monsterAttack + 3;
		
		int damage = (int)(Math.random() * (max - min + 1)) + min;
		
		if (isDefending) {
			damage /= 2;
		}
		
		return damage;
	}

	/**
	 * 포션을 사용하여 체력을 회복한 뒤의 플레이어 체력을 계산합니다.
	 *
	 * [구현 가이드]
	 * 1. currentHp에 회복량(예: 30)을 더합니다.
	 * 2. 회복 후 체력이 maxHp를 초과하지 않도록 제한합니다. (Math.min 활용)
	 * 3. 회복된 최종 체력을 반환합니다.
	 *
	 * @param currentHp 현재 플레이어 체력
	 * @param maxHp     플레이어 최대 체력
	 * @return 포션 사용 후 플레이어 체력
	 */
	public int usePotion(int currentHp, int maxHp) {
		// TODO: 체력을 회복(최대 maxHp까지)한 결과를 반환하세요.
		return Math.min(currentHp + 30, maxHp);
	}

	/**
	 * 전투에서 도망치기 성공 여부를 확률적으로 판정합니다.
	 *
	 * [구현 가이드]
	 * 1. 일정 확률(예: 50%, Math.random() < 0.5)로 true를 반환합니다.
	 * 2. 실패하면 false를 반환합니다.
	 *
	 * @return 도망 성공 시 true, 실패 시 false
	 */
	public boolean tryEscape() {
		// TODO: 확률에 따라 도망 성공 여부(true/false)를 반환하세요.
		return Math.random() < 0.5;
	}

	// =========================================================================
	// [6] 자판기 시뮬레이터 (Vending Machine Simulator)
	// =========================================================================

	/**
	 * 자판기에서 판매할 음료 이름 목록을 반환합니다.
	 * (getDrinkPrices, getDrinkStocks와 배열 길이가 반드시 같아야 합니다.)
	 *
	 * [구현 가이드]
	 * 1. 판매할 음료 이름들을 String 배열로 생성하여 반환합니다.
	 *    (예: {"콜라", "사이다", "오렌지주스", "아메리카노", "생수"})
	 *
	 * @return 음료 이름 배열
	 */
	public String[] getDrinkNames() {
		// TODO: 판매할 음료 이름 배열을 반환하세요.
		return new String[] {"콜라", "사이다", "오렌지주스", "아메리카노", "생수"};
	}

	/**
	 * 자판기 음료별 가격 목록을 반환합니다.
	 * (getDrinkNames와 인덱스 순서 및 배열 길이가 일치해야 합니다.)
	 *
	 * [구현 가이드]
	 * 1. 각 음료의 가격을 int 배열로 생성하여 반환합니다.
	 *    (예: {1500, 1400, 1800, 2000, 1000})
	 *
	 * @return 음료 가격 배열 (단위: 원)
	 */
	public int[] getDrinkPrices() {
		// TODO: 음료별 가격 배열을 반환하세요.
		return new int[] {1500, 1400, 1800, 2000, 1000};
	}

	/**
	 * 자판기 음료별 초기 재고 목록을 반환합니다.
	 * (getDrinkNames와 인덱스 순서 및 배열 길이가 일치해야 합니다.)
	 *
	 * [구현 가이드]
	 * 1. 각 음료의 초기 재고 수량을 int 배열로 생성하여 반환합니다.
	 *    (예: {5, 5, 3, 4, 10})
	 *
	 * @return 음료 초기 재고 배열
	 */
	public int[] getDrinkStocks() {
		// TODO: 음료별 초기 재고 배열을 반환하세요.
		return new int[] {5, 5, 3, 4, 10};
	}

	/**
	 * 자판기에 금액을 투입하고 갱신된 잔액을 반환합니다.
	 *
	 * [구현 가이드]
	 * 1. amount가 0 이하이거나 유효하지 않은 금액(예: 100원 단위가 아님)이면
	 *    금액을 추가하지 않고 currentBalance를 그대로 반환합니다.
	 * 2. 유효한 금액이면 currentBalance + amount를 반환합니다.
	 *
	 * @param currentBalance 현재 투입되어 있는 잔액
	 * @param amount         새로 투입할 금액
	 * @return 투입 처리 후 잔액
	 */
	public int insertMoney(int currentBalance, int amount) {
		// TODO: 유효한 금액인지 검사한 뒤 갱신된 잔액을 반환하세요.
		if (amount <= 0 || amount % 100 != 0) return currentBalance;
		return currentBalance + amount;
	}

	/**
	 * 선택한 음료의 구매 가능 여부를 확인하고 구매를 처리합니다.
	 *
	 * [구현 가이드]
	 * 1. drinkIndex가 배열 범위(0 ~ prices.length - 1)를 벗어나면 -3을 반환합니다.
	 * 2. stocks[drinkIndex]가 0 이하(품절)이면 -1을 반환합니다.
	 * 3. currentBalance가 prices[drinkIndex]보다 적으면(잔액 부족) -2를 반환합니다.
	 * 4. 구매가 가능하면 stocks[drinkIndex]를 1 감소시키고,
	 *    남은 잔액(currentBalance - prices[drinkIndex])을 반환합니다.
	 *
	 * @param currentBalance 현재 잔액
	 * @param prices         음료 가격 배열
	 * @param stocks         음료 재고 배열 (구매 성공 시 해당 인덱스 재고 1 감소)
	 * @param drinkIndex     선택한 음료의 인덱스 (0부터 시작)
	 * @return 구매 성공 시 남은 잔액(0 이상), 품절 시 -1, 잔액 부족 시 -2, 잘못된 번호 시 -3
	 */
	public int buyDrink(int currentBalance, int[] prices, int[] stocks, int drinkIndex) {
		// TODO: 인덱스/재고/잔액을 확인한 뒤 구매를 처리하고 결과를 반환하세요.
		if (drinkIndex < 0 || drinkIndex > prices.length - 1) return -3;
		if (stocks[drinkIndex] <= 0) return -1;
		if (currentBalance < prices[drinkIndex]) return -2;
		
		stocks[drinkIndex]--;
		return currentBalance - prices[drinkIndex];
	}

	/**
	 * 남은 잔돈을 화폐 단위(units)별 최소 개수로 환산합니다.
	 *
	 * [구현 가이드]
	 * 1. units.length와 같은 크기의 int 배열(counts)을 생성합니다.
	 * 2. 큰 화폐 단위부터 차례대로 나누기(/)와 나머지(%) 연산을 수행합니다.
	 *    - counts[i] = remain / units[i];
	 *    - remain = remain % units[i];
	 * 3. 계산된 개수 배열을 반환합니다.
	 *
	 * @param balance 반환할 총 잔돈
	 * @param units   화폐 단위 배열 (내림차순, 예: {5000, 1000, 500, 100})
	 * @return 각 화폐 단위별 반환 개수 배열
	 */
	public int[] calculateChange(int balance, int[] units) {
		// TODO: 화폐 단위별 잔돈 개수를 계산하여 배열로 반환하세요.
		int[] counts = new int[units.length];
		
		for (int i=0; balance > 0; i++) {
			counts[i] = balance / units[i];
			balance %= units[i]; 
		}
		
		return counts;
	}

}
