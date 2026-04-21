package com.android.test.base

data class ResponseModel<T>(val successResponse: T?, val errorResponse: ErrorResponse?)