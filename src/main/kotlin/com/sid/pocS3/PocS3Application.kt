package com.sid.pocS3

import com.sid.pocS3.properties.AwsS3Properties
import com.sid.pocS3.properties.AwsSqsProperties
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.boot.runApplication


@SpringBootApplication(exclude = [DataSourceAutoConfiguration::class])
@EnableConfigurationProperties(AwsS3Properties::class, AwsSqsProperties::class)
class PocS3Application

fun main(args: Array<String>) {
	runApplication<PocS3Application>(*args)
}
