package com.example.clientmanager;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class SignUpFragment extends Fragment {
    public SignUpFragment() {}
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_sign_up, container, false);
    }
    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        EditText u = view.findViewById(R.id.etNewUser);
        EditText p = view.findViewById(R.id.etNewPass);
        Button b = view.findViewById(R.id.btnCreate);
        b.setOnClickListener(v -> {
            String su = u.getText().toString().trim();
            String sp = p.getText().toString().trim();
            if (su.isEmpty() || sp.isEmpty()) {
                Toast.makeText(getContext(), "Fill both fields", Toast.LENGTH_SHORT).show();
                return;
            }
            DBHelper db = new DBHelper(getContext());
            if (db.addUser(su, sp)) {
                Toast.makeText(getContext(), "User created", Toast.LENGTH_SHORT).show();
                getActivity().getSupportFragmentManager().popBackStack();
            } else {
                Toast.makeText(getContext(), "Username exists", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
