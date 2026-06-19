package comp1110.exam;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;

/**
 * COMP1110 Final Exam, Question 2
 *
 * 5 Marks
 */
public class Q2Checksum {

  /**
   * Q2 Part I (2 marks)
   *
   * Open the specified input file.  If the checksum boolean is false, simply
   * copy all bytes of the input file to the specified output file.  Part II
   * covers the case where the checksum boolean is true.
   *
   *
   * Q2 Part II (3 marks)
   *
   * Open the specified input file.  If the checksum boolean is true and there
   * is at least 1 byte read in then copy all bytes of the input file to the
   * output file, inserting checksum letters before every ten (10) bytes, or
   * less if the end of file is reached. Otherwise simply copy all bytes of the
   * input file to the specified output file.
   *
   * The checksum is a letter from 'a' to 'z' which represents the integer
   * remainder of the sum of the next ten bytes (or all remaining bytes if
   * there are less than ten).
   *
   * So, if the file contained one byte, which had the value 78 ('N'), then
   * the checksum would 78 % 26 = 0, so the checksum character would be 'a',
   * and the output file would contain two bytes: 'a' followed by 'N'.
   *
   * If the input file contained two bytes which had the values 78 and 103
   * ('Ng'), then the checksum would be (78 + 103) % 26 = 25, so the checksum
   * character would be 'z', and the output file would contain three bytes: 'z'
   * followed by 'Ng'.
   *
   *
   * @param input The name of the input file
   * @param output The name of the output file
   * @param checksum if true, include checksums in the output file
   */
  public static void checksum(String input, String output, boolean checksum) {
    FileInputStream in = null;
    FileOutputStream out = null;

    try {
      in = new FileInputStream(input);
      out = new FileOutputStream(output);
      byte[] bytes = in.readAllBytes();
      if (bytes.length == 0 || !checksum) { out.write(bytes);
      } else {
        byte[] nbs = new byte[bytes.length + ((bytes.length - 1) / 10) + 1];
        System.out.println(bytes.length);
        System.out.println(nbs.length);
        // 0  1-10
        // c  (10)
        int chs = 0;
        int last = 0;
        for (int i = 0; i < bytes.length; i++) {
          System.out.println(i + " " + bytes[i] + " " + (char)bytes[i]);
          int x = 1 + (i / 10);
          if (i % 10 == 0 && i > 0) {
            nbs[i+x-12] = (byte)((char)(97 + (chs % 26)));
            chs = 0;
            last = i+x-1;
          } else if (i == bytes.length - 1) {
            chs += bytes[i];
            nbs[last] = (byte)((char)(97 + (chs % 26)));
          }
          chs += bytes[i];
          nbs[i+x] = bytes[i];
          System.out.println(chs);
          System.out.println(Arrays.toString(nbs));
        }


        out.write(nbs);
      }
    } catch (FileNotFoundException e) {
      System.out.println("File not Found.");
      e.printStackTrace();
    } catch (IOException e) {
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
