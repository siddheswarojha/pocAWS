package com.sid.pocS3.services

import org.springframework.stereotype.Service
import java.net.URL


@Service
interface IS3Service {
    fun createBucket(bucket: String)
    fun upload(bucket: String, key: String, data: ByteArray)
    fun download(bucket: String, key: String): ByteArray
    fun list(bucket: String): List<String>
    fun delete(bucket: String, key: String)
    fun presignedDownload(bucket: String, key: String): URL
    fun presignedUpload(bucket: String, key: String): URL
}