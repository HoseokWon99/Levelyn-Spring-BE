package org.levelyn.resources.listener

import kotlinx.coroutines.runBlocking
import org.levelyn.resources.repository.ItemsRepository
import org.levelyn.resources.repository.RandomItemsRepository
import org.springframework.boot.context.event.ApplicationStartedEvent
import org.springframework.context.event.EventListener
import org.springframework.scheduling.annotation.Async
import org.springframework.stereotype.Component

@Component
class ApplicationStartedEventListener(
    private val _itemsRepo: ItemsRepository,
    private val _randomItemsRepo: RandomItemsRepository,
) {
    @Async
    @EventListener
    fun initRandomItemsRepository(event: ApplicationStartedEvent) {
        runBlocking {

        }
    }
}
