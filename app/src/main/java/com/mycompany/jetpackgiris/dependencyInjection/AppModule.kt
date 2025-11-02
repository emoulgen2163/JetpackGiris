package com.mycompany.jetpackgiris.dependencyInjection

import android.app.Application
import androidx.room.Room
import androidx.room.RoomDatabase
import com.mycompany.jetpackgiris.data.local.ProductDatabase
import com.mycompany.jetpackgiris.data.repository.ProductRepositoryImplementation
import com.mycompany.jetpackgiris.domain.repository.ProductRepository
import com.mycompany.jetpackgiris.domain.usecase.DeleteProductUseCase
import com.mycompany.jetpackgiris.domain.usecase.GetAllProductsUseCase
import com.mycompany.jetpackgiris.domain.usecase.InsertProductUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(application: Application): ProductDatabase{
        return Room.databaseBuilder(application, ProductDatabase::class.java, ProductDatabase.DATABASE_NAME).build()
    }

    @Provides
    @Singleton
    fun provideProductRepository(database: ProductDatabase): ProductRepository {
        return ProductRepositoryImplementation(database.productDao)
    }

    @Provides
    @Singleton
    fun provideDeleteProductUseCase(productRepository: ProductRepository): DeleteProductUseCase{
        return DeleteProductUseCase(productRepository)
    }

    @Provides
    @Singleton
    fun provideInsertProductUseCase(productRepository: ProductRepository): InsertProductUseCase{
        return InsertProductUseCase(productRepository)
    }

    @Provides
    @Singleton
    fun provideGetAllProductsUseCase(productRepository: ProductRepository): GetAllProductsUseCase {
        return GetAllProductsUseCase(productRepository)
    }
}