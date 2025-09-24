package com.sid.pocS3.controllers


import com.sid.pocS3.request.UploadRequest
import com.sid.pocS3.services.IS3Service
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import org.springframework.http.HttpHeaders
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import org.springframework.web.multipart.MultipartFile
import java.net.URL
import java.util.*

@RestController
@RequestMapping("/s3")
class S3Controller(
    private val s3: IS3Service
) {

    @PostMapping("/upload", consumes = ["multipart/form-data"])
    fun upload(
        @RequestParam("file") file: MultipartFile,
        @RequestParam(defaultValue = "test-bucket") bucket: String
    ): ResponseEntity<String> {
        val extension = file.originalFilename?.substringAfterLast('.', "")?.let { ".$it" } ?: ""
        val key = UUID.randomUUID().toString() + extension
        s3.upload(bucket, key, file.bytes)
        return ResponseEntity.ok("Uploaded: $key")
    }




    @GetMapping("/list")
    fun list(
        @RequestParam(defaultValue = "test-bucket") bucket: String
    ): List<String> = s3.list(bucket)

    @GetMapping("/download")
    fun download(
        @RequestParam bucket: String,
        @RequestParam key: String
    ): ResponseEntity<ByteArray> {
        val bytes = s3.download(bucket, key)
        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"$key\"")
            .body(bytes)
    }

    @DeleteMapping("/delete")
    fun delete(
        @RequestParam bucket: String,
        @RequestParam key: String
    ): ResponseEntity<String> {
        s3.delete(bucket, key)
        return ResponseEntity.ok("Deleted: $key")
    }

    @GetMapping("/presigned/download")
    fun presignedDownload(
        @RequestParam bucket: String,
        @RequestParam key: String
    ): URL = s3.presignedDownload(bucket, key)

    @GetMapping("/presigned/upload")
    fun presignedUpload(
        @RequestParam bucket: String,
        @RequestParam key: String
    ): URL = s3.presignedUpload(bucket, key)


}
