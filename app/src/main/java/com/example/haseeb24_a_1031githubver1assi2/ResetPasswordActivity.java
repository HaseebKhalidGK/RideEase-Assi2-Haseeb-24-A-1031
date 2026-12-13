package com.example.haseeb24_a_1031githubver1assi2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class ResetPasswordActivity extends AppCompatActivity {

    private TextInputEditText etNewPassword, etConfirmNewPassword;
    private Button btnResetPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);

        etNewPassword = findViewById(R.id.etNewPassword);
        etConfirmNewPassword = findViewById(R.id.etConfirmNewPassword);
        btnResetPassword = findViewById(R.id.btnResetPassword);

        btnResetPassword.setOnClickListener(v -> validateAndReset());
    }

    private void validateAndReset() {
        String password = etNewPassword.getText() != null ? etNewPassword.getText().toString().trim() : "";
        String confirm = etConfirmNewPassword.getText() != null ? etConfirmNewPassword.getText().toString().trim() : "";

        if (password.isEmpty()) {
            etNewPassword.setError(getString(R.string.error_empty_field));
            etNewPassword.requestFocus();
            return;
        }

        if (password.length() < 6) {
            etNewPassword.setError(getString(R.string.error_short_password));
            etNewPassword.requestFocus();
            return;
        }

        if (!password.equals(confirm)) {
            etConfirmNewPassword.setError(getString(R.string.error_password_match));
            etConfirmNewPassword.requestFocus();
            return;
        }

        Toast.makeText(this, "Password updated successfully! Please login.", Toast.LENGTH_LONG).show();
        Intent intent = new Intent(ResetPasswordActivity.this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }
}
