package com.example.witplexmathgame;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

public class AdditionFragment extends Fragment {

    private TextView textNum1, textNum2, textScore;
    private EditText editAnswer;
    private Button btnCheck;

    private AdditionViewModel viewModel;

    public AdditionFragment() {
        // Required empty constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        return inflater.inflate(R.layout.addition_fragment, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view,
                              @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        textNum1 = view.findViewById(R.id.textNum1);
        textNum2 = view.findViewById(R.id.textNum2);
        textScore = view.findViewById(R.id.textScore);
        editAnswer = view.findViewById(R.id.editAnswer);
        btnCheck = view.findViewById(R.id.btnCheck);

        viewModel = new ViewModelProvider(requireActivity()).get(AdditionViewModel.class);

        viewModel.getNum1().observe(getViewLifecycleOwner(), s -> textNum1.setText(s));
        viewModel.getNum2().observe(getViewLifecycleOwner(), s -> textNum2.setText(s));
        viewModel.getScore().observe(getViewLifecycleOwner(), s -> textScore.setText(s));

        btnCheck.setOnClickListener(v -> {
            String input = editAnswer.getText().toString().trim();

            if (input.isEmpty()) {
                Toast.makeText(requireContext(), "Enter your answer", Toast.LENGTH_SHORT).show();
                return;
            }

            int userAnswer = Integer.parseInt(input);

            boolean correct = viewModel.checkAnswer(userAnswer);

            if (correct) {
                Toast.makeText(requireContext(), "Correct! 🎉", Toast.LENGTH_SHORT).show();
                editAnswer.setText("");
            } else {
                Toast.makeText(requireContext(), "Wrong! Try again ❌", Toast.LENGTH_SHORT).show();
            }
        });
    }
}