package czb.myapplication;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import czb.myapplication.network.ApiService;
import czb.myapplication.network.RetrofitClient;
import czb.myapplication.network.model.LoginRequest;
import czb.myapplication.network.model.LoginResponse;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText emailEditText;
    private EditText passwordEditText;
    private Button loginButton;
    private TextView resultTextView;

    private ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        emailEditText = findViewById(R.id.emailEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        loginButton = findViewById(R.id.loginButton);
        resultTextView = findViewById(R.id.resultTextView);

        apiService = RetrofitClient.getApiService();

        loginButton.setOnClickListener(view -> loginUser());
    }

    private void loginUser() {
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString();

        if (TextUtils.isEmpty(email)) {
            emailEditText.setError(getString(R.string.email_required));
            return;
        }

        if (TextUtils.isEmpty(password)) {
            passwordEditText.setError(getString(R.string.password_required));
            return;
        }

        loginButton.setEnabled(false);
        resultTextView.setText(R.string.logging_in);

        LoginRequest loginRequest = new LoginRequest(email, password);

        apiService.login(loginRequest).enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(
                    Call<LoginResponse> call,
                    Response<LoginResponse> response
            ) {
                loginButton.setEnabled(true);

                if (response.isSuccessful() && response.body() != null) {
                    LoginResponse loginResponse = response.body();
                    saveToken(loginResponse.getToken());

                    String firstName = loginResponse.getUser() != null
                            ? loginResponse.getUser().getFirstName()
                            : "";

                    Intent intent = new Intent(MainActivity.this, HomeActivity.class);
                    intent.putExtra("firstName", firstName);
                    startActivity(intent);
                    finish();                } else {
                    resultTextView.setText(R.string.invalid_login);
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable throwable) {
                loginButton.setEnabled(true);
                resultTextView.setText(
                        getString(
                                R.string.connection_error,
                                throwable.getMessage()
                        )
                );
            }
        });
    }

    private void saveToken(String token) {
        SharedPreferences preferences =
                getSharedPreferences("dating_app_preferences", MODE_PRIVATE);

        preferences.edit()
                .putString("jwt_token", token)
                .apply();
    }
}