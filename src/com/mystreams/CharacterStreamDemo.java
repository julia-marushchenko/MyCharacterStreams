/**
 *  Java program to read and write character streams.
 */

package com.mystreams;

import java.io.*;

/**
 *  CharacterStreamDemo class.
 */
public class CharacterStreamDemo {

    // JVM entry point.
    public static void main(String[] args) {

        try {

            // Integer to store character.
            int i = 0;

            // Array of characters.
            char[] charArr = new char[256];

            // Creating a FileReader.
            FileReader fin = new FileReader("src/inputFile.txt");

            // Creating a PrintWriter.
            PrintWriter pw = new PrintWriter(System.out);

            while ((i = fin.read(charArr))!= -1) {
                pw.write(charArr, 0, i);
            }

            // Closing fin and pw streams.
            fin.close();
            pw.close();

        } catch (Exception e) {

            e.printStackTrace();

        }
    }
}
