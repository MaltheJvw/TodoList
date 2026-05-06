package com.example.planapp;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

// Adapter der forbinder en List<Event> med RecyclerView'et i activity_main
public class EventAdapter extends RecyclerView.Adapter<EventAdapter.EventViewHolder> {

    private List<Event> eventList;

    public EventAdapter(List<Event> eventList) {
        this.eventList = eventList;
    }

    // Opdaterer listen og genrenderer RecyclerView – bruges af søgefunktionen
    public void updateList(List<Event> newList) {
        eventList = newList;
        notifyDataSetChanged();
    }

    // ViewHolder holder references til de Views der vises i én række (item_event.xml)
    public static class EventViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDate, tvShortDesc;
        Button btnDetails, btnRegister;

        public EventViewHolder(View itemView) {
            super(itemView);
            tvName      = itemView.findViewById(R.id.tv_event_name);
            tvDate      = itemView.findViewById(R.id.tv_event_date);
            tvShortDesc = itemView.findViewById(R.id.tv_event_short_desc);
            btnDetails  = itemView.findViewById(R.id.btn_details);
            btnRegister = itemView.findViewById(R.id.btn_register);
        }
    }

    // Opretter en ny ViewHolder ved at inflate item_event.xml layoutet
    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_event, parent, false);
        return new EventViewHolder(view);
    }

    // Binder data fra et Event-objekt til den korrekte position i listen
    @Override
    public void onBindViewHolder(@NonNull EventViewHolder holder, int position) {
        Event event = eventList.get(position);
        Context context = holder.itemView.getContext();

        holder.tvName.setText(event.getName());
        holder.tvDate.setText(event.getDate());
        holder.tvShortDesc.setText(event.getShortDescription());

        // "Detaljer"-knap: sender Event-objektet til DetailActivity via Intent
        holder.btnDetails.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailActivity.class);
            intent.putExtra("Event", event); // Serializable objekt overføres
            context.startActivity(intent);
        });

        holder.btnRegister.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Tilmelding")
                    .setMessage("Er du sikker på, du vil tilmelde dig " + event.getName() + "?")
                    .setPositiveButton("Ja", (dialog, which) -> {
                    })
                    .setNegativeButton("Nej", null)
                    .show();
        });
    }

    // Returnerer det samlede antal begivenheder i listen
    @Override
    public int getItemCount() {
        return eventList.size();
    }
}
