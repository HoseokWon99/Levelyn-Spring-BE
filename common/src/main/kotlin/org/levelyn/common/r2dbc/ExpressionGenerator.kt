package org.levelyn.common.r2dbc

import org.levelyn.common.entity.EntityBase
import kotlin.reflect.KClass

class ExpressionGenerator<E : EntityBase>(
    val entityClazz: KClass<E>
) {
}
