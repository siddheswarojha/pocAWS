package com.sid.pocS3.request

data class UploadRequest(
    val filename: String,
    val contentBase64: String
)
