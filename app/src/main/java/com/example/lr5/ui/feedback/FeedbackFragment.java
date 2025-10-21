package com.example.lr5.ui.feedback;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import com.example.lr5.R;

public class FeedbackFragment extends Fragment {

    private EditText editTextFio;
    private EditText editTextEmail;
    private Button sendButton;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_feedback, container, false);

        editTextFio = root.findViewById(R.id.editTextFio);
        editTextEmail = root.findViewById(R.id.editTextEmail);
        sendButton = root.findViewById(R.id.sendButton);

        sendButton.setOnClickListener(v -> {
            String fio = editTextFio.getText().toString();
            String email = editTextEmail.getText().toString();
            showSuccessDialog(fio, email);
        });

        return root;
    }

    private void showSuccessDialog(String fio, String email) {
        new AlertDialog.Builder(getContext())
                .setTitle(R.string.feedback_dialog_title)
                .setMessage(getString(R.string.feedback_dialog_message, fio, email))
                .setPositiveButton(R.string.feedback_dialog_ok, (dialog, which) -> {
                    editTextFio.setText("");
                    editTextEmail.setText("");
                })
                .setIcon(R.drawable.info)
                .show();
    }
}