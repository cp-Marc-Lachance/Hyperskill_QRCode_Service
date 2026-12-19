package qrcodeapi.service

import org.springframework.stereotype.Service
import java.awt.Color
import java.awt.image.BufferedImage

@Service
class QRCodeImageGenerator {
    fun createImage(size: Int = 250): BufferedImage {
        val img = BufferedImage(size, size, BufferedImage.TYPE_INT_RGB)
        val g2d = img.createGraphics()
        g2d.setColor(Color.WHITE)
        g2d.fillRect(0, 0, size, size)
        g2d.dispose()
        return img
    }
}