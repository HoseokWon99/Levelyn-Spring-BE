package org.levelyn.common.outbox

interface OutboxService {
    suspend fun enqueue(msg: Any)
    suspend fun publishAll()
}
