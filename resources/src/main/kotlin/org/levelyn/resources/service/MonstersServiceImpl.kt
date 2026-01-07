package org.levelyn.resources.service

import org.levelyn.game.Regions
import org.levelyn.resources.mapper.MonsterMapper
import org.levelyn.resources.repository.MonstersRepository
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.client.HttpClientErrorException

@Service
class MonstersServiceImpl(
    private val _monstersRepo: MonstersRepository,
    private val _mapper: MonsterMapper,
) : MonstersService {
    override suspend fun pickMonster(regionId: Long): Regions.Monster {
        return _monstersRepo.findAllByRegionId(regionId).randomOrNull()
            ?.let(_mapper::entityToMessage)
            ?: throw HttpClientErrorException(HttpStatus.NOT_FOUND)
    }
}
