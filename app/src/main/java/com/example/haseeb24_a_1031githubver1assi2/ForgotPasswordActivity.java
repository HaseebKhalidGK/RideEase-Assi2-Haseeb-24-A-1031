package com.example.haseeb24_a_1031githubver1assi2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class ForgotPasswordActivity extends AppCompatActivity {

    private TextInputEditText etForgotEmail;
    private Button btnSendRecovery;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        etForgotEmail = findViewById(R.id.etForgotEmail);
        btnSendRecovery = findViewById(R.id.btnSendRecovery);

        btnSendRecovery.setOnClickListener(v -> {
            String email = etForgotEmail.getText() != null ? etForgotEmail.getText().toString().trim() : "";
            if (email.isEmpty()) {
                etForgotEmail.setError(getString(R.string.error_empty_field));
                etForgotEmail.requestFocus();
                return;
            }

            Toast.makeText(this, "Recovery code sent to " + email, Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(ForgotPasswordActivity.this, ResetPasswordActivity.class);
            intent.putExtra("USER_EMAIL", email);
            startActivity(intent);
            finish();
        });
    }
}
