package com.example.examenapi;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;


public class MainActivity extends AppCompatActivity {
    Button btnAgregarEmpresa;
    EditText etEmpresa, etTelefono, etDomicilio, etObservaciones, etContacto, etAbreviatura;
    RecyclerView recyclerView;
    EmpresaAdapter adapter;
    ConnectivityManager connectivityManager;
    NetworkUtils networkUtils;
    boolean isConected = false;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        recyclerView = findViewById(R.id.rvEmpresas);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));



        btnAgregarEmpresa = findViewById(R.id.btnAgregarEmpresa);



        etTelefono = findViewById(R.id.etTelefono);
        etDomicilio = findViewById(R.id.etDomicilio);
        etEmpresa = findViewById(R.id.etEmpresa);
        etObservaciones = findViewById(R.id.etObservaciones);
        etContacto = findViewById(R.id.etContacto);
        etAbreviatura = findViewById(R.id.etAbreviatura);


        btnAgregarEmpresa.setOnClickListener(v -> {
            if (isConected) {
                agregarEmpresa();
            } else {
                Toast.makeText(MainActivity.this, "Conectese para seguir", Toast.LENGTH_SHORT).show();
            }
        });

        verificarRed();
        cargarEmpresas();

    }
    private void cargarEmpresas(){
        if(isConected){
            Call<List<Empresa>> call = RetrofitInstance.getApiInterface().getAllEmpresas();
            call.enqueue(new Callback<List<Empresa>>() {
                @Override
                public void onResponse(Call<List<Empresa>> call, Response<List<Empresa>> response) {
                    if (response.isSuccessful() && response.body() != null) {
                        List<Empresa> listaEmpresas = response.body();

                        DBHelper db = new DBHelper(MainActivity.this);
                        for (Empresa emp : listaEmpresas) {
                            db.insertarOActualizar(emp);
                        }

                        adapter = new EmpresaAdapter(MainActivity.this, listaEmpresas);
                        recyclerView.setAdapter(adapter);
                    } else {
                        Toast.makeText(MainActivity.this, "Error en la respuesta del servidor", Toast.LENGTH_SHORT).show();
                    }
                }
                @Override
                public void onFailure(Call<List<Empresa>> call, Throwable t) {
                    Toast.makeText(MainActivity.this, "Error de red: " + t.getMessage(), Toast.LENGTH_LONG).show();
                    //Log.e("error","",t);
                }
            });
        }else{
            DBHelper db = new DBHelper(this);
            ArrayList<Empresa> lista = db.obtenerEmpresas();
            Log.d("DB", "Empresas en BD: " + lista.size());
            for(Empresa e: lista){
                Log.d("DB", e.getNombre());
                Log.d("DB", e.getTelefono());
            }
            if (lista.size() == 0) {
                Toast.makeText(this, "No hay datos locales", Toast.LENGTH_SHORT).show();
            }
            adapter = new EmpresaAdapter(this, lista);
            recyclerView.setAdapter(adapter);
        }
    }

    private void agregarEmpresa() {
        if (validarCampos(etEmpresa) ||
                validarCampos(etTelefono) ||
                validarCampos(etDomicilio) ||
                validarCampos(etContacto) ||
                validarCampos(etAbreviatura)) {

            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }
        Empresa empresa = new Empresa(
                etEmpresa.getText().toString(),
                etTelefono.getText().toString(),
                etDomicilio.getText().toString(),
                etObservaciones.getText().toString(),
                etContacto.getText().toString(),
                etAbreviatura.getText().toString());

        Call<Empresa> call = RetrofitInstance.getApiInterface().postEmpresa(empresa);
        call.enqueue(new Callback<Empresa>() {

            @Override
            public void onResponse(Call<Empresa> call, Response<Empresa> response) {
                if (response.isSuccessful()) {
                    Empresa empresa = response.body();
                    Toast.makeText(MainActivity.this, "Post created successfully:" + empresa.getNombre(), Toast.LENGTH_SHORT).show();
                    cargarEmpresas();
                    limpiarCampos();
                } else {
                    try {
                        Log.d("POST_DATA", new Gson().toJson(empresa));
                        int statusCode = response.code();
                        String errorBody = response.errorBody() != null ? response.errorBody().string() : "Sin detalles";
                        Log.e("API_ERROR", "Código: " + statusCode + ", Detalle: " + errorBody);
                    } catch (Exception e) {
                        Log.e("API_ERROR", "Error al leer el cuerpo del error", e);
                    }
                }
            }

            @Override
            public void onFailure(Call<Empresa> call, Throwable t) {
                Log.e("error", "", t);
                Toast.makeText(MainActivity.this, "Error de red: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    private void verificarRed() {
        connectivityManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);

        networkUtils = new NetworkUtils(new NetworkUtils.NetworkListener() {
            @Override
            public void onNetworkAvailable() {
                runOnUiThread(() -> {
                    Toast.makeText(MainActivity.this, "Internet disponible", Toast.LENGTH_SHORT).show();
                    isConected = true;
                    cargarEmpresas();
                });
            }
            @Override
            public void onNetworkLost() {
                runOnUiThread(() -> {
                    Toast.makeText(MainActivity.this, "Sin internet", Toast.LENGTH_SHORT).show();
                    isConected = false;
                    cargarEmpresas();
                });
            }
        });
        connectivityManager.registerDefaultNetworkCallback(networkUtils);
    }
    private void limpiarCampos() {
        etObservaciones.setText("");
        etContacto.setText("");
        etAbreviatura.setText("");
        etEmpresa.setText("");
        etTelefono.setText("");
        etDomicilio.setText("");
    }
    private boolean validarCampos(EditText et) {
        return et.getText().toString().trim().isEmpty();
    }
}