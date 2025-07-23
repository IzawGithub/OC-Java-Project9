package com.medilabosolutions.crud.factories

import com.medilabosolutions.controllers.UserController
import com.medilabosolutions.databases.MapDatabase
import com.medilabosolutions.models.UserAdmin
import com.medilabosolutions.repositories.UserRepository
import kotlinx.coroutines.reactor.mono
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import kotlin.uuid.ExperimentalUuidApi

@Configuration
@ConditionalOnProperty(UserController.CONDITIONAL)
@OptIn(ExperimentalUuidApi::class)
internal class UserRepositoryFactory {
    @Bean
    @ConditionalOnMissingBean(UserRepository::class)
    internal fun map() =
        UserRepository(MapDatabase()).also {
            mono { it.tryCreate(UserAdmin.ADMIN, UserAdmin.ADMIN) }.subscribe()
        }
}
