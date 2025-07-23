package com.medilabosolutions.crud.factories

import com.medilabosolutions.controllers.ConsultationController
import com.medilabosolutions.databases.MapDatabase
import com.medilabosolutions.repositories.ConsultationRepository
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import kotlin.uuid.ExperimentalUuidApi

@Configuration
@ConditionalOnProperty(ConsultationController.CONDITIONAL)
@OptIn(ExperimentalUuidApi::class)
internal class ConsultationRepositoryFactory {
    @Bean
    @ConditionalOnMissingBean(ConsultationRepository::class)
    internal fun map() = ConsultationRepository(MapDatabase())
}
