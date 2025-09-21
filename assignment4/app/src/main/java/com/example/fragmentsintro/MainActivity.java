package com.example.fragmentsintro;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements WelcomeFragment.WelcomeListener,
        CreateUserFragment.CreateUser,
        ProfileFragment.Update, EditFragment.UpdateUser{

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        getSupportFragmentManager()
                .beginTransaction()
                .add(R.id.mainContiner, new WelcomeFragment())
                .commit();

    }

    @Override
    public void clickedStart() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.mainContiner, new CreateUserFragment())
                .commit();
    }

    @Override
    public void clickedNext(Profile profile) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.mainContiner, new ProfileFragment().newInstance(profile), "profile")
                .commit();
    }

    @Override
    public void clickedUpdate(Profile profile) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.mainContiner, new EditFragment().newInstance(profile))
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void clickedCancel() {
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void clickedSubmit(Profile profile) {
        ProfileFragment file = (ProfileFragment) getSupportFragmentManager().findFragmentByTag("profile");

        if(file != null) {
            file.updateProfile(profile);
            getSupportFragmentManager().popBackStack();
        }
    }
}