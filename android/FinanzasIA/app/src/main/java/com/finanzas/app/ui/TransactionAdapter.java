package com.finanzas.app.ui;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.finanzas.app.databinding.ItemTransactionBinding;
import com.finanzas.app.model.Transaccion;
import com.finanzas.app.util.Constants;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.ViewHolder> {

    private final Context context;
    private List<Transaccion> transactions = new ArrayList<>();
    private final OnTransactionClickListener listener;
    private final NumberFormat currencyFormat;
    private final SimpleDateFormat dateFormat;

    public interface OnTransactionClickListener {
        void onTransactionClick(Transaccion transaction);
    }

    public TransactionAdapter(Context context, OnTransactionClickListener listener) {
        this.context = context;
        this.listener = listener;
        this.currencyFormat = NumberFormat.getCurrencyInstance(new Locale("es", "CL"));
        this.dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
    }

    public void setTransactions(List<Transaccion> transactions) {
        this.transactions = transactions;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemTransactionBinding binding = ItemTransactionBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false
        );
        return new ViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Transaccion transaction = transactions.get(position);
        holder.bind(transaction);
    }

    @Override
    public int getItemCount() {
        return transactions.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemTransactionBinding binding;

        ViewHolder(ItemTransactionBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }

        void bind(Transaccion transaction) {
            // Monto
            String montoStr = currencyFormat.format(transaction.getMonto());
            binding.tvMonto.setText(montoStr);

            // Color según tipo
            if (Constants.TIPO_INGRESO.equals(transaction.getTipo())) {
                binding.tvMonto.setTextColor(Color.parseColor("#4CAF50"));
            } else {
                binding.tvMonto.setTextColor(Color.parseColor("#F44336"));
            }

            // Categoría
            binding.tvCategoria.setText(transaction.getCategoriaNombre());

            // Descripción o comercio
            if (transaction.getDescripcion() != null && !transaction.getDescripcion().isEmpty()) {
                binding.tvDescripcion.setText(transaction.getDescripcion());
            } else if (transaction.getComercio() != null) {
                binding.tvDescripcion.setText(transaction.getComercio());
            } else {
                binding.tvDescripcion.setText("Sin descripción");
            }

            // Fecha
            binding.tvFecha.setText(transaction.getFecha());

            // Color de categoría
            if (transaction.getCategoriaColor() != null) {
                try {
                    binding.colorIndicator.setBackgroundColor(Color.parseColor(transaction.getCategoriaColor()));
                } catch (Exception e) {
                    // Color por defecto si hay error
                }
            }

            // Click listener
            binding.getRoot().setOnClickListener(v -> {
                if (listener != null) {
                    listener.onTransactionClick(transaction);
                }
            });
        }
    }
}
