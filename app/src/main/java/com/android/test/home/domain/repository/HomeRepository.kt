package com.android.test.home.domain.repository

import com.android.test.base.network.NetworkResult
import com.android.test.home.domain.entity.GetProductsResponse
import kotlinx.coroutines.flow.Flow

interface HomeRepository {
    suspend fun getProducts(): Flow<NetworkResult<GetProductsResponse>>
}