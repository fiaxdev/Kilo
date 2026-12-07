package com.fiax.kilo.core.domain.usecase

import com.fiax.kilo.core.domain.repository.KiloRepository
import com.fiax.kilo.core.model.KiloTarget

class GetTargetsUseCase(
    private val repository: KiloRepository
) {
    suspend operator fun invoke(): List<KiloTarget> {
        return repository.getTargets()
    }
}
