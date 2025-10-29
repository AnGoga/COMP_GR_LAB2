package ru.mephi;

import java.awt.*;
import java.awt.image.BufferedImage;

import static java.lang.Math.*;

public class Task1 {
    public static BufferedImage doTask(BufferedImage img, int n) {
        int h = img.getHeight();
        int w = img.getWidth();
        BufferedImage res = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);

        int[] dx = new int[]{1, 0, 1, -1};
        int[] dy = new int[]{0, 1, 1, 1};
        double[] d = new double[]{7, 5, 1, 3};

        int[] table = getVlookupTable(n);

        for (int x = 0; x < w; x++) {
            for (int y = 0; y < h; y++) {
                Color c = new Color(img.getRGB(x, y));

                int rq = table[c.getRed()];
                int gq = table[c.getGreen()];
                int bq = table[c.getBlue()];

                res.setRGB(x, y, new Color(rq, gq, bq, c.getAlpha()).getRGB());

                int[] dCol = new int[]{c.getRed() - rq, c.getGreen() - gq, c.getBlue() - bq};

                for (int i = 0; i < 4; i++) {
                    int nx = x + dx[i];
                    int ny = y + dy[i];
                    if (nx < 0 || nx >= w || ny >= h) continue;

                    Color nc = new Color(img.getRGB(nx, ny));

                    int nr = fix(nc.getRed() + dCol[0] * d[i] / 16.0);
                    int ng = fix(nc.getGreen() + dCol[1] * d[i] / 16.0);
                    int nb = fix(nc.getBlue() + dCol[2] * d[i] / 16.0);

                    img.setRGB(nx, ny, new Color(nr, ng, nb, nc.getAlpha()).getRGB());
                }
            }
        }

        return res;
    }

    private static int fix(double x) {
        return min(255, max(0, (int) floor(x)));
    }

    private static int[] getVlookupTable(int n) {
        int[] res = new int[256];

        double step = 255.0 / ((1 << n) - 1);
        for (int v = 0; v < 256; v++) {
            int idx = (int) Math.round(v / step);
            idx = Math.max(0, Math.min((1 << n) - 1, idx));

            int out = (int) Math.round(idx * step);
            res[v] = Math.max(0, Math.min(255, out));
        }
        return res;
    }
}
