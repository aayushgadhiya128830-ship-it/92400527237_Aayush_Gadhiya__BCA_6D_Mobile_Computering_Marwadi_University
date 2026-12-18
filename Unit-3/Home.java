package com.mr.newproject;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class Home extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(24, 24, 24, 24);
        scroll.addView(root);

        TextView title = new TextView(this);
        title.setText("UNIT 3.2\nLayouts, Adapters, Widgets & WebView");
        title.setTextSize(23);
        title.setPadding(0, 0, 0, 18);
        root.addView(title);

        addButton(root, "1. LinearLayout", LinearLayoutActivity.class);
        addButton(root, "2. RelativeLayout", RelativeLayoutActivity.class);
        addButton(root, "3. TableLayout", TableLayoutActivity.class);
        addButton(root, "4. FrameLayout", FrameLayoutActivity.class);
        addButton(root, "5. ConstraintLayout", ConstraintLayoutActivity.class);
        addButton(root, "6. ArrayAdapter + Spinner", ArrayAdapterActivity.class);
        addButton(root, "7. Custom Adapter + ListView", CustomAdapterActivity.class);
        addButton(root, "8. Text & Button Widgets", TextButtonWidgetsActivity.class);
        addButton(root, "9. RadioButton + Spinner", RadioSpinnerActivity.class);
        addButton(root, "10. ListView + GridView", ListGridActivity.class);
        addButton(root, "11. WebView + Clients", WebViewActivity.class);

        setContentView(scroll);
    }

    private void addButton(LinearLayout parent, String label, Class<?> target) {
        Button button = new Button(this);
        button.setText(label);
        button.setOnClickListener(v -> startActivity(new Intent(this, target)));
        parent.addView(button);
    }
}
