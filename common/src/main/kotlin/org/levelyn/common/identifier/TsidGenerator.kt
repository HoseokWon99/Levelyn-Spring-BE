package org.levelyn.common.identifier

import com.github.f4b6a3.tsid.TsidFactory
import org.levelyn.common.utils.SystemEnv

object TsidGenerator {
    private val _tsidFactory = TsidFactory.newInstance256(SystemEnv.serverId)
    fun generate(): Long = _tsidFactory.create().toLong()
}
