
package com.example.memorygame;

import android.app.AlertDialog;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Giao diện
    private Spinner spinnerBoardSize;
    private GridLayout gameBoard;
    private TextView tvScore;
    private TextView tvTries;
    private Button btnSettings;

    // Logic game
    private GameManager gameManager;

    // Xử lý thời gian
    private final Handler handler = new Handler();
    private Runnable pendingMismatchRunnable;
    private Runnable pendingMatchRunnable;

    // Kích thước bàn cờ hiện tại
    private int currentRows = 4;
    private int currentColumns = 4;

    // 18 hình ảnh hoa quả
    private final int[] imageResources = {
            R.drawable.fruit_01,
            R.drawable.fruit_02,
            R.drawable.fruit_03,
            R.drawable.fruit_04,
            R.drawable.fruit_05,
            R.drawable.fruit_06,
            R.drawable.fruit_07,
            R.drawable.fruit_08,
            R.drawable.fruit_09,
            R.drawable.fruit_10,
            R.drawable.fruit_11,
            R.drawable.fruit_12,
            R.drawable.fruit_13,
            R.drawable.fruit_14,
            R.drawable.fruit_15,
            R.drawable.fruit_16,
            R.drawable.fruit_17,
            R.drawable.fruit_18
    };

    // Nhạc nền
    private MediaPlayer backgroundPlayer;
    private boolean musicEnabled = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        initializeViews();

        gameManager = new GameManager();

        setupSpinner();

        btnSettings.setOnClickListener(v -> openSettings());

        initializeBackgroundMusic();
    }

    // Ánh xạ View
    private void initializeViews() {

        spinnerBoardSize = findViewById(R.id.spinnerBoardSize);
        gameBoard = findViewById(R.id.gameBoard);
        tvScore = findViewById(R.id.tvScore);
        tvTries = findViewById(R.id.tvTries);
        btnSettings = findViewById(R.id.btnSettings);
    }

    // Khởi tạo nhạc nền
    private void initializeBackgroundMusic() {

        backgroundPlayer = MediaPlayer.create(
                this,
                R.raw.background_music
        );

        if (backgroundPlayer != null) {
            backgroundPlayer.setLooping(true);
        }
    }

    // Bật hoặc tắt nhạc
    private void setMusicEnabled(boolean enabled) {

        musicEnabled = enabled;

        if (backgroundPlayer == null) {
            return;
        }

        if (musicEnabled) {

            if (!backgroundPlayer.isPlaying()) {
                backgroundPlayer.start();
            }

        } else {

            if (backgroundPlayer.isPlaying()) {
                backgroundPlayer.pause();
            }
        }
    }

    // Thiết lập danh sách kích thước
    private void setupSpinner() {

        String[] boardSizes = {
                "New Game",
                "4 x 4",
                "4 x 5",
                "4 x 6",
                "5 x 6",
                "6 x 6"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                boardSizes
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerBoardSize.setAdapter(adapter);

        spinnerBoardSize.setOnItemSelectedListener(
                new android.widget.AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            android.widget.AdapterView<?> parent,
                            View view,
                            int position,
                            long id
                    ) {

                        if (position == 0) {
                            return;
                        }

                        int[][] sizes = {
                                {4, 4},
                                {4, 5},
                                {4, 6},
                                {5, 6},
                                {6, 6}
                        };

                        int[] selectedSize = sizes[position - 1];

                        startNewGame(
                                selectedSize[0],
                                selectedSize[1]
                        );

                        spinnerBoardSize.setSelection(0);
                    }

                    @Override
                    public void onNothingSelected(
                            android.widget.AdapterView<?> parent
                    ) {
                    }
                }
        );
    }

    // Bắt đầu game mới
    private void startNewGame(int rows, int columns) {

    // Hủy tác vụ đang chờ của ván trước
    if (pendingMismatchRunnable != null) {
        handler.removeCallbacks(pendingMismatchRunnable);
        pendingMismatchRunnable = null;
    }

    if (pendingMatchRunnable != null) {
        handler.removeCallbacks(pendingMatchRunnable);
        pendingMatchRunnable = null;
    }

    currentRows = rows;
    currentColumns = columns;

    gameManager.startGame(
            rows,
            columns,
            imageResources
    );

    updateScore();

    gameBoard.post(() -> renderBoard(rows, columns));
}

    // Tạo bàn cờ
    private void renderBoard(int rows, int columns) {

        gameBoard.removeAllViews();

        gameBoard.setRowCount(rows);
        gameBoard.setColumnCount(columns);

        int availableWidth =
                gameBoard.getWidth()
                        - gameBoard.getPaddingLeft()
                        - gameBoard.getPaddingRight();

        int availableHeight =
                gameBoard.getHeight()
                        - gameBoard.getPaddingTop()
                        - gameBoard.getPaddingBottom();

        int gap = dpToPx(8);

        int cellWidth =
                (availableWidth - gap * (columns + 1)) / columns;

        int cellHeight =
                (availableHeight - gap * (rows + 1)) / rows;

        int cellSize = Math.max(1, Math.min(cellWidth, cellHeight));

        for (int i = 0; i < gameManager.getCards().size(); i++) {

            final int index = i;

            ImageView cardView = new ImageView(this);

            cardView.setScaleType(ImageView.ScaleType.FIT_CENTER);

            cardView.setPadding(
                    dpToPx(4),
                    dpToPx(4),
                    dpToPx(4),
                    dpToPx(4)
            );

            GradientDrawable background = new GradientDrawable();
            background.setColor(Color.rgb(76, 160, 65));
            background.setCornerRadius(dpToPx(8));

            cardView.setBackground(background);
            cardView.setClipToOutline(true);

            GridLayout.LayoutParams params =
                    new GridLayout.LayoutParams();

            params.width = cellSize;
            params.height = cellSize;

            params.setMargins(
                    gap / 2,
                    gap / 2,
                    gap / 2,
                    gap / 2
            );

            cardView.setLayoutParams(params);

            updateCardView(cardView, index);

            cardView.setOnClickListener(v -> {
                onCardClicked(index);
            });

            gameBoard.addView(cardView);
        }
    }

    // Cập nhật hình ảnh của một thẻ
