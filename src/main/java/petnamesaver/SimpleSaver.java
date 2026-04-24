package petnamesaver;

import java.io.*;
class SimpleSaver {
    public void writeToFile(String text) throws Exception {
        FileWriter fw = new FileWriter("pets.txt", true);
        fw.write(text + "\n");
        fw.close();
    }
}