package com.example.fragmentsintro;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.fragmentsintro.databinding.FragmentEditBinding;

public class EditFragment extends Fragment {

    FragmentEditBinding binding;
    UpdateUser mListener;

    private Profile current;

    private static final String ARG_PROFILE = "arg_profile";
    public static EditFragment newInstance(Profile p){
        EditFragment f = new EditFragment();
        Bundle b = new Bundle();
        b.putSerializable(ARG_PROFILE, p);
        f.setArguments(b);
        return f;
    }


    public EditFragment() {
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
        binding = FragmentEditBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (getArguments() != null) {
            current = (Profile) getArguments().getSerializable(ARG_PROFILE);
        }

        if (current != null) {
            binding.editName.setText(current.getName());
            binding.editEmail.setText(current.getEmail());
            if ("Student".equals(current.getRole())) {
                binding.editGroup.check(binding.editStudent.getId());
            } else if ("Employee".equals(current.getRole())) {
                binding.editGroup.check(binding.editEmployee.getId());
            } else {
                binding.editGroup.check(binding.editOther.getId());
            }
        }

        binding.buttonCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mListener.clickedCancel();
            }
        });

        binding.buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name  = binding.editName.getText().toString().trim();
                String email = binding.editEmail.getText().toString().trim();

                int checkedId = binding.editGroup.getCheckedRadioButtonId();
                String role = (checkedId == binding.editStudent.getId()) ? "Student"
                        : (checkedId == binding.editEmployee.getId()) ? "Employee"
                        : "Other";

                Profile updated = new Profile(name, email, role);
                if (mListener != null) mListener.clickedSubmit(updated);
            };
        });
    }

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        mListener = (UpdateUser) context;
    }

    public interface UpdateUser {
        void clickedCancel();
        void clickedSubmit(Profile profile);
    }
}