package comp1110.exam;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * COMP1110 Final Exam, Question 2
 *
 * 5 Marks
 */
public class Q2Caps {

  /**
   *
   * Q2 Part I (2 marks)
   *
   * Open the specified input file.  If the caps boolean is false, simply
   * copy all bytes of the input file to the specified output file.  Part II
   * covers the case where the caps boolean is true.
   *
   *
   * Q2 Part II (3 marks)
   *
   * Open the specified input file.  If the caps boolean is true then copy all
   * bytes of the input file directly to the output file, except any word of
   * twenty characters or less that is immediately followed by an exclamation
   * mark ('!').  Such words should be converted to all caps before copied to
   * the output file.  Words longer than 20 characters are copied directly,
   * without capitalizing.
   *
   * A word is defined as a sequence of alphabetical characters ('a' .. 'z' and
   * 'A' .. 'Z') preceded and followed by a non-alphabetical character.
   *
   * Examples (input file contents on left, output on right):
   *  "hi" -> "hi"
   *  "hi!" -> "HI!"
   *  "hi !" -> "hi !"
   *  "Hi there!" -> "Hi THERE!"
   *  "6hi!  Foo" -> "6HI!  Foo"
   *  "6hi4!  Foo" -> "6hi4!  Foo"
   *  "super!" -> "SUPER!"
   *  "supercalifragilisticexpialidocious!" -> "supercalifragilisticexpialidocious!"
   *
   * @param input The name of the input file
   * @param output The name of the output file
   * @param caps if true, capitalize words 20 characters or less if they
   *             are followed by an exclamation mark.
   */
  public static void capitalize(String input, String output, boolean caps) {
    FileInputStream in = null;
    FileOutputStream out = null;

    try {
      in = new FileInputStream(input);
      out = new FileOutputStream(output);

      byte[] stream = in.readAllBytes();

      if (caps) {
        boolean ex = false;
        for (int i = stream.length - 1; i >= 0; i--) {
          char x = (char) stream[i];
          if (x == '!') {
            ex = true;
          } else if (x >= 65 && x <= 90 && ex) {
            continue;
          } else if (x >= 97 && x <= 122 && ex) {
            stream[i] = (byte) (stream[i] - 32);
          } else {
            ex = false;
          }
        }

      }

      out.write(stream);

    } catch (FileNotFoundException e) {
      System.out.println("File Not Found");
      e.printStackTrace();
    } catch (IOException e) {
      System.out.println("IO Exception");
      e.printStackTrace();
    } finally {
      try {
        assert in != null && out != null;
        in.close();
        out.close();
      } catch (IOException e) {
        e.printStackTrace();
      }
      System.out.flush();
    }
  }
}
