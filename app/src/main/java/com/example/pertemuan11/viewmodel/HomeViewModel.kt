package com.example.pertemuan11.viewmodel

import com.example.pertemuan11.modeldata.DataSiswa
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import java.io.IOException
import android.net.http.HttpException

sealed interface StatusUiSiswa {
    data class Success(val siswa: List<DataSiswa> = listOf()) :
        StatusUiSiswa
    object Error : StatusUiSiswa
    object Loading : StatusUiSiswa
}
class HomeViewModel(private val repositoryDataSiswa:
                    RepositoryDataSiswa): ViewModel() {
    var listSiswa: StatusUiSiswa by mutableStateOf(StatusUiSiswa
        .Loading)
        private set

    init{
        loadSiswa()
    }

    fun loadSiswa(){
        viewModelScope.launch {
            listSiswa = StatusUiSiswa.Loading
            listSiswa = try {
                StatusUiSiswa.Success(repositoryDataSiswa.getDataSiswa
                    ())
            } catch (e:IOException){
                StatusUiSiswa.Error
            } catch (e:HttpException){
                StatusUiSiswa.Error
            } catch (e: Exception) {
                StatusUiSiswa.Error
            }
        }
    }

}