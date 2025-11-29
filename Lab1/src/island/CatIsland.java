package island;

import island.constants.*;

/**
 * Welcome to Cat Island! A mini-world made using OOP! Run the driver to see the
 * islands, then solve
 * each one in its corresponding method below.
 *
 * <p>
 * You should use the cat.moveRight(), cat.moveLeft(), cat.moveUp(), and
 * cat.moveDown() methods
 * to traverse the islands and complete their unique objectives
 */
public class CatIsland {

  /**
   * To complete this island, your cat should collect all the yarn and return to
   * the starting
   * position (1,1)
   *
   * @param cat
   * @throws CatInWaterException
   */
  public static void solveIsland1(Cat cat) throws CatInWaterException {
    // WRITE YOUR CODE HERE
    cat.moveRight();
    cat.moveDown();
    cat.moveLeft();
    cat.moveUp();
  }

  /**
   * To complete this island, your cat visit every single grass square on this
   * island. It does not
   * have to return to its starting position
   *
   * @param cat
   * @throws CatInWaterException
   */
  public static void solveIsland2(Cat cat) throws CatInWaterException {
    // WRITE YOUR CODE HERE
    for (int i = 0; i < 4; i++) {
      cat.moveDown();
    }
    for (int i = 0; i < 2; i++) {
      cat.moveRight();
    }
    for (int i = 0; i < 3; i++) {
      cat.moveUp();
    }
    for (int i = 0; i < 2; i++) {
      cat.moveRight();
    }
    for (int i = 0; i < 2; i++) {
      cat.moveDown();
    }
  }

  /**
   * To complete this island, your cat should collect every yarn ball on the
   * island. It does not
   * have to return to its starting position
   *
   * @param cat
   * @throws CatInWaterException
   */
  public static void solveIsland3(Cat cat) throws CatInWaterException {
    // WRITE YOUR CODE HERE
    cat.moveLeft();
    cat.moveUp();
    cat.moveLeft();
    cat.moveDown();
    cat.moveLeft();
    cat.moveRight();
    cat.moveDown();
    cat.moveUp();
    for (int i = 0; i < 6; i++) {
      cat.moveRight();
    }
    cat.moveLeft();
    cat.moveUp();
    cat.moveDown();
    cat.moveDown();
  }

  /**
   * To complete this island, you will need to modify the island instead of moving
   * a cat object.
   *
   * <p>
   * You can get the 2D array of tiles from the island with .getTiles().
   *
   * <p>
   * You should bridge the gap between the islands, by setting the type attribute
   * of the tiles at
   * (1,2), (2,1), (2,2), (2,3) and (3,2) equal to Tile.LAND.
   *
   * <p>
   * Also, add yarn to (1,2) and (3,2), by setting the "hasYarn" attribute of
   * those tiles to
   * true.
   *
   * <p>
   * Finally, add a cat to (2,2) the cat can be named whatever and the colors have
   * to be one of
   * those in Color.java found within the constants/ directory
   *
   * @param cat
   * @throws CatInWaterException
   */
  public static void solveIsland4(Island islandFour) throws CatInWaterException {
    // WRITE YOUR CODE HERE
    // Get current island config
    Tile[][] tileBuild = islandFour.getTiles();
    // Modify island config
    tileBuild[1][2].type = "L";
    tileBuild[1][2].hasYarn = true;
    tileBuild[2][1].type = "L";
    tileBuild[2][2].type = "L";
    tileBuild[2][3].type = "L";
    tileBuild[3][2].type = "L";
    tileBuild[3][2].hasYarn = true;
    // Create Cat 
    new Cat("Lenny", islandFour, 2, 2, Color.GREY);
  }

  /**
   * To complete this island, you will need to write a simple path following
   * algorithm, which will
   * walk the cat along the single wide path.
   *
   * <p>
   * This method is the caller method, which will call your recursive solution. Do
   * not modify
   * this method
   *
   * @param cat The path walker cat
   * @throws CatInWaterException
   */
  public static void solveIsland5(Cat cat, Island islandFive) throws CatInWaterException {
    // DO NOT EDIT
    CatIsland.solveIsland5Recursive(
        cat, islandFive.getTiles(), islandFive.getTiles()[cat.getRow()][cat.getCol()]);
  }

  /**
   * This recursive method walks a cat on a single wide path from beginning to end
   *
   * <p>
   * You should check all four directions from the cats current position: 1) if it
   * is in bounds
   * (>= 0 and <= num rows or num cols) 2) if the type of the tile in that
   * direction is land 3) if
   * the tile in that direction != the prev tile If all 3, then move the cat in
   * that direction,
   * recursively call this method
   *
   * @param c
   * @param tiles
   * @param prev
   * @throws CatInWaterException
   */
  public static void solveIsland5Recursive(Cat cat, Tile[][] tiles, Tile prev)
      throws CatInWaterException {
    int row = cat.getRow();
    int col = cat.getCol();
    int rows = tiles.length;
    int cols = tiles[0].length;

    // 1 Bounds Condition
    if (row < 0 || row > rows || col < 0 || col > cols) {
      return;
    }

    // Top Right End of Maze Condition
    if (row == 0 && col == cols - 1) {
      return;
    }
    // Right
    if (col < cols - 1 && tiles[row][col + 1].isLand()) {
      Tile next = tiles[row][col + 1];
      if (next != prev) {
        cat.moveRight();
        solveIsland5Recursive(cat, tiles, tiles[row][col]);
      }
    }
    // Left
    if (col - 1 >= 0 && tiles[row][col - 1].isLand()) {
      Tile next = tiles[row][col - 1];
      if (next != prev) {
        cat.moveLeft();
        solveIsland5Recursive(cat, tiles, tiles[row][col]);
      }
    }
    // Down
    if (row < rows - 1 && tiles[row + 1][col].isLand()) {
      Tile next = tiles[row + 1][col];
      if (next != prev) {
        cat.moveDown();
        solveIsland5Recursive(cat, tiles, tiles[row][col]);
      }
    }
    // Up
    if (row - 1 >= 0 && tiles[row - 1][col].isLand()) {
      Tile next = tiles[row - 1][col];
      if (next != prev) {
        cat.moveUp();
        solveIsland5Recursive(cat, tiles, tiles[row][col]);
      }
    }
  }
}
