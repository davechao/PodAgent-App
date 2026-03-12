package com.test.podcast.di

import com.test.podcast.repository.PodcastRepository
import com.test.podcast.repository.PodcastRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindPodcastRepository(
        impl: PodcastRepositoryImpl
    ): PodcastRepository
}