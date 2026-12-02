package com.example.pertemuan11.repositori

import com.example.pertemuan11.modeldata.DataSiswa
import com.example.pertemuan11.apiservice.ServiceApiSiswa

interface RepositoryDataSiswa {
    suspend fun getDataSiswa(): List<DataSiswa>
