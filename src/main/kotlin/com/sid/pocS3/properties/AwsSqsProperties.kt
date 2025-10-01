package com.sid.pocS3.properties

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties("aws.sqs")
data class AwsSqsProperties(
    var endpoint: String = "",
    var region: String = "",
    var queueName: String = ""
)
