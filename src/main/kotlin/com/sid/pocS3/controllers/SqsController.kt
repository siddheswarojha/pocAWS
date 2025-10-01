package com.sid.pocS3.controllers


import com.sid.pocS3.services.ISqsConsumerService
import com.sid.pocS3.services.ISqsService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/sqs")
class SqsController(
    private val sqsService: ISqsService,
    private val sqsConsumerService: ISqsConsumerService
) {

    @PostMapping("/send")
    fun sendMessage(@RequestBody message: String) {
        sqsService.sendMessage(message)
    }

    @PostMapping("/poll")
    fun pollMessages() {
        sqsConsumerService.pollMessages()
    }
}