private void updateCardView(ImageView cardView, int index) {

    Card card = gameManager.getCard(index);

    GradientDrawable background = new GradientDrawable();
    background.setCornerRadius(dpToPx(8));

    if (card.isMatched()) {

        // Ẩn thẻ đã ghép đúng
        cardView.setImageDrawable(null);
        cardView.setBackgroundColor(Color.TRANSPARENT);
        cardView.setVisibility(View.INVISIBLE);

    } else if (card.isFaceUp()) {

        background.setColor(Color.WHITE);

        cardView.setImageResource(card.getImageResource());
        cardView.setAlpha(1f);
        cardView.setVisibility(View.VISIBLE);

        cardView.setBackground(background);

    } else {

        background.setColor(Color.rgb(76, 160, 65));

        cardView.setImageResource(R.drawable.card_back);
        cardView.setAlpha(1f);
        cardView.setVisibility(View.VISIBLE);

        cardView.setBackground(background);
    }
}

// Hiển thị mặt trước của một thẻ
private void showCardFace(int index) {

    ImageView cardView =
            (ImageView) gameBoard.getChildAt(index);

    Card card = gameManager.getCard(index);

    GradientDrawable background = new GradientDrawable();
    background.setColor(Color.WHITE);
    background.setCornerRadius(dpToPx(8));

    cardView.setBackground(background);
    cardView.setImageResource(card.getImageResource());
    cardView.setAlpha(1f);
    cardView.setVisibility(View.VISIBLE);
}
    
