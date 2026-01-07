package org.levelyn.inventory.config

import io.grpc.ManagedChannel
import io.grpc.ManagedChannelBuilder
import org.levelyn.game.ItemsServiceGrpc
import org.levelyn.game.SkillsServiceGrpc
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class GrpcConfig(
    @param:Value($$"${grpc.hosts.resource}")
    private val _host: String,
    @param:Value($$"${grpc.ports.resource}")
    private val _port: Int,
) {
    @Bean
    fun managedChannel(): ManagedChannel {

        return ManagedChannelBuilder
            .forAddress(_host, _port)
            .usePlaintext()
            .build()
    }

    @Bean
    fun skillsServiceBlockingStub(channel: ManagedChannel): SkillsServiceGrpc.SkillsServiceBlockingStub =
        SkillsServiceGrpc.newBlockingStub(channel)

    @Bean
    fun itemsServiceStub(channel: ManagedChannel): ItemsServiceGrpc.ItemsServiceBlockingStub =
        ItemsServiceGrpc.newBlockingStub(channel)
}
