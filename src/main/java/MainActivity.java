package dev.jen.offlinefirst;
import android.app.Activity;
import android.content.*;
import android.os.Bundle;
import android.widget.*;
import android.view.View;

public class MainActivity extends Activity {
    private LinearLayout panel;
    private TextView status;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(40,40,40,40);
        status = new TextView(this);
        status.setTextSize(22);
        status.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_POLITE);
        panel.addView(status);
        setContentView(panel);
        start(state);
    }

    private void action(String label, View.OnClickListener handler) {
        Button button = new Button(this);
        button.setText(label);
        button.setOnClickListener(handler);
        panel.addView(button);
    }
    private Model model;
    private SharedPreferences store;
    private void save(Model next) {
        store.edit().putInt("created",next.created).putInt("sent",next.sent).apply();
        model=next;
        status.setText("Pending: "+model.pending()+" · sent: "+model.sent);
    }
    private void start(Bundle state) {
        store=getSharedPreferences("queue",MODE_PRIVATE);
        save(new Model(store.getInt("created",0),store.getInt("sent",0)));
        action("Record offline",v -> save(model.record()));
        action("Simulate acknowledgement",v -> {
            if (model.pending()>0) save(model.ack(model.sent+1));
        });
    }
}
