package com.sid.pocS3.properties


import org.springframework.boot.context.properties.ConfigurationProperties
@ConfigurationProperties("aws.s3")
data class AwsS3Properties(
    var endpoint: String = "",
    var region: String = "",
    var accessKey: String = "",
    var secretKey: String = ""
)
