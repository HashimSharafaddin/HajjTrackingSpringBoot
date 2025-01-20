package com.hash.hajjtracking.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
//import org.apache.tomcat.util.codec.binary.Base64;
import org.apache.commons.codec.binary.Base64;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class QRCodeUtil {


    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static String generateQRCodeAsBase64(Object data, int width, int height) {
        try {
            // Convert the object to JSON string
            String jsonData = objectMapper.writeValueAsString(data);

            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            BitMatrix bitMatrix = qrCodeWriter.encode(jsonData, BarcodeFormat.QR_CODE, width, height);

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            MatrixToImageWriter.writeToStream(bitMatrix, "PNG", outputStream);

            byte[] qrCodeBytes = outputStream.toByteArray();
            return Base64.encodeBase64String(qrCodeBytes);


        } catch (Exception e) {
            throw new RuntimeException("Error generating QR Code", e);
        }
    }


//    byte[]
    public static String generateQRCode(Object data){
        try {

            String jsonData = objectMapper.writeValueAsString(data);

            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            BitMatrix bitMatrix = qrCodeWriter.encode(jsonData, BarcodeFormat.QR_CODE, 300, 300);

        BufferedImage bufferedImage = new BufferedImage(300, 300, BufferedImage.TYPE_INT_RGB);
        bufferedImage.createGraphics().fillRect(0, 0, 300, 300);
        Graphics2D graphics = (Graphics2D) bufferedImage.getGraphics();
        graphics.setColor(Color.BLACK);

        for (int x = 0; x < 300; x++) {
            for (int y = 0; y < 300; y++) {
                if (bitMatrix.get(x, y)) {
                    graphics.fillRect(x, y, 1, 1);
                }
            }
        }
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(bufferedImage, "png", baos);

         return  Base64.encodeBase64String(baos.toByteArray());

        }
        catch (Exception e) {
            throw new RuntimeException("Error generating QR Code", e);
        }
    }


}
