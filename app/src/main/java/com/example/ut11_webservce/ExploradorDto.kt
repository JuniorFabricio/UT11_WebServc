package com.example.ut11_webservce

data class ExploradorDto(
    val id: Int,
    val name: String,
    val username: String,
    val email: String,
    val address: AddressDto,
    val company: CompanyDto
)

data class AddressDto(val city: String)
data class CompanyDto(val name: String)