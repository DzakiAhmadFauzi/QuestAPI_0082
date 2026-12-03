package com.example.pertemuan11.apiservice

import retrofit2.http.GET
import retrofit2.http.Body
import retrofit2.http.POST
import com.example.pertemuan11.modeldata.DataSiswa
import retrofit2.http.Query
import retrofit2.http.PUT
import retrofit2.http.DELETE

interface ServiceApiSiswa {
    @GET("bacaTeman.php")
    suspend fun getSiswa(): List<DataSiswa>


}