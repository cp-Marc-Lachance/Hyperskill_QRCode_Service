package qrcodeapi.controller

import org.springframework.http.HttpStatus
import org.springframework.http.MediaType
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import qrcodeapi.service.QRCodeImageGenerator
import java.awt.image.BufferedImage

data class ErrorResponse(val error: String)

@RestController
class QRCodeRestController(private val qRCodeImageGenerator: QRCodeImageGenerator) {
    @GetMapping(path = ["/"])
    fun hello() = ResponseEntity("Hello World", HttpStatus.OK)

    @GetMapping(path = ["/api/health"])
    fun health() = ResponseEntity("", HttpStatus.OK)

    @GetMapping(path = ["/api/qrcode"])
    fun getImage(
        @RequestParam("contents") contents: String,
        @RequestParam("size") size: Int,
        @RequestParam("type") type: String
    ): ResponseEntity<*> {
        // input validation
        val imageTypes = listOf("png", "jpeg", "gif")
        var error: String? = null
        when {
            contents.trim().isEmpty() -> error = "Contents cannot be null or blank"
            size !in 150..350 -> error = "Image size must be between 150 and 350 pixels"
            !imageTypes.contains(type) -> error = "Only png, jpeg and gif image types are supported"
        }
        if (error != null) {
            return ResponseEntity
                .badRequest()
                .body(ErrorResponse(error))
        }

        val bufferedImage: BufferedImage = qRCodeImageGenerator.createImage(contents, size) // your BufferedImage source
        return ResponseEntity
            .ok()
            .contentType(MediaType.parseMediaType("image/$type"))
            .body(bufferedImage)
    }
}
