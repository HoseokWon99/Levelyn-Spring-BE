package org.levelyn.resources.service

import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.runBlocking
import org.levelyn.game.Items
import org.levelyn.resources.domain.RandomItem
import org.levelyn.resources.mapper.ItemMapper
import org.levelyn.resources.repository.ItemsRepository
import org.levelyn.resources.repository.RandomItemsRepository
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.boot.context.event.ApplicationStartedEvent
import org.springframework.context.event.EventListener
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.client.HttpClientErrorException
import kotlin.random.Random

@Service
class RandomItemsServiceImpl(
    private val _itemsRepo: ItemsRepository,
    private val _randomItemsRepo: RandomItemsRepository,
    private val _mapper: ItemMapper,
) : RandomItemsService {
    private final val _logger: Logger = LoggerFactory.getLogger(javaClass)
    private final var _maxScore: Double = 0.0

    @EventListener
    fun onApplicationStarted(event: ApplicationStartedEvent) {
        runBlocking {
            _itemsRepo.findAll()
                .map {
                    _maxScore += it.weight
                    RandomItem(it.id, _maxScore)
                }
                .toList()
                .let { _randomItemsRepo.saveAll(it) }
        }

        _logger.info("${event.springApplication}: random items repository initialized")
    }

    override suspend fun pickItem(): Items.Item {
        val minScore = Random.nextDouble(_maxScore)

        val item = _randomItemsRepo.findItemIdByScoreBetween(minScore, _maxScore)
            ?.let { _itemsRepo.findById(it) }
            ?: throw HttpClientErrorException(HttpStatus.INTERNAL_SERVER_ERROR, "No items found")

        return _mapper.entityToMessage(item)
    }
}
