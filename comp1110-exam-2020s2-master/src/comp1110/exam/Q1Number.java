package comp1110.exam;

/**
 * COMP1110 Final Exam, Question 1.3 (harder)
 *
 * 5 Marks
 */
public class Q1Number {
  /**
   * This question is about a number finding puzzle.
   *
   * You will be given a square grid of numbers, represented as a single
   * array of integers.   Each value in the grid is a number between 0 and 9.
   * You will also be given a target number.   Your task is to try to find
   * the target number within the grid.  If you find it, you return the
   * index of the grid element holding the first digit of the number.  If
   * you can't find it, return -1.
   *
   * Numbers can be 'hidden' in the grid by consecutive digits being in
   * horizontally or vertically adjacent elements (but not diagonally).
   * When creating numbers, digits in the grid may only be used ONCE.
   *
   * For example, given the 3 x 3 grid [2, 4, 4, 0, 5, 7, 7, 1, 4] and the
   * target 42, you would return 1.   Visualizing the grid:
   *
   *    2 4 4
   *    0 5 7
   *    7 1 4
   *
   *    2 4 _
   *    _ _ _
   *    _ _ _
   *
   * The number 42 is 'hidden' in the first two elements of the grid, starting
   * at offset 1 then going left, so the answer is 1.
   *
   * Given the 6 x 6 grid [0, 8, 0, 9, 1, 1, 6, 7, 6, 3, 2, 9, 2, 7, 7, 9, 2, 8, 4, 0, 9, 2, 9, 2, 0, 5, 1, 1, 5, 9, 8, 5, 7, 1, 1, 7],
   * and the target 91507, you would return 20.  Visualizing the grid:
   *
   *  0 8 0 9 1 1
   *  6 7 6 3 2 9
   *  2 7 7 9 2 8
   *  4 0 9 2 9 2
   *  0 5 1 1 5 9
   *  8 5 7 1 1 7
   *
   *  _ _ _ _ _ _
   *  _ _ _ _ _ _
   *  _ 7 _ _ _ _
   *  _ 0 9 _ _ _
   *  _ 5 1 _ _ _
   *  _ _ _ _ _ _
   *
   *  The number 91507 is 'hidden' in the grid starting at location 20,
   *  then going down, then left, then up twice.
   *
   * @param grid An array of integers between 0 and 9, where the size of the
   *             array is square (1, 4, 9, 16 etc).
   * @param target A target number which may be hidden in the grid.
   * @return If the target number is hidden in the grid, return the location
   * (index) within the grid of the first digit of the target number, or -1
   * if it is not in the grid.
   */
  public static int find(int[] grid, int target) {
    if (grid == null || grid.length == 0 || grid.length < String.valueOf(target).length()) { return -1; }

    int index = -1;
    int[] tar = toIntArray(target);
    for (int i = 0; i < grid.length; i++) {
      if (found(grid, tar, i, new boolean[grid.length], 0)) {
        index = i;
      }
    }

    return index;
  }

  private static boolean found(int[] grid, int[] target, int start, boolean[] taken, int targetIndex) {
    if ((grid[start] != target[targetIndex])) { return false; }
    if (targetIndex + 1 >= target.length) { return true; }

    int side = (int)(Math.sqrt(grid.length));
    int[] dir = {1, -1, side, -side};

    boolean found = false;
    taken[start] = true;

    for (int d: dir) {
      if (start+d >= grid.length || start+d < 0 ||
              (Math.abs((start % side) - ((start+d) % side)) == side-1 && side > 2) ||
              (((start == 1 && start + d == 2) || (start == 2 && start + d == 1)) && side == 2)
      ) { continue; }
      if (!taken[start+d]) {
        found |= found(grid, target, start + d, taken, targetIndex+1);
      }
    }

    return found;
  }

  private static int[] toIntArray(int i) {
    char[] arr = String.valueOf(i).toCharArray();
    int[] ret = new int[arr.length];
    for (int j = 0; j < arr.length; j++) {
      ret[j] = arr[j]-48;
    }
    return ret;
  }

  public static void print(int[] grid) {
    int side = (int)(Math.sqrt(grid.length));
    for (int i = 0; i < side; i++) {
      String s = "";
      for (int j = 0; j < side; j++) {
        s += String.valueOf(grid[(side*i)+j]);
      }
      System.out.println(s);
    }
    System.out.println("-----------------");
  }
}
