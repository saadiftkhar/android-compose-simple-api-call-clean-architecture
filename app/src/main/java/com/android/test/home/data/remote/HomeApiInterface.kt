package com.android.test.home.data.remote

import com.android.test.common.api.ApiEndPoints
import com.android.test.home.domain.entity.GetProductsResponse
import retrofit2.Response
import retrofit2.http.GET

interface HomeApiInterface {

    @GET(ApiEndPoints.GET_PRODUCTS)
    suspend fun getProducts(): Response<GetProductsResponse>

}