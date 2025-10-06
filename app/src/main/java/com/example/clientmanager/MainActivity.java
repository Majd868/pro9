package com.example.clientmanager;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.os.Bundle;
import android.view.MenuItem;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNav = findViewById(R.id.bottom_nav);
        bottomNav.setOnItemSelectedListener(this::onBottomItemSelected);

        if (savedInstanceState == null) {
            bottomNav.setSelectedItemId(R.id.nav_home);
            navigateTo(new HomeFragment(), false);
        }
    }

    private boolean onBottomItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.nav_home) {
            navigateTo(new HomeFragment(), false);
        } else if (id == R.id.nav_login) {
            navigateTo(new LoginFragment(), true);
        } else if (id == R.id.nav_dashboard) {
            navigateTo(new DashboardFragment(), true);
        } else if (id == R.id.nav_add) {
            navigateTo(new AddClientFragment(), true);
        } else if (id == R.id.nav_update) {
            navigateTo(new UpdateClientFragment(), true);
        }
        return true;
    }

    public void navigateTo(Fragment fragment, boolean addToBackstack) {
        FragmentTransaction tx = getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, fragment);
        if (addToBackstack) tx.addToBackStack(null);
        tx.commit();
    }
}
