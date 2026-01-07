package org.levelyn.resources.service

import kotlinx.coroutines.runBlocking
import org.levelyn.game.Regions
import org.levelyn.resources.mapper.RegionMapper
import org.levelyn.resources.repository.RegionsRepository
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.context.event.ApplicationStartedEvent
import org.springframework.context.event.EventListener
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.client.HttpClientErrorException

@Service
class RegionsServiceImpl(
    private val _regionsRepo: RegionsRepository,
    private val _mapper: RegionMapper,
    @param:Value($$"${game.regions.interval}")
    private val _interval: Long,
) : RegionsService {
    private final var _nRegions: Long = 0
    private final val _logger: Logger = LoggerFactory.getLogger(javaClass)

    @EventListener
    fun onApplicationStarted(event: ApplicationStartedEvent) {
        runBlocking {
            _nRegions = _regionsRepo.count()
            _logger.info("${event.springApplication}: Loaded $_nRegions regions")
        }
    }

    override suspend fun getRegion(currentPosition: Long): Regions.Region {
        return _regionsRepo.findById((currentPosition / _interval) % _nRegions + 1)
            ?.let(_mapper::entityToMessage)
            ?: throw HttpClientErrorException(HttpStatus.NOT_FOUND)
    }
}
