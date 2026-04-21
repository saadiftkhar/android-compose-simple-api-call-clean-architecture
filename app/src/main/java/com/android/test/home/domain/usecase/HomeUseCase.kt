package com.android.test.home.domain.usecase

import com.android.test.base.network.NetworkResult
import com.android.test.home.domain.entity.GetProductsResponse
import com.android.test.home.domain.repository.HomeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class GetProductUseCase @Inject constructor(
    private val homeRepository: HomeRepository
) {
    suspend operator fun invoke(): Flow<NetworkResult<GetProductsResponse>> {
        return homeRepository.getProducts()
    }

}
