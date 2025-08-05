package com.example.app2testcompose.screens.registration

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app2testcompose.modelEntity.User
import com.example.app2testcompose.repository.RegistrationRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch
import java.security.MessageDigest
import javax.inject.Inject

@HiltViewModel
class RegistrationViewModel @Inject constructor(private val repo: RegistrationRepository): ViewModel() {

    private val _toastMessage = MutableStateFlow<String?>(null)
    val toastMessage: StateFlow<String?> = _toastMessage

    fun checkLoginAndPassword(login: String, password: String){
        viewModelScope.launch(Dispatchers.IO) {
            val hashPassword = getHashPassword(password)
            val listHashPasswords = repo.getAllHashPasswords()
            if (listHashPasswords.contains(hashPassword)){
                _toastMessage.value = "Create a new password"
            }else{
                registerUser(login, hashPassword)
            }
        }
    }

    private fun getHashPassword(password: String): String{
        val bytes = MessageDigest.getInstance("SHA-256").digest(password.toByteArray())
        return bytes.joinToString(""){"%02x".format(it)}
    }

    private fun registerUser(login: String, hashPassword: String){
        viewModelScope.launch(Dispatchers.IO) {
            val user = User(name = login, hashPassword = hashPassword)
            val answer = repo.registerUser(user)
            if(answer > 0){
                _toastMessage.value = "you have successfully registered!"
            }else{
                _toastMessage.value = "registration error..."
            }
        }
    }

    fun toastMessageClear(){
        _toastMessage.value = null
    }

}