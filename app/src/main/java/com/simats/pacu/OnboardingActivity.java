package com.simats.pacu;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.simats.pacu.databinding.ActivityOnboardingBinding;
import com.simats.pacu.ui.common.BaseActivity;
import java.util.ArrayList;
import java.util.List;

public class OnboardingActivity extends BaseActivity {

    private ActivityOnboardingBinding binding;
    private OnboardingAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityOnboardingBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupViewPager();

        binding.btnContinue.setOnClickListener(v -> {
            if (binding.viewPager.getCurrentItem() < adapter.getItemCount() - 1) {
                binding.viewPager.setCurrentItem(binding.viewPager.getCurrentItem() + 1);
            } else {
                completeOnboarding();
            }
        });

        binding.btnBack.setOnClickListener(v -> {
            if (binding.viewPager.getCurrentItem() > 0) {
                binding.viewPager.setCurrentItem(binding.viewPager.getCurrentItem() - 1);
            }
        });

        binding.btnSkip.setOnClickListener(v -> {
            if (binding.viewPager.getCurrentItem() > 0) {
                binding.viewPager.setCurrentItem(binding.viewPager.getCurrentItem() - 1);
            }
        });
    }

    private void setupViewPager() {
        List<OnboardingPage> pages = new ArrayList<>();
        pages.add(new OnboardingPage(
                "Real-Time Monitoring",
                "Track vital signs, pain scores, and recovery progress with instant alerts for critical changes.",
                R.drawable.img_monitor_vitals,
                R.drawable.ic_pulse
        ));
        pages.add(new OnboardingPage(
                "Seamless Communication",
                "Doctors issue care instructions, nurses acknowledge and execute. Full audit trail for accountability.",
                R.drawable.ic_communication, // Placeholder for communication visual
                R.drawable.ic_communication
        ));
        pages.add(new OnboardingPage(
                "Smooth Shift Handovers",
                "Transfer patient care with complete context. Vitals, alerts, and pending tasks all in one place.",
                R.drawable.ic_handover, // Placeholder for handover visual
                R.drawable.ic_handover
        ));

        adapter = new OnboardingAdapter(pages);
        binding.viewPager.setAdapter(adapter);

        binding.viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                updateUI(position);
            }
        });
    }

    private void updateUI(int position) {
        // Update Indicators
        binding.dot1.setBackgroundResource(position == 0 ? R.drawable.indicator_active : R.drawable.indicator_inactive);
        binding.dot2.setBackgroundResource(position == 1 ? R.drawable.indicator_active : R.drawable.indicator_inactive);
        binding.dot3.setBackgroundResource(position == 2 ? R.drawable.indicator_active : R.drawable.indicator_inactive);

        // Update Back button visibility
        binding.btnBack.setVisibility(position == 0 ? View.INVISIBLE : View.VISIBLE);

        // Update Continue button text
        if (position == adapter.getItemCount() - 1) {
            binding.btnContinue.setText("Get Started");
        } else {
            binding.btnContinue.setText("Continue  >");
        }
    }

    private void completeOnboarding() {
        SharedPreferences prefs = getSharedPreferences("PACU_SESSION", MODE_PRIVATE);
        prefs.edit().putBoolean("onboarding_complete", true).apply();
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }

    // --- Helper Model ---
    private static class OnboardingPage {
        String title, desc;
        int visualRes, iconRes;

        OnboardingPage(String title, String desc, int visualRes, int iconRes) {
            this.title = title;
            this.desc = desc;
            this.visualRes = visualRes;
            this.iconRes = iconRes;
        }
    }

    // --- Adapter ---
    private class OnboardingAdapter extends RecyclerView.Adapter<OnboardingAdapter.ViewHolder> {
        private final List<OnboardingPage> pages;

        OnboardingAdapter(List<OnboardingPage> pages) { this.pages = pages; }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.fragment_onboarding, parent, false));
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            OnboardingPage page = pages.get(position);
            holder.title.setText(page.title);
            holder.desc.setText(page.desc);
            holder.visual.setImageResource(page.visualRes);
            holder.icon.setImageResource(page.iconRes);
        }

        @Override
        public int getItemCount() { return pages.size(); }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView title, desc;
            ImageView visual, icon;

            ViewHolder(View v) {
                super(v);
                title = v.findViewById(R.id.tv_title);
                desc = v.findViewById(R.id.tv_desc);
                visual = v.findViewById(R.id.iv_visual);
                icon = v.findViewById(R.id.iv_icon);
            }
        }
    }
}
