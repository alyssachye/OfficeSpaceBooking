package com.example.officespacebooking;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        bindNavigation(findViewById(android.R.id.content));
    }

    private void bindNavigation(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = 0; i < group.getChildCount(); i++) {
                bindNavigation(group.getChildAt(i));
            }
        } else if (view instanceof TextView) {
            TextView tv = (TextView) view;
            String label = tv.getText().toString();

            tv.setOnClickListener(v -> {
                if (label.equals("Log In") || label.equals("Rooms")) {
                    setContentView(R.layout.activity_manager_rooms);
                    bindNavigation(findViewById(android.R.id.content));
                } else if (label.equals("Requests (2)")) {
                    setContentView(R.layout.activity_manager_requests);
                    bindNavigation(findViewById(android.R.id.content));
                } else if (label.equals("My Bookings")) {
                    setContentView(R.layout.activity_manager_my_bookings);
                    bindNavigation(findViewById(android.R.id.content));
                }
            });
        }
    }
}