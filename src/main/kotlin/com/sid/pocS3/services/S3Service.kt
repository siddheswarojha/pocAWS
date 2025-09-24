package com.sid.pocS3.services


import org.springframework.stereotype.Service
import software.amazon.awssdk.core.sync.RequestBody
import software.amazon.awssdk.services.s3.S3Client
import software.amazon.awssdk.services.s3.model.*
import software.amazon.awssdk.services.s3.presigner.S3Presigner
import software.amazon.awssdk.services.s3.presigner.model.GetObjectPresignRequest
import software.amazon.awssdk.services.s3.presigner.model.PutObjectPresignRequest
import java.net.URL
import java.time.Duration



@Service
class S3Service(
    private val s3: S3Client,
    private val presigner: S3Presigner
) : IS3Service {

    override fun createBucket(bucket: String) {
        try {
            s3.headBucket { it.bucket(bucket) }
        } catch (e: S3Exception) {
            if (e.statusCode() == 404) {
                s3.createBucket { it.bucket(bucket) }
            } else {
                throw e
            }
        }
    }

    override fun upload(bucket: String, key: String, data: ByteArray) {
        createBucket(bucket)
        s3.putObject(
            { it.bucket(bucket).key(key) },
            RequestBody.fromBytes(data)
        )
    }

    override fun download(bucket: String, key: String): ByteArray =
        s3.getObjectAsBytes { it.bucket(bucket).key(key) }.asByteArray()

    override fun list(bucket: String): List<String> =
        s3.listObjectsV2 { it.bucket(bucket) }
            .contents()
            .map { it.key() }

    override fun delete(bucket: String, key: String) {
        s3.deleteObject { it.bucket(bucket).key(key) }
    }

    override fun presignedDownload(bucket: String, key: String): URL {
        val getObjectRequest = GetObjectRequest.builder()
            .bucket(bucket)
            .key(key)
            .build()

        val presignRequest = GetObjectPresignRequest.builder()
            .signatureDuration(Duration.ofMinutes(10))
            .getObjectRequest(getObjectRequest)
            .build()

        return presigner.presignGetObject(presignRequest).url()
    }


    override fun presignedUpload(bucket: String, key: String): URL =
        presigner.presignPutObject(
            PutObjectPresignRequest.builder()
                .putObjectRequest { it.bucket(bucket).key(key) }
                .signatureDuration(Duration.ofMinutes(10))
                .build()
        ).url()


}
