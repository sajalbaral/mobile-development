package com.example.fragmentsintro;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.fragmentsintro.databinding.FragmentCreateUserBinding;
import com.example.fragmentsintro.databinding.FragmentWelcomeBinding;

public class CreateUserFragment extends Fragment {

    FragmentCreateUserBinding binding;
    CreateUser mListener;

    public CreateUserFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        binding = FragmentCreateUserBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (CreateUser) context;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        binding.buttonNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name  = binding.inputName.getText().toString().trim();
                String email = binding.inputEmail.getText().toString().trim();
                int checkedId = binding.radioGroup.getCheckedRadioButtonId();

                String role = "";

                if (checkedId == binding.student.getId()) {
                    role = "Student";
                } else if (checkedId == binding.employee.getId()) {
                    role = "Employee";
                } else if (checkedId == binding.radioGroup.getId()) {
                    role = "Other";
                }

                Profile profile = new Profile(name, email, role);

                mListener.clickedNext(profile);
            }
        });
    }

    public interface CreateUser {
        void clickedNext(Profile profile);
    }
}