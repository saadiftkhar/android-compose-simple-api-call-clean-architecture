package com.android.test.home.data.repository

import com.android.test.base.network.BaseRepository
import com.android.test.base.network.NetworkResult
import com.android.test.home.data.remote.HomeApiInterface
import com.android.test.home.domain.repository.HomeRepository
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class HomeRepositoryImpl @Inject constructor(
    private val homeApiInterface: HomeApiInterface,
) : BaseRepository(), HomeRepository {
    override suspend fun getProducts() = flow {

        val result = safeApiCall { homeApiInterface.getProducts() }

        if (result.successResponse != null) {
            emit(NetworkResult.Success(result.successResponse))
        } else {
            emit(NetworkResult.Failure(result.toString()))
        }
    }

}