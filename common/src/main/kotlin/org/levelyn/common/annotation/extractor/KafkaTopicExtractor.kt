package org.levelyn.common.annotation.extractor

import org.levelyn.common.annotation.KafkaTopic
import kotlin.reflect.full.findAnnotation

object KafkaTopicExtractor {
    fun extract(obj: Any): String =
        obj::class.findAnnotation<KafkaTopic>()
            ?.topic
            ?: throw IllegalArgumentException("KafkaTopic annotation not found")
}
