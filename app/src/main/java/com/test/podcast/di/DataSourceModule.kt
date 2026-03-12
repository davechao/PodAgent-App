package com.test.podcast.di

import com.test.podcast.datasource.PodcastDataSource
import com.test.podcast.datasource.PodcastDataSourceImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class DataSourceModule {

    @Binds
    @Singleton
    abstract fun bindPodcastDataSource(
        impl: PodcastDataSourceImpl
    ): PodcastDataSource
}