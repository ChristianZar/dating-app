package czb.myapplication;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import czb.myapplication.network.ApiService;
import czb.myapplication.network.RetrofitClient;
import czb.myapplication.network.model.ProfileResponse;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProfileActivity extends AppCompatActivity {

    private TextView nameTextView;
    private TextView emailTextView;
    private TextView ageTextView;
    private TextView genderTextView;
    private TextView cityTextView;
    private TextView lookingForTextView;
    private TextView bioTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        nameTextView = findViewById(R.id.nameTextView);
        emailTextView = findViewById(R.id.emailTextView);
        ageTextView = findViewById(R.id.ageTextView);
        genderTextView = findViewById(R.id.genderTextView);
        cityTextView = findViewById(R.id.cityTextView);
        lookingForTextView = findViewById(R.id.lookingForTextView);
        bioTextView = findViewById(R.id.bioTextView);

        loadProfile();
    }

    private void loadProfile() {

        SharedPreferences preferences =
                getSharedPreferences("dating_app_preferences", MODE_PRIVATE);

        String token = preferences.getString("jwt_token", "");

        ApiService apiService = RetrofitClient.getApiService();

        apiService.getMyProfile("Bearer " + token)
                .enqueue(new Callback<ProfileResponse>() {

                    @Override
                    public void onResponse(
                            Call<ProfileResponse> call,
                            Response<ProfileResponse> response
                    ) {

                        if (response.isSuccessful() && response.body() != null) {

                            ProfileResponse profile = response.body();

                            nameTextView.setText(
                                    profile.getFirstName() + " " +
                                            profile.getLastName());

                            emailTextView.setText(
                                    "Email: " + profile.getEmail());

                            ageTextView.setText(
                                    "Age: " + profile.getAge());

                            genderTextView.setText(
                                    "Gender: " + profile.getGender());

                            cityTextView.setText(
                                    "City: " + profile.getCity());

                            lookingForTextView.setText(
                                    "Looking For: " +
                                            profile.getLookingFor());

                            bioTextView.setText(
                                    "Bio: " + profile.getBio());
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<ProfileResponse> call,
                            Throwable t
                    ) {

                        bioTextView.setText(
                                "Connection Error");
                    }
                });
    }
}