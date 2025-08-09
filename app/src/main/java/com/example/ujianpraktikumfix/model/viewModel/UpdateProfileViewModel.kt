package com.example.ujianpraktikumfix.model.viewModel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ujianpraktikumfix.service.api.ApiClient
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File

class UpdateProfileViewModel : ViewModel() {
    private val api = ApiClient.instance
    var messageState = mutableStateOf("")
        private set

    fun updateProfile(token: String, nmLengkap: String, email: String, username: String, imageFile: File?) {
        viewModelScope.launch {
            try {
                // Konversi text field ke RequestBody
                val nmRequest = nmLengkap.toRequestBody("text/plain".toMediaTypeOrNull())
                val emailRequest = email.toRequestBody("text/plain".toMediaTypeOrNull())
                val usernameRequest = username.toRequestBody("text/plain".toMediaTypeOrNull())

                // Konversi image file ke MultipartBody.Part (jika ada)
                val fotoPart = imageFile?.let {
                    val requestFile = it.readBytes().toRequestBody("image/*".toMediaTypeOrNull())
                    MultipartBody.Part.createFormData("foto", it.name, requestFile)
                }

                // Call API
                val response = api.updateProfile("Bearer $token", nmRequest, emailRequest, usernameRequest, fotoPart)

                if (response.isSuccessful) {
                    messageState.value = "✅ Profile updated successfully"
                } else {
                    messageState.value = "❌ Update failed: ${response.message()}"
                }
            } catch (e: Exception) {
                messageState.value = "⚠ Error: ${e.message}"
            }
        }
    }
}
