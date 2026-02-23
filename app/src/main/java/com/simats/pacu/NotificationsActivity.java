package com.simats.pacu;

import android.os.Bundle;
import com.simats.pacu.databinding.ActivityNotificationsBinding;
import com.simats.pacu.ui.common.BaseActivity;

public class NotificationsActivity extends BaseActivity {

    private ActivityNotificationsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityNotificationsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnBack.setOnClickListener(v -> finish());
    }
}
