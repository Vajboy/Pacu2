package com.simats.pacu.network;

import com.simats.pacu.network.models.*;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface ApiService {

    // Health check
    @GET("api/health/")
    Call<HealthResponse> health();

    // Login
    @POST("api/auth/login/")
    Call<LoginResponse> login(@Body LoginRequest body);

    // Register User
    @POST("api/auth/register/")
    Call<LoginResponse> registerUser(@Body RegisterRequest body);

    // Register Patient
    @POST("api/patients/")
    Call<PatientResponse> createPatient(@Body PatientRequest body);

    // Create Episode
    @POST("api/episodes")
    Call<EpisodeResponse> createEpisode(@Body EpisodeRequest body);

    // Add Vitals
    @POST("api/vitals/")
    Call<VitalsResponse> addVitals(@Body VitalsRequest body);

    // Get Patients
    @GET("api/patients/")
    Call<PatientsResponse> getPatients(); // Query param ?q= supported but optional
}
