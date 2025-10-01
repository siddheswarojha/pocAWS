package com.sid.pocS3.services


interface ISqsService {
    fun sendMessage(message: String)
}
