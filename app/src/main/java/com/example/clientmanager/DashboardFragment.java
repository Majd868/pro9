package com.example.clientmanager;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;

public class DashboardFragment extends Fragment {

    private DBHelper db;
    private List<ModelClient1> clients = new ArrayList<>();
    private ArrayAdapter<String> adapter;
    private ListView listView;
    private Long selectedId = null;

    private String sortBy = "name"; // or "amount"
    private boolean asc = true;

    public DashboardFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_dashboard, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        db = new DBHelper(getContext());
        listView = view.findViewById(R.id.listClients);

        Button btnAdd = view.findViewById(R.id.btnAdd);
        Button btnDelete = view.findViewById(R.id.btnDelete);
        Button btnSort = view.findViewById(R.id.btnSort);
        Button btnUpdate = view.findViewById(R.id.btnUpdate);

        btnAdd.setOnClickListener(v -> ((MainActivity)getActivity()).navigateTo(new AddClientFragment(), true));
        btnUpdate.setOnClickListener(v -> {
            if (selectedId == null) {
                Toast.makeText(getContext(),"Select a client first", Toast.LENGTH_SHORT).show();
                return;
            }
            UpdateClientFragment f = UpdateClientFragment.newInstance(selectedId);
            ((MainActivity)getActivity()).navigateTo(f, true);
        });

        btnDelete.setOnClickListener(v -> {
            if (selectedId == null) {
                Toast.makeText(getContext(),"Select a client to delete", Toast.LENGTH_SHORT).show();
                return;
            }
            if (db.deleteClient(selectedId)) {
                Toast.makeText(getContext(),"Deleted", Toast.LENGTH_SHORT).show();
                selectedId = null;
                refresh();
            } else {
                Toast.makeText(getContext(),"Delete failed", Toast.LENGTH_SHORT).show();
            }
        });

        btnSort.setOnClickListener(v -> {
            // cycle: name asc -> name desc -> amount asc -> amount desc -> repeat
            if (sortBy.equals("name") && asc) { asc = false; }
            else if (sortBy.equals("name") && !asc) { sortBy = "amount"; asc = true; }
            else if (sortBy.equals("amount") && asc) { asc = false; }
            else { sortBy = "name"; asc = true; }
            Toast.makeText(getContext(), "Sorting by " + sortBy + " " + (asc ? "ASC" : "DESC"), Toast.LENGTH_SHORT).show();
            refresh();
        });

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                selectedId = clients.get(position).getId();
                Toast.makeText(getContext(),"Selected: " + clients.get(position).getName(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        refresh();
    }

    private void refresh() {
        clients = db.getAllClients(sortBy, asc);
        List<String> rows = new ArrayList<>();
        for (ModelClient1 c : clients) {
            rows.add(c.getName() + " • " + c.getPhone() + " • " + c.getEmail() + " • amount=" + c.getAmount());
        }
        adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_list_item_1, rows);
        listView.setAdapter(adapter);
    }
}
