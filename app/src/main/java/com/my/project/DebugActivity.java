package com.my.project;

import android.app.Activity;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.HashMap;
import java.util.Map;

public class DebugActivity extends Activity {

    private static final Map<String, String> exceptionMap = new HashMap<String, String>() {{
        put("StringIndexOutOfBoundsException", "The string index is out of range");
        put("IndexOutOfBoundsException", "The index is out of range");
        put("ArithmeticException", "Arithmetic operation error (e.g. division by zero)");
        put("NumberFormatException", "Number format error");
        put("ActivityNotFoundException", "Activity not found");
    }};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        SpannableStringBuilder builder = new SpannableStringBuilder();
        android.content.Intent intent = getIntent();
        String errorMessage = "";

        if (intent != null) {
            errorMessage = intent.getStringExtra("error");
        }

        if (errorMessage != null && !errorMessage.isEmpty()) {
            String[] lines = errorMessage.split("\n");

            String firstLine = lines[0];
            String readableError = exceptionMap.containsKey(firstLine) ? exceptionMap.get(firstLine) : "";

            if (!readableError.isEmpty()) {
                builder.append(readableError);
            }

            for (int i = 1; i < lines.length; i++) {
                builder.append(lines[i]);
                if (i < lines.length - 1) {
                    builder.append("\n");
                }
            }
        }

        setTitle(getTitle() + " Crashed");

        TextView textView = new TextView(this);
        textView.setText(builder);
        textView.setTextIsSelectable(true);

        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(this);
        ScrollView scrollView = new ScrollView(this);

        horizontalScrollView.addView(scrollView);
        scrollView.addView(textView);

        setContentView(horizontalScrollView);
    }
}
