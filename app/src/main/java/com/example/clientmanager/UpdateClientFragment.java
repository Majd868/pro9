package com.example.clientmanager;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class UpdateClientFragment extends Fragment {
    private static final String ARG_ID = "client_id";
    private long clientId = -1;
    private DBHelper db;
    private ModelClient1 current;

    public UpdateClientFragment() {}

    public static UpdateClientFragment newInstance(long id) {
        UpdateClientFragment f = new UpdateClientFragment();
        Bundle b = new Bundle();
        b.putLong(ARG_ID, id);
        f.setArguments(b);
        return f;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_update_client, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        db = new DBHelper(getContext());
        if (getArguments() != null) clientId = getArguments().getLong(ARG_ID, -1);

        EditText name = view.findViewById(R.id.etName);
        EditText phone = view.findViewById(R.id.etPhone);
        EditText email = view.findViewById(R.id.etEmail);
        EditText amount = view.findViewById(R.id.etAmount);
        Button update = view.findViewById(R.id.btnUpdate);

        if (clientId != -1) {
            current = db.getClient(clientId);
            if (current != null) {
                name.setText(current.getName());
                phone.setText(current.getPhone());
                email.setText(current.getEmail());
                amount.setText(String.valueOf(current.getAmount()));
            }
        }

        update.setOnClickListener(v -> {
            String n = name.getText().toString().trim();
            if (n.isEmpty()) { Toast.makeText(getContext(),"Name required", Toast.LENGTH_SHORT).show(); return; }
            double a = 0;
            try { a = Double.parseDouble(amount.getText().toString().trim()); } catch (Exception ex) { a = 0; }
            boolean ok = (clientId != -1)
                    ? db.updateClient(clientId, n, phone.getText().toString().trim(), email.getText().toString().trim(), a)
                    : false;
            if (ok) {
                Toast.makeText(getContext(),"Updated", Toast.LENGTH_SHORT).show();
                getActivity().getSupportFragmentManager().popBackStack();
            } else {
                Toast.makeText(getContext(),"Update failed", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
