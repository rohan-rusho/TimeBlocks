package com.a0iupbtort2tt3o2.timeblocks.fragments;

import android.app.TimePickerDialog;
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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.a0iupbtort2tt3o2.timeblocks.R;
import com.a0iupbtort2tt3o2.timeblocks.adapter.BlockAdapter;
import com.a0iupbtort2tt3o2.timeblocks.database.DatabaseHelper;
import com.a0iupbtort2tt3o2.timeblocks.model.TimeBlock;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class TodayFragment extends Fragment {

    private List<TimeBlock> recentList = new ArrayList<>();
    private BlockAdapter adapter;
    private DatabaseHelper dbHelper;
    private RecyclerView rvRecent;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_today, container, false);
        
        dbHelper = new DatabaseHelper(requireContext());
        
        TextView tvCurrentTitle = view.findViewById(R.id.tvCurrentBlockTitle);
        TextView tvCurrentTime = view.findViewById(R.id.tvCurrentBlockTime);
        rvRecent = view.findViewById(R.id.rvRecentActivity);
        MaterialCardView cardAdd = view.findViewById(R.id.cardAdd);
        
        tvCurrentTitle.setText("Developing TimeBlocks");
        tvCurrentTime.setText("10:00 - 12:30");

        refreshData();

        cardAdd.setOnClickListener(v -> showAddBlockDialog());
        
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        refreshData();
    }

    private void refreshData() {
        recentList = dbHelper.getAllBlocks();
        adapter = new BlockAdapter(recentList);
        rvRecent.setLayoutManager(new LinearLayoutManager(getContext()));
        rvRecent.setAdapter(adapter);
    }

    private void showAddBlockDialog() {
        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_add_block, null);
        androidx.appcompat.app.AlertDialog dialog = new MaterialAlertDialogBuilder(requireContext())
                .setView(dialogView)
                .create();

        EditText etName = dialogView.findViewById(R.id.etBlockName);
        EditText etStart = dialogView.findViewById(R.id.etStartTime);
        EditText etEnd = dialogView.findViewById(R.id.etEndTime);
        EditText etCategory = dialogView.findViewById(R.id.etCategory);
        Button btnSave = dialogView.findViewById(R.id.btnSave);

        etStart.setOnClickListener(v -> showTimePicker(etStart));
        etEnd.setOnClickListener(v -> showTimePicker(etEnd));

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString();
            String start = etStart.getText().toString();
            String end = etEnd.getText().toString();
            String category = etCategory.getText().toString();

            if (!name.isEmpty() && !start.isEmpty() && !end.isEmpty()) {
                TimeBlock newBlock = new TimeBlock(0, name, start, end, category);
                dbHelper.addBlock(newBlock);
                refreshData();
                Toast.makeText(getContext(), "New Block Created!", Toast.LENGTH_SHORT).show();
                dialog.dismiss();
            } else {
                Toast.makeText(getContext(), "Please fill all details", Toast.LENGTH_SHORT).show();
            }
        });

        dialog.show();
    }

    private void showTimePicker(EditText editText) {
        Calendar mcurrentTime = Calendar.getInstance();
        int hour = mcurrentTime.get(Calendar.HOUR_OF_DAY);
        int minute = mcurrentTime.get(Calendar.MINUTE);
        TimePickerDialog mTimePicker = new TimePickerDialog(getContext(), (timePicker, selectedHour, selectedMinute) ->
            editText.setText(String.format(Locale.getDefault(), "%02d:%02d", selectedHour, selectedMinute)), hour, minute, true);
        mTimePicker.setTitle("Select Time");
        mTimePicker.show();
    }
}
