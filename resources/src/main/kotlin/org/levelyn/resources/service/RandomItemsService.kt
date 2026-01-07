package org.levelyn.resources.service

import org.levelyn.game.Items

interface RandomItemsService {
    suspend fun pickItem(): Items.Item
}
