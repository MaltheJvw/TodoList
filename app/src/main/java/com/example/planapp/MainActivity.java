package com.example.planapp;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.planapp.databinding.ActivityMainBinding;
import java.util.ArrayList;
import java.util.List;

// MainActivity er appens startskærm og viser en liste over begivenheder
public class MainActivity extends AppCompatActivity {

    // Binding giver direkte adgang til alle views i activity_main.xml – uden findViewById()
    private ActivityMainBinding binding;

    // Komplet liste over alle begivenheder (bruges til at nulstille søgning)
    private List<Event> allEvents;
    private EventAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Inflate layoutet via binding og sæt det som indholdsskærm
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Opret den hardcodede liste af begivenheder
        allEvents = createEventList();

        // Opsæt RecyclerView med en LinearLayoutManager (lodret liste)
        binding.rvEvents.setLayoutManager(new LinearLayoutManager(this));

        // Adapter forbinder data med RecyclerView – sender en kopi så søgning ikke ændrer allEvents
        adapter = new EventAdapter(new ArrayList<>(allEvents));
        binding.rvEvents.setAdapter(adapter);

        // Opsæt søgefunktionalitet
        initSearch();
    }

    private List<Event> createEventList() {
        List<Event> events = new ArrayList<>();

        events.add(new Event(
                "Yogaklasse",
                "20-05-2026",
                "Lorem ipsum dolor sit amet consectetur.",
                "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat.",
                "https://www.google.com"
        ));

        events.add(new Event(
                "Madlavningskursus",
                "14-06-2026",
                "Sed do eiusmod tempor incididunt ut labore.",
                "Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum. Sed ut perspiciatis unde omnis.",
                "https://www.google.com"
        ));

        events.add(new Event(
                "Bogklub møde",
                "02-06-2026",
                "Ut labore et dolore magna aliqua veniam.",
                "Nemo enim ipsam voluptatem quia voluptas sit aspernatur aut odit aut fugit, sed quia consequuntur magni dolores eos qui ratione voluptatem sequi nesciunt. Neque porro quisquam est, qui dolorem ipsum quia dolor sit amet.",
                "https://www.google.com"
        ));

        events.add(new Event(
                "Fodbold turnering",
                "28-05-2026",
                "Quis ipsum suspendisse ultrices gravida risus.",
                "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Quis ipsum suspendisse ultrices gravida. Risus commodo viverra maecenas accumsan lacus vel facilisis.",
                "https://www.google.com"
        ));

        events.add(new Event(
                "Dans aften",
                "10-06-2026",
                "At vero eos et accusamus iusto odio.",
                "At vero eos et accusamus et iusto odio dignissimos ducimus qui blanditiis praesentium voluptatum deleniti atque corrupti quos dolores et quas molestias excepturi sint occaecati cupiditate non provident, similique sunt in culpa qui officia deserunt mollitia animi.",
                "https://www.google.com"
        ));

        return events;
    }

    // Opsætter søgefeltet og søgeknappen til at filtrere begivenheder efter navn
    private void initSearch() {
        // Filtrer mens brugeren skriver
        binding.etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterEvents(s.toString());
            }
        });
    }

    // Filtrerer allEvents efter navn og opdaterer adapteren
    private void filterEvents(String query) {
        String q = query.trim().toLowerCase();
        List<Event> filtered = new ArrayList<>();
        for (Event event : allEvents) {
            if (event.getName().toLowerCase().startsWith(q)) {
                filtered.add(event);
            }
        }
        adapter.updateList(filtered);
    }
}
