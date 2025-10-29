package ru.mephi;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {

        File dir = new File("src/main/resources/images");

        for (File file : dir.listFiles()) {
            File outDir = new File("src/main/resources/result/" + file.getName());
            outDir.mkdirs();

            for (int n = 1; n <= 8; n++) {
                BufferedImage image = Task1.doTask(ImageIO.read(file), n);
                ImageIO.write(image, "png", new File(outDir.getAbsolutePath() + "/" + n + ".png"));
            }
        }
    }
}