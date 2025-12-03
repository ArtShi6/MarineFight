package view;

import model.Board;
import model.Game;
import model.Ship;

public class GameView {
    
    public void displayGameState(Game game) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("МОРСКОЙ БОЙ - Ход #" + game.getTurns());
        System.out.println("=".repeat(60));
        
        System.out.printf("Игрок 1 (%s): %d кораблей осталось\n", 
            game.getPlayer1StrategyName(), game.getPlayer1Board().getRemainingShips());
        System.out.printf("Игрок 2 (%s): %d кораблей осталось\n", 
            game.getPlayer2StrategyName(), game.getPlayer2Board().getRemainingShips());
        System.out.println("Текущий ход: Игрок " + game.getCurrentPlayer());
        
        displayBoard(game.getPlayer1Board(), "Доска Игрока 1 (" + game.getPlayer1StrategyName() + ")");
        displayBoard(game.getPlayer2Board(), "Доска Игрока 2 (" + game.getPlayer2StrategyName() + ")");
        
        if (game.isGameOver()) {
            System.out.println("\nИГРА ОКОНЧЕНА! Победил Игрок " + game.getWinner() +"!");
            System.out.println("Всего ходов: " + game.getTurns());
        }
    }

    private void displayBoard(Board board, String title) {
        System.out.println("\n" + title + ":");
        
        // Отображение заголовка с номерами столбцов
        System.out.print("   ");
        for (int i = 0; i < board.getSize(); i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // Отображение поля
        boolean[][] shots = board.getShots();
        for (int y = 0; y < board.getSize(); y++) {
            System.out.print(y + "  ");
            for (int x = 0; x < board.getSize(); x++) {
                char symbol = getCellSymbol(board, x, y);
                System.out.print(symbol + " ");
            }
            System.out.println();
        }
        
        // Статистика по кораблям
        System.out.println("Корабли: " + board.getRemainingShips() + "/" + board.getTotalShips() + " осталось");
    }

    private char getCellSymbol(Board board, int x, int y) {
        boolean[][] shots = board.getShots();
        
        // Проверяем, есть ли корабль в этой клетке
        for (Ship ship : board.getShips()) {
            if (ship.isHorizontal()) {
                if (y == ship.getY() && x >= ship.getX() && x < ship.getX() + ship.getSize()) {
                    // Находим индекс попадания в корабль
                    int shipIndex = x - ship.getX();
                    if (ship.getHits()[shipIndex]) {
                        return 'X'; // Подбитая часть корабля
                    } else if (shots[x][y]) {
                        return 'x'; // Обстрелянная, но не подбитая часть корабля (не должно происходить)
                    } else {
                        return 'S'; // Неподбитый корабль
                    }
                }
            } else {
                if (x == ship.getX() && y >= ship.getY() && y < ship.getY() + ship.getSize()) {
                    // Находим индекс попадания в корабль
                    int shipIndex = y - ship.getY();
                    if (ship.getHits()[shipIndex]) {
                        return 'X'; // Подбитая часть корабля
                    } else if (shots[x][y]) {
                        return 'x'; // Обстрелянная, но не подбитая часть корабля
                    } else {
                        return 'S'; // Неподбитый корабль
                    }
                }
            }
        }
        
        // Если нет корабля
        if (shots[x][y]) {
            return '•'; // Промах
        } else {
            return '~'; // Нестрелянная клетка
        }
    }
    
    public void displayWelcome() {
        System.out.println("Символы: S - корабль, X - подбит, • - промах, ~ - не стреляли");
        System.out.println("=".repeat(60));
    }
}