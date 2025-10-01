package com.sid.pocS3.config

import com.sid.pocS3.properties.AwsSqsProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider
import software.amazon.awssdk.regions.Region
import software.amazon.awssdk.services.sqs.SqsClient
import software.amazon.awssdk.services.sqs.model.CreateQueueRequest
import java.net.URI

@Configuration
class SqsConfig(private val props: AwsSqsProperties) {

    @Bean
    fun sqsClient(): SqsClient {
        val client = SqsClient.builder()
            .endpointOverride(URI.create(props.endpoint))
            .region(Region.of(props.region))
            .credentialsProvider(
                StaticCredentialsProvider.create(
                    AwsBasicCredentials.create("test", "test")
                )
            )
            .build()

        // Create the queue on startup if it doesn't exist
        client.createQueue(
            CreateQueueRequest.builder()
                .queueName(props.queueName)
                .build()
        )

        return client
    }
}
