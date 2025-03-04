package comp3350.spendsense.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.LinearLayout;

import androidx.annotation.LayoutRes;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import comp3350.spendsense.R;

public abstract class NavigationActivity extends AppCompatActivity {

    protected BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_navigation_bar); // Base layout with persistent nav bar

        // Set up the BottomNavigationView using the new listener API
        bottomNavigationView = findViewById(R.id.bottomNav);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_income) {
                Intent incomePageIntent = new Intent(NavigationActivity.this, DummyActivity.class);
                startActivity(incomePageIntent);
                return true;
            } else if (itemId == R.id.nav_expense) {
                Intent expensePageIntent = new Intent(NavigationActivity.this, DummyActivity.class);
                startActivity(expensePageIntent);
                return true;
            }
//             else if (itemId == R.id.nav_profile) {
//                Intent profilePageIntent = new Intent(NavigationActivity.this, DummyActivity.class);
//                startActivity(profilePageIntent);
//            }
//            return true; }

            else {
                return false;
            }
        });


    }
    protected void setActivityContent (@LayoutRes int layoutResID) {
        LinearLayout contentFrame = findViewById(R.id.contentFrame);
        LayoutInflater.from(this).inflate(layoutResID, contentFrame, true);
    };
}
