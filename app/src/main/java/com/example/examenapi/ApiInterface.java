package com.example.examenapi;

import com.example.examenapi.Empresa;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface ApiInterface {
    @GET("empresas/")
    Call<List<Empresa>> getAllEmpresas();

    @POST("empresas/")
    Call<Empresa> postEmpresa(@Body Empresa empresa);

    @DELETE("empresas/{id}/")
    Call<Void> deleteEmpresa(@Path("IdEmpresa") int id);
}