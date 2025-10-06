package com.example.clientmanager;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class LoginFragment extends Fragment {
    public LoginFragment() {}
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_login, container, false);
    }
    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        EditText etUser = view.findViewById(R.id.etUsername);
        EditText etPass = view.findViewById(R.id.etPassword);
        Button btnLogin = view.findViewById(R.id.btnLogin);
        Button btnSignUp = view.findViewById(R.id.btnSignUp);

        btnLogin.setOnClickListener(v -> {
            String u = etUser.getText().toString().trim();
            String p = etPass.getText().toString().trim();
            if (u.isEmpty() || p.isEmpty()) {
                Toast.makeText(getContext(), "Enter username/password", Toast.LENGTH_SHORT).show();
                return;
            }
            DBHelper db = new DBHelper(getContext());
            if (db.loginUser(u, p)) {
                Toast.makeText(getContext(), "Login success", Toast.LENGTH_SHORT).show();
                ((MainActivity)getActivity()).navigateTo(new DashboardFragment(), false);
            } else {
                Toast.makeText(getContext(), "Invalid credentials", Toast.LENGTH_SHORT).show();
            }
        });

        btnSignUp.setOnClickListener(v -> ((MainActivity)getActivity()).navigateTo(new SignUpFragment(), true));
    }
}
