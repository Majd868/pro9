package com.example.clientmanager;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class AddClientFragment extends Fragment {
    public AddClientFragment() {}
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_add_client, container, false);
    }
    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        EditText name = view.findViewById(R.id.etName);
        EditText phone = view.findViewById(R.id.etPhone);
        EditText email = view.findViewById(R.id.etEmail);
        EditText amount = view.findViewById(R.id.etAmount);
        Button save = view.findViewById(R.id.btnSave);
        DBHelper db = new DBHelper(getContext());

        save.setOnClickListener(v -> {
            String n = name.getText().toString().trim();
            if (n.isEmpty()) { Toast.makeText(getContext(),"Name required", Toast.LENGTH_SHORT).show(); return; }
            double a = 0;
            try { a = Double.parseDouble(amount.getText().toString().trim()); } catch (Exception ex) { a = 0; }
            long id = db.addClient(n, phone.getText().toString().trim(), email.getText().toString().trim(), a);
            if (id > 0) {
                Toast.makeText(getContext(),"Client added", Toast.LENGTH_SHORT).show();
                getActivity().getSupportFragmentManager().popBackStack();
            } else {
                Toast.makeText(getContext(),"Error", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
