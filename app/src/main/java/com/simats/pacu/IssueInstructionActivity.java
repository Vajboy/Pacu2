package com.simats.pacu;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.simats.pacu.databinding.ActivityIssueInstructionBinding;
import com.simats.pacu.ui.common.BaseActivity;

public class IssueInstructionActivity extends BaseActivity {

    private ActivityIssueInstructionBinding binding;
    private String selectedCategory = "Observation";
    private String selectedPriority = "Critical";
    private String patientName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityIssueInstructionBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        patientName = getIntent().getStringExtra("name");
        if (patientName != null) {
            binding.tvHeaderPatientName.setText(patientName);
            binding.tvPatientName.setText(patientName);
        }

        binding.btnBack.setOnClickListener(v -> finish());

        setupCategorySelection();
        setupPrioritySelection();

        binding.btnIssueInstruction.setOnClickListener(v -> {
            String details = binding.etInstructionDetails.getText().toString().trim();
            if (details.isEmpty()) {
                showToast("Please enter instruction details");
            } else {
                Intent intent = new Intent(this, InstructionSuccessActivity.class);
                intent.putExtra("name", patientName);
                startActivity(intent);
                finish();
            }
        });
    }

    private void setupCategorySelection() {
        View.OnClickListener listener = v -> {
            // Reset all categories to default style
            resetCategoryStyle(binding.categoryMedication);
            resetCategoryStyle(binding.categoryObservation);
            resetCategoryStyle(binding.categoryPain);
            resetCategoryStyle(binding.categoryOxygen);
            resetCategoryStyle(binding.categoryOther);

            // Set selected style
            setSelectedCategoryStyle((LinearLayout) v);

            // Update selected category variable based on ID
            int id = v.getId();
            if (id == R.id.category_medication) selectedCategory = "Medication";
            else if (id == R.id.category_observation) selectedCategory = "Observation";
            else if (id == R.id.category_pain) selectedCategory = "Pain Management";
            else if (id == R.id.category_oxygen) selectedCategory = "Oxygen/IV";
            else if (id == R.id.category_other) selectedCategory = "Other";
        };

        binding.categoryMedication.setOnClickListener(listener);
        binding.categoryObservation.setOnClickListener(listener);
        binding.categoryPain.setOnClickListener(listener);
        binding.categoryOxygen.setOnClickListener(listener);
        binding.categoryOther.setOnClickListener(listener);
    }

    private void resetCategoryStyle(LinearLayout layout) {
        layout.setBackgroundResource(R.drawable.edittext_border);
        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            if (child instanceof android.widget.ImageView) {
                ((android.widget.ImageView) child).setColorFilter(getResources().getColor(R.color.pacu_text_gray));
            } else if (child instanceof TextView) {
                ((TextView) child).setTextColor(getResources().getColor(R.color.pacu_text_gray));
                ((TextView) child).setTypeface(null, android.graphics.Typeface.NORMAL);
            }
        }
    }

    private void setSelectedCategoryStyle(LinearLayout layout) {
        layout.setBackgroundResource(R.drawable.bg_tab_selected_blue);
        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            if (child instanceof android.widget.ImageView) {
                ((android.widget.ImageView) child).setColorFilter(getResources().getColor(R.color.pacu_blue_primary));
            } else if (child instanceof TextView) {
                ((TextView) child).setTextColor(getResources().getColor(R.color.pacu_blue_primary));
                ((TextView) child).setTypeface(null, android.graphics.Typeface.BOLD);
            }
        }
    }

    private void setupPrioritySelection() {
        View.OnClickListener listener = v -> {
            // Reset all
            resetPriorityStyle(binding.priorityNormal);
            resetPriorityStyle(binding.priorityUrgent);
            resetPriorityStyle(binding.priorityCritical);

            // Set selected
            if (v.getId() == R.id.priority_critical) {
                v.setBackgroundResource(R.drawable.bg_status_critical);
                ((TextView) v).setTextColor(getResources().getColor(R.color.status_critical_text));
                ((TextView) v).setTypeface(null, android.graphics.Typeface.BOLD);
                selectedPriority = "Critical";
            } else {
                v.setBackgroundResource(R.drawable.bg_tab_selected_blue);
                ((TextView) v).setTextColor(getResources().getColor(R.color.pacu_blue_primary));
                ((TextView) v).setTypeface(null, android.graphics.Typeface.BOLD);
                selectedPriority = ((TextView) v).getText().toString();
            }
        };

        binding.priorityNormal.setOnClickListener(listener);
        binding.priorityUrgent.setOnClickListener(listener);
        binding.priorityCritical.setOnClickListener(listener);
    }

    private void resetPriorityStyle(TextView tv) {
        tv.setBackgroundResource(R.drawable.edittext_border);
        tv.setTextColor(getResources().getColor(R.color.pacu_text_gray));
        tv.setTypeface(null, android.graphics.Typeface.NORMAL);
    }
}
