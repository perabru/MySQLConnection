package com.perabru.mysqlconnection

import retrofit2.Call
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    @GET("listar_alunos.php")
    fun listar(): Call<List<Aluno>>

    @FormUrlEncoded
    @POST("inserir.php")
    fun inserir(
        @Field("nome") nome: String,
        @Field("curso") curso: String
    ): Call<Void>

    @FormUrlEncoded
    @POST("atualizar.php")
    fun atualizar(
        @Field("id") id: Int,
        @Field("nome") nome: String,
        @Field("curso") curso: String
    ): Call<Void>

    @FormUrlEncoded
    @POST("deletar.php")
    fun deletar(
        @Field("id") id: Int
    ): Call<Void>
}