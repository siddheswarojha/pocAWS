package com.sid.pocS3.services

import org.springframework.beans.factory.annotation.Value
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Service
import software.amazon.awssdk.services.sqs.SqsClient
import software.amazon.awssdk.services.sqs.model.DeleteMessageRequest
import software.amazon.awssdk.services.sqs.model.GetQueueUrlRequest
import software.amazon.awssdk.services.sqs.model.ReceiveMessageRequest

@Service
class SqsConsumerServiceImpl(
    private val sqsClient: SqsClient,
    @Value("\${aws.sqs.queue-name}") private val queueName: String
) : ISqsConsumerService {

    @Scheduled(fixedRate = 5000)
    override fun pollMessages() {
        val queueUrl = sqsClient.getQueueUrl(
            GetQueueUrlRequest.builder().queueName(queueName).build()
        ).queueUrl()

        val messages = sqsClient.receiveMessage(
            ReceiveMessageRequest.builder()
                .queueUrl(queueUrl)
                .maxNumberOfMessages(5)
                .waitTimeSeconds(1)
                .build()
        ).messages()

        messages.forEach { msg ->
            println("message: ${msg.body()}")
            sqsClient.deleteMessage(
                DeleteMessageRequest.builder()
                    .queueUrl(queueUrl)
                    .receiptHandle(msg.receiptHandle())
                    .build()
            )
        }
    }
}
