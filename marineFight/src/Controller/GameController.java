package Controller;

import model.Game;
import model.strategy.RandomSearchStrategy;
import model.strategy.SystematicSearchStrategy;
import view.GameView;

public class GameController {
    private Game game;
    private GameView view;

    public GameController() {
        // Игрок 1 использует случайный поиск, Игрок 2 - систематический
        this.game = new Game(
            new RandomSearchStrategy(),
            new SystematicSearchStrategy()
        );
        this.view = new GameView();
    }

    public void startGame() {
        view.displayWelcome();
        
        int maxTurns = 20000; // Ограничение на максимальное количество ходов
        
        while (!game.isGameOver() && game.getTurns() < maxTurns) {
            view.displayGameState(game);
            game.playTurn();
            
            try {
                Thread.sleep(0);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        // Финальное отображение состояния
        view.displayGameState(game);
        
        if (game.getTurns() >= maxTurns) {
            System.out.println("\nДостигнуто максимальное количество ходов! Игра остановлена.");
        }
    }

    public static void main(String[] args) {
        GameController controller = new GameController();
        controller.startGame();
    }
}