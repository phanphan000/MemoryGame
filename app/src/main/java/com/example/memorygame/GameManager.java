
package com.example.memorygame;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameManager {

    // Danh sách tất cả thẻ bài
    private final List<Card> cards = new ArrayList<>();

    // Vị trí hai thẻ đang được chọn
    private int firstCardIndex = -1;
    private int secondCardIndex = -1;

    // Thông tin trò chơi
    private int score = 0;
    private int tries = 0;

    // Khóa thao tác khi hai thẻ không giống nhau
    private boolean locked = false;

    // Kết quả khi người chơi lật thẻ
    public enum FlipResult {
        INVALID,
        FIRST_CARD,
        MATCH,
        MISMATCH
    }

    // Khởi tạo game mới
    public void startGame(int rows, int columns, int[] imageResources) {

        int totalCards = rows * columns;

        if (totalCards <= 0 || totalCards % 2 != 0) {
            throw new IllegalArgumentException(
                    "Board must contain a positive even number of cards"
            );
        }

        int pairCount = totalCards / 2;

        if (imageResources == null || imageResources.length < pairCount) {
            throw new IllegalArgumentException(
                    "Not enough images to create pairs"
            );
        }

        cards.clear();

        score = 0;
        tries = 0;

        firstCardIndex = -1;
        secondCardIndex = -1;
        locked = false;

        // Tạo từng cặp hình ảnh
        for (int i = 0; i < pairCount; i++) {

            int image = imageResources[i];

            cards.add(new Card(image));
            cards.add(new Card(image));
        }

        // Trộn ngẫu nhiên các thẻ
        Collections.shuffle(cards);
    }

    // Xử lý người chơi chọn một thẻ
    public FlipResult flipCard(int index) {

        // Kiểm tra vị trí hợp lệ
        if (index < 0 || index >= cards.size()) {
            return FlipResult.INVALID;
        }

        // Không cho chọn khi đang chờ xử lý
        if (locked) {
            return FlipResult.INVALID;
        }

        Card selectedCard = cards.get(index);

        // Không cho chọn thẻ đã mở hoặc đã tìm được cặp
        if (selectedCard.isFaceUp() || selectedCard.isMatched()) {
            return FlipResult.INVALID;
        }

        // Lật thẻ
        selectedCard.setFaceUp(true);

        // Lần chọn thứ nhất
        if (firstCardIndex == -1) {

            firstCardIndex = index;

            return FlipResult.FIRST_CARD;
        }

        // Lần chọn thứ hai
        secondCardIndex = index;

        tries++;

        Card firstCard = cards.get(firstCardIndex);
        Card secondCard = cards.get(secondCardIndex);

        // So sánh hai hình ảnh
        if (firstCard.getImageResource()
                == secondCard.getImageResource()) {

            firstCard.setMatched(true);
            secondCard.setMatched(true);

            score++;

            resetSelection();

            return FlipResult.MATCH;
        }

        // Hai hình ảnh không giống nhau
        locked = true;

        return FlipResult.MISMATCH;
    }

    // Úp lại hai thẻ khi không khớp
    public void hideUnmatchedCards() {

        if (firstCardIndex == -1 || secondCardIndex == -1) {
            return;
        }

        cards.get(firstCardIndex).setFaceUp(false);
        cards.get(secondCardIndex).setFaceUp(false);

        resetSelection();

        locked = false;
    }

    // Reset vị trí hai thẻ đang chọn
    private void resetSelection() {
        firstCardIndex = -1;
        secondCardIndex = -1;
    }

    // Kiểm tra chiến thắng
    public boolean isGameWon() {

        for (Card card : cards) {

            if (!card.isMatched()) {
                return false;
            }
        }

        return !cards.isEmpty();
    }

    // Lấy danh sách thẻ
    public List<Card> getCards() {
        return cards;
    }

    // Lấy một thẻ theo vị trí
    public Card getCard(int index) {
        return cards.get(index);
    }

    // Lấy điểm số
    public int getScore() {
        return score;
    }

    // Lấy số lượt thử
    public int getTries() {
        return tries;
    }

    // Kiểm tra trạng thái khóa
    public boolean isLocked() {
        return locked;
    }
}
