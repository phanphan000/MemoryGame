
package com.example.memorygame;

import android.os.Bundle;
import android.os.Handler;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.app.AlertDialog;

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

    // Kích thước bàn cờ hiện tại
    private int currentRows = 4;
    private int currentColumns = 4;

    // 18 hình ảnh tạm thời
    private final String[] fruits = {
            "🍎", "🍌", "🍊", "🍇",
            "🍓", "🍉", "🍍", "🥝",
            "🍒", "🥑", "🍑", "🥥",
            "🍋", "🍐", "🥭", "🫐",
            "🍈", "🥕"
    };

    // ID đại diện cho các hình ảnh
    private final int[] imageResources = {
            1, 2, 3, 4, 5, 6,
            7, 8, 9, 10, 11, 12,
            13, 14, 15, 16, 17, 18
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        // Khởi tạo các thành phần giao diện
        initializeViews();

        // Khởi tạo GameManager
        gameManager = new GameManager();

        // Thiết lập danh sách kích thước
        setupSpinner();

        // Thiết lập nút Settings
        btnSettings.setOnClickListener(v -> openSettings());
    }

    // Ánh xạ các View từ XML
    private void initializeViews() {

        spinnerBoardSize = findViewById(R.id.spinnerBoardSize);
        gameBoard = findViewById(R.id.gameBoard);
        tvScore = findViewById(R.id.tvScore);
        tvTries = findViewById(R.id.tvTries);
        btnSettings = findViewById(R.id.btnSettings);
    }

    // Thiết lập danh sách chọn kích thước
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

                        // Đưa Spinner về New Game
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

    // Bắt đầu trò chơi mới
    private void startNewGame(int rows, int columns) {

        currentRows = rows;
        currentColumns = columns;

        gameManager.startGame(
                rows,
                columns,
                imageResources
        );

        updateScore();

        // Chờ GridLayout có kích thước thực tế
        gameBoard.post(() -> renderBoard(rows, columns));
    }

    // Tạo bàn cờ động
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

        int cellSize = Math.min(cellWidth, cellHeight);

        for (int i = 0; i < gameManager.getCards().size(); i++) {

            final int index = i;

            TextView cardView = new TextView(this);

            cardView.setGravity(Gravity.CENTER);

            cardView.setTextSize(
                    TypedValue.COMPLEX_UNIT_SP,
                    Math.max(18, Math.min(32, cellSize * 0.42f))
            );

            cardView.setTypeface(
                    null,
                    Typeface.BOLD
            );

            cardView.setTextColor(Color.WHITE);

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

            // Hiển thị trạng thái ban đầu
            updateCardView(cardView, index);

            // Xử lý khi người chơi nhấn thẻ
            cardView.setOnClickListener(v -> {
                onCardClicked(index);
            });

            gameBoard.addView(cardView);
        }
    }

    // Cập nhật giao diện một thẻ
    private void updateCardView(TextView cardView, int index) {

        Card card = gameManager.getCard(index);

        GradientDrawable background = new GradientDrawable();

        background.setCornerRadius(dpToPx(8));

        if (card.isMatched()) {

            background.setColor(Color.rgb(45, 105, 55));

            cardView.setAlpha(0.65f);

        } else if (card.isFaceUp()) {

            background.setColor(Color.rgb(255, 255, 255));

            cardView.setAlpha(1f);

        } else {

            background.setColor(Color.rgb(76, 160, 65));

            cardView.setAlpha(1f);
        }

        cardView.setBackground(background);

        if (card.isFaceUp() || card.isMatched()) {

            int imageId = card.getImageResource();

            cardView.setText(fruits[imageId - 1]);

            cardView.setTextColor(Color.BLACK);

        } else {

            cardView.setText("?");

            cardView.setTextColor(Color.WHITE);
        }
    }

    // Xử lý người chơi chọn thẻ
    private void onCardClicked(int index) {

        GameManager.FlipResult result =
                gameManager.flipCard(index);

        if (result == GameManager.FlipResult.INVALID) {
            return;
        }

        // Cập nhật giao diện
        refreshBoard();

        updateScore();

        if (result == GameManager.FlipResult.MATCH) {

            Toast.makeText(
                    this,
                    "Correct match!",
                    Toast.LENGTH_SHORT
            ).show();

            if (gameManager.isGameWon()) {
                showWinDialog();
            }

        } else if (result == GameManager.FlipResult.MISMATCH) {

            // Đợi 1 giây rồi úp lại hai thẻ
            handler.postDelayed(() -> {

                gameManager.hideUnmatchedCards();

                refreshBoard();

            }, 1000);
        }
    }

    // Cập nhật toàn bộ bàn cờ
    private void refreshBoard() {

        for (int i = 0; i < gameBoard.getChildCount(); i++) {

            View view = gameBoard.getChildAt(i);

            if (view instanceof TextView) {

                updateCardView((TextView) view, i);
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

    // Mở Settings
    private void openSettings() {

        new AlertDialog.Builder(this)
                .setTitle("Settings")
                .setMessage(
                        "Music settings will be implemented "
                                + "in the next stage."
                )
                .setPositiveButton("OK", null)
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

    @Override
    protected void onDestroy() {

        handler.removeCallbacksAndMessages(null);

        super.onDestroy();
    }
}
