package com.myproject.qr;

import java.io.File;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.common.BitMatrix;

public class ORCodeExample {
    public static void main(String[] args) {
        try {
            String data = "http://192.168.1.4:5500/index.html";
            int width = 300;
            int height = 300;

            QRCodeWriter writer = new QRCodeWriter();
            BitMatrix matrix = writer.encode(data, BarcodeFormat.QR_CODE, width, height);

            BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    image.setRGB(x, y, matrix.get(x, y) ? 0x000000 : 0xFFFFFF);
                }
            }

            File file = new File("qr.png");
            ImageIO.write(image, "png", file);

            System.out.println("QR Code Generated!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}