package org.levelyn.common.annotation.extractor

import org.levelyn.common.annotation.TargetAggregateId
import kotlin.reflect.full.findAnnotation
import kotlin.reflect.full.memberProperties
import kotlin.reflect.jvm.isAccessible

object TargetAggregateIdExtractor {
    fun extract(obj: Any): Any {
        val clazz = obj::class

        val prop = clazz.memberProperties
            .firstOrNull { it.findAnnotation<TargetAggregateId>() != null }
            ?: throw IllegalArgumentException("TargetAggregateId annotation not found on ${clazz.qualifiedName}")

        return prop.apply { isAccessible = true }.getter.call(obj)
            ?: throw IllegalArgumentException("TargetAggregateId annotation not found on ${clazz.qualifiedName}")
    }
}
