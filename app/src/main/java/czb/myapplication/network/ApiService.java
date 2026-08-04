package czb.myapplication.network;

import czb.myapplication.network.model.LoginRequest;
import czb.myapplication.network.model.LoginResponse;
import czb.myapplication.network.model.ProfileResponse;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;

public interface ApiService {

    @POST("api/auth/login")
    Call<LoginResponse> login(@Body LoginRequest request);

    @GET("api/users/me")
    Call<ProfileResponse> getMyProfile(
            @Header("Authorization") String authorizationHeader
    );
}