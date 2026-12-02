package com.example.pertemuan11.apiservice

import retrofit2.http.GET
import retrofit2.http.Body
import retrofit2.http.POST
import com.example.pertemuan11.modeldata.DataSiswa

interface ServiceApiSiswa {
    @GET("bacaTeman.php")
    suspend fun getSiswa(): List<DataSiswa>


}