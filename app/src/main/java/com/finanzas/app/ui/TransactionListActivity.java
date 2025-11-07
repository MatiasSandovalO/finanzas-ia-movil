package com.finanzas.app.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.finanzas.app.databinding.ActivityTransactionListBinding;
import com.finanzas.app.viewmodel.TransaccionViewModel;

public class TransactionListActivity extends AppCompatActivity {

    private ActivityTransactionListBinding binding;
    private TransaccionViewModel viewModel;
    private TransactionAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityTransactionListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Transacciones");

        viewModel = new ViewModelProvider(this).get(TransaccionViewModel.class);

        setupRecyclerView();
        loadTransactions();

        binding.fabAdd.setOnClickListener(v -> {
            startActivity(new Intent(this, AddTransactionActivity.class));
        });
    }

    private void setupRecyclerView() {
        adapter = new TransactionAdapter(this, transaction -> {
            // Click en transacción
            Intent intent = new Intent(this, TransactionDetailActivity.class);
            intent.putExtra("TRANSACTION_ID", transaction.getId());
            startActivity(intent);
        });

        binding.recyclerView.setLayoutManager(new LinearLayoutManager(this));
        binding.recyclerView.setAdapter(adapter);
    }

    private void loadTransactions() {
        binding.progressBar.setVisibility(View.VISIBLE);

        viewModel.getTransacciones().observe(this, result -> {
            binding.progressBar.setVisibility(View.GONE);

            if (result.isSuccess() && result.getData() != null) {
                adapter.setTransactions(result.getData());

                if (result.getData().isEmpty()) {
                    binding.tvEmpty.setVisibility(View.VISIBLE);
                    binding.recyclerView.setVisibility(View.GONE);
                } else {
                    binding.tvEmpty.setVisibility(View.GONE);
                    binding.recyclerView.setVisibility(View.VISIBLE);
                }
            } else {
                binding.tvEmpty.setText("Error: " + result.getError());
                binding.tvEmpty.setVisibility(View.VISIBLE);
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
