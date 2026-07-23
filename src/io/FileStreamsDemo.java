package io;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

// FileOutputStream / FileInputStream work at the BYTE level - good for
// any file type (text, images, binaries).
public class FileStreamsDemo {
    public static void main(String[] args) {
        String path = "byte_demo.txt";
        String content = "Hello from FileOutputStream!";

        // ---- Writing bytes ----
        try (FileOutputStream fos = new FileOutputStream(path)) {
            fos.write(content.getBytes());
            System.out.println("Wrote bytes to " + path);
        } catch (IOException e) {
            System.out.println("Write failed: " + e.getMessage());
        }

        // ---- Reading bytes ----
        try (FileInputStream fis = new FileInputStream(path)) {
            byte[] buffer = new byte[fis.available()];
            fis.read(buffer);
            System.out.println("Read back: " + new String(buffer));
        } catch (IOException e) {
            System.out.println("Read failed: " + e.getMessage());
        }
    }
}
