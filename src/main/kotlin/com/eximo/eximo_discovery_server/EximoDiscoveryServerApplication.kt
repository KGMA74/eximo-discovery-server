package com.eximo.eximo_discovery_server

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer

@SpringBootApplication
@EnableEurekaServer
class EximoDiscoveryServerApplication

fun main(args: Array<String>) {
	runApplication<EximoDiscoveryServerApplication>(*args)
}
