
package com.example.memorygame;

public class Card {

    // ID hình ảnh của thẻ bài
    private int imageResource;

    // Trạng thái thẻ bài
    private boolean faceUp;

    // Thẻ đã tìm được cặp hay chưa
    private boolean matched;

    public Card(int imageResource) {
        this.imageResource = imageResource;
        this.faceUp = false;
        this.matched = false;
    }

    public int getImageResource() {
        return imageResource;
    }

    public boolean isFaceUp() {
        return faceUp;
    }

    public void setFaceUp(boolean faceUp) {
        this.faceUp = faceUp;
    }

    public boolean isMatched() {
        return matched;
    }

    public void setMatched(boolean matched) {
        this.matched = matched;
    }
}
