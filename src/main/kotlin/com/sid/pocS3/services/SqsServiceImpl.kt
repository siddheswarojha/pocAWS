package com.sid.pocS3.services


import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import software.amazon.awssdk.services.sqs.SqsClient
import software.amazon.awssdk.services.sqs.model.GetQueueUrlRequest
import software.amazon.awssdk.services.sqs.model.SendMessageRequest

@Service
class SqsServiceImpl(
    private val sqsClient: SqsClient,
    @Value("\${aws.sqs.queue-name}") private val queueName: String
) : ISqsService {

    override fun sendMessage(message: String) {
        val queueUrl = sqsClient.getQueueUrl(
            GetQueueUrlRequest.builder()
                .queueName(queueName)
                .build()
        ).queueUrl()

        sqsClient.sendMessage(
            SendMessageRequest.builder()
                .queueUrl(queueUrl)
                .messageBody(message)
                .build()
        )

        println("SQS: $message")
    }
}
