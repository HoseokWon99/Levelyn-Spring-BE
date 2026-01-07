package org.levelyn.common.config

import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.data.redis.connection.ReactiveRedisConnectionFactory
import org.springframework.data.redis.connection.RedisPassword
import org.springframework.data.redis.connection.RedisStandaloneConfiguration
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory
import org.springframework.data.redis.core.ReactiveRedisTemplate
import org.springframework.data.redis.serializer.RedisSerializationContext


@Configuration
class RedisConfig(
    @param:Value("\${spring.data.redis.host}")
    private val _host: String,
    @param:Value("\${spring.data.redis.port}")
    private val _port: Int,
    @param:Value("\${spring.data.redis.username}")
    private val _username: String,
    @param:Value("\${spring.data.redis.password}")
    private val _password: String,
    @param:Value("\${spring.data.redis.database}")
    private val _database: Int,
) {
    @Bean
    fun reactiveRedisConnectionFactory(): ReactiveRedisConnectionFactory {
        val options = RedisStandaloneConfiguration(_host, _port)
        options.username = _username
        options.password = RedisPassword.of(_password)
        options.database = _database
        return LettuceConnectionFactory(options)
    }

    @Bean
    fun redisSerializationContext(): RedisSerializationContext<String, Any> {
        return  RedisSerializationContext.newSerializationContext<String, Any>().build()
    }

    @Bean
    fun reactiveRedisTemplate(
        connFactory: ReactiveRedisConnectionFactory,
        ctx: RedisSerializationContext<String, Any>,
    ): ReactiveRedisTemplate<String, Any> = ReactiveRedisTemplate(connFactory, ctx)
}
