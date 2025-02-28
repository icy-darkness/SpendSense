package comp3350.spendsense.presentation;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;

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
                if (!(NavigationActivity.this instanceof TransactionActivity)) {
                    Intent homePageIntent = new Intent(NavigationActivity.this, TransactionActivity.class);
                    startActivity(homePageIntent);
                }
                return true;
            }
//            else if (itemId == R.id.nav_chat) {
//                if (!(BaseActivity.this instanceof ChatActivity)) {
//                    Intent chatPageIntent = new Intent(BaseActivity.this, ProfileActivity.class);
//                    startActivity(chatPageIntent);
//                }
//                return true;
            //}
//            else if (itemId == R.id.nav_expense) {
//                if (!(NavigationActivity.this instanceof ProfileActivity)) {
//                    Intent profilePageIntent = new Intent(NavigationActivity.this, ProfileActivity.class);
//                    startActivity(profilePageIntent);
//                }
//                return true;
//            }
            else {
                return false;
            }
        });
    }

    /**
     * Helper method to inflate an activity-specific layout into the contentFrame.
     */
    protected void setActivityContent(@LayoutRes int layoutResID) {
        LinearLayout contentFrame = findViewById(R.id.contentFrame);
        LayoutInflater.from(this).inflate(layoutResID, contentFrame, true);
    }
}
