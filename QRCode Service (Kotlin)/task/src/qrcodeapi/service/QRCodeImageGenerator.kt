package qrcodeapi.service

import org.springframework.stereotype.Service
import com.google.zxing.BarcodeFormat
import com.google.zxing.client.j2se.MatrixToImageWriter
import com.google.zxing.qrcode.QRCodeWriter
import java.awt.image.BufferedImage

@Service
class QRCodeImageGenerator {
    fun createImage(contents: String, size: Int = 250): BufferedImage {
        val writer = QRCodeWriter()
        val bitMatrix = writer.encode(contents, BarcodeFormat.QR_CODE, size, size)

        return MatrixToImageWriter.toBufferedImage(bitMatrix)
    }
}