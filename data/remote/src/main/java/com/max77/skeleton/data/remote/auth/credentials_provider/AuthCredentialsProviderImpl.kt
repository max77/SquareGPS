package com.max77.skeleton.data.remote.auth.credentials_provider

class AuthCredentialsProviderImpl : AuthCredentialsProvider {
    override suspend fun getAuthCredentials(): AuthCredentials {
        // TODO: Security hole. Use for demonstration only.
        return AuthCredentials("demo-eu@navixy.com", "123456")
    }
}