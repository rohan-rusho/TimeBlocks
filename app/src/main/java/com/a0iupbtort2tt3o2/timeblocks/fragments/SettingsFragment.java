package com.a0iupbtort2tt3o2.timeblocks.fragments;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.a0iupbtort2tt3o2.timeblocks.R;
import com.a0iupbtort2tt3o2.timeblocks.database.DatabaseHelper;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.switchmaterial.SwitchMaterial;

public class SettingsFragment extends Fragment {

    private SharedPreferences sharedPreferences;
    private TextView tvDefaultLength;
    private SwitchMaterial switchNotifications;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        sharedPreferences = requireActivity().getSharedPreferences("TimeBlocksPrefs", Context.MODE_PRIVATE);

        tvDefaultLength = view.findViewById(R.id.tvDefaultLengthValue);
        switchNotifications = view.findViewById(R.id.switchNotifications);

        // Load saved settings
        int defaultLength = sharedPreferences.getInt("default_length", 45);
        tvDefaultLength.setText(defaultLength + "m");

        boolean notificationsEnabled = sharedPreferences.getBoolean("notifications_enabled", true);
        switchNotifications.setChecked(notificationsEnabled);

        // Default Length Click
        view.findViewById(R.id.llDefaultLength).setOnClickListener(v -> showLengthDialog());

        // Notifications Toggle
        switchNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {
            sharedPreferences.edit().putBoolean("notifications_enabled", isChecked).apply();
            Toast.makeText(getContext(), isChecked ? "Reminders Enabled" : "Reminders Disabled", Toast.LENGTH_SHORT).show();
        });

        // Reset Schedule Click
        view.findViewById(R.id.llResetSchedule).setOnClickListener(v -> showResetConfirmDialog());

        // About Click
        view.findViewById(R.id.llAbout).setOnClickListener(v -> {
            new MaterialAlertDialogBuilder(requireContext())
                    .setTitle("About TimeBlocks")
                    .setMessage("TimeBlocks is a minimal day planner that helps you stay focused by organizing your day into time blocks.\n\nDesigned for simplicity and productivity.")
                    .setPositiveButton("Got it", null)
                    .show();
        });

        return view;
    }

    private void showLengthDialog() {
        String[] lengths = {"15m", "30m", "45m", "60m", "90m"};
        int[] values = {15, 30, 45, 60, 90};
        
        int currentSelection = 2; // Default 45m
        int savedValue = sharedPreferences.getInt("default_length", 45);
        for(int i=0; i<values.length; i++) {
            if(values[i] == savedValue) currentSelection = i;
        }

        new MaterialAlertDialogBuilder(requireContext())
                .setTitle("Select Default Block Length")
                .setSingleChoiceItems(lengths, currentSelection, (dialog, which) -> {
                    sharedPreferences.edit().putInt("default_length", values[which]).apply();
                    tvDefaultLength.setText(lengths[which]);
                    dialog.dismiss();
                })
                .show();
    }

    private void showResetConfirmDialog() {
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle("Reset Schedule?")
                .setMessage("This will permanently delete all your time blocks. This action cannot be undone.")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Reset", (dialog, which) -> {
                    DatabaseHelper dbHelper = new DatabaseHelper(getContext());
                    dbHelper.deleteAllBlocks();
                    Toast.makeText(getContext(), "Schedule Reset Successfully", Toast.LENGTH_SHORT).show();
                })
                .show();
    }
}