// Xử lý người chơi chọn thẻ
private void onCardClicked(int index) {

    // Không cho chọn thẻ khi đang chờ xử lý
    if (pendingMatchRunnable != null ||
            pendingMismatchRunnable != null) {
        return;
    }

    GameManager.FlipResult result =
            gameManager.flipCard(index);

    if (result == GameManager.FlipResult.INVALID) {
        return;
    }

    updateScore();

    if (result == GameManager.FlipResult.MATCH) {

        // Hiển thị thẻ vừa chọn mà không ẩn cặp đã ghép
        showCardFace(index);

        Toast.makeText(
                this,
                "Correct match!",
                Toast.LENGTH_SHORT
        ).show();

        // Chờ 800ms rồi mới ẩn cặp thẻ
        pendingMatchRunnable = () -> {

            refreshBoard();

            pendingMatchRunnable = null;

            if (gameManager.isGameWon()) {
                showWinDialog();
            }
        };

        handler.postDelayed(pendingMatchRunnable, 800);

    } else {

        // Cập nhật bàn cờ để hiển thị thẻ vừa chọn
        refreshBoard();

        if (result == GameManager.FlipResult.MISMATCH) {

            // Chờ 1000ms rồi úp lại hai thẻ sai
            pendingMismatchRunnable = () -> {

                gameManager.hideUnmatchedCards();

                refreshBoard();

                pendingMismatchRunnable = null;
            };

            handler.postDelayed(pendingMismatchRunnable, 1000);
        }
    }
}


    // Cập nhật toàn bộ bàn cờ
    private void refreshBoard() {

        for (int i = 0; i < gameBoard.getChildCount(); i++) {

            View view = gameBoard.getChildAt(i);

            if (view instanceof ImageView) {

                updateCardView((ImageView) view, i);
            }
        }
    }

    // Cập nhật điểm và số lượt
    private void updateScore() {

        tvScore.setText(
                "Score: " + gameManager.getScore()
        );

        tvTries.setText(
                "Tries: " + gameManager.getTries()
        );
    }

    // Thông báo chiến thắng
    private void showWinDialog() {

        new AlertDialog.Builder(this)
                .setTitle("Congratulations!")
                .setMessage(
                        "You found all pairs!\n\n"
                                + "Score: " + gameManager.getScore()
                                + "\nTries: " + gameManager.getTries()
                )
                .setCancelable(false)
                .setPositiveButton("Play Again", (dialog, which) -> {

                    startNewGame(
                            currentRows,
                            currentColumns
                    );

                })
                .setNegativeButton("Close", (dialog, which) -> {
                    dialog.dismiss();
                })
                .show();
    }

    // Cài đặt nhạc nền
    private void openSettings() {

        String[] settings = {
                "Background music"
        };

        boolean[] checkedItems = {
                musicEnabled
        };

        new AlertDialog.Builder(this)
                .setTitle("Settings")
                .setMultiChoiceItems(
                        settings,
                        checkedItems,
                        (dialog, which, isChecked) -> {
                            setMusicEnabled(isChecked);
                        }
                )
                .setPositiveButton("Close", null)
                .show();
    }

    // Chuyển dp sang pixel
    private int dpToPx(float dp) {

        return (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                dp,
                getResources().getDisplayMetrics()
        );
    }

    // Khi Activity hiển thị trở lại
    @Override
    protected void onResume() {
        super.onResume();

        if (musicEnabled && backgroundPlayer != null
                && !backgroundPlayer.isPlaying()) {

            backgroundPlayer.start();
        }
    }

    // Khi Activity tạm dừng
    @Override
    protected void onPause() {
        super.onPause();

        if (backgroundPlayer != null
                && backgroundPlayer.isPlaying()) {

            backgroundPlayer.pause();
        }
    }

    // Giải phóng tài nguyên
    @Override
    protected void onDestroy() {

        handler.removeCallbacksAndMessages(null);

        if (backgroundPlayer != null) {

            if (backgroundPlayer.isPlaying()) {
                backgroundPlayer.stop();
            }

            backgroundPlayer.release();
            backgroundPlayer = null;
        }

        super.onDestroy();
    }
}
