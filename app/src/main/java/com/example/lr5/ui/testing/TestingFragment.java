package com.example.lr5.ui.testing;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import com.example.lr5.R;

public class TestingFragment extends Fragment {

    private Button answerButton;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_testing, container, false);

        answerButton = root.findViewById(R.id.answerButton);
        answerButton.setOnClickListener(v -> showQuizDialog());

        return root;
    }

    private void showQuizDialog() {
        final String[] options = {"TextView", "RecyclerView", "Button", "ImageView"};
        final int correctAnswerIndex = 1;

        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle(R.string.testing_dialog_title);
        builder.setItems(options, (dialog, which) -> {
            if (which == correctAnswerIndex) {
                Toast.makeText(getContext(), R.string.testing_toast_correct, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), R.string.testing_toast_incorrect, Toast.LENGTH_SHORT).show();
            }
        });
        builder.show();
    }
}