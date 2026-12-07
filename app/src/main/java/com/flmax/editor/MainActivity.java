
package com.flmax.editor;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private LinearLayout mainLayout;

    private final int backgroundColor = Color.rgb(10, 15, 28);
    private final int accentColor = Color.rgb(40, 190, 255);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setStatusBarColor(backgroundColor);
        getWindow().setNavigationBarColor(backgroundColor);

        createInterface();
    }

    private void createInterface() {

        ScrollView scrollView = new ScrollView(this);

        mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);
        mainLayout.setPadding(24, 30, 24, 24);
        mainLayout.setBackgroundColor(backgroundColor);

        scrollView.addView(mainLayout);
        setContentView(scrollView);

        TextView title = new TextView(this);
        title.setText("FLMAX");
        title.setTextSize(34);
        title.setTextColor(accentColor);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 30, 0, 0);
        mainLayout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("FILE EDITOR");
        subtitle.setTextSize(16);
        subtitle.setTextColor(Color.WHITE);
        subtitle.setGravity(Gravity.CENTER);
        subtitle.setPadding(0, 5, 0, 35);
        mainLayout.addView(subtitle);

        addButton("فتح مدير الملفات", v -> openStorage());

        addButton("حول التطبيق", v ->
            Toast.makeText(
                this,
                "FLMAX FILE EDITOR",
                Toast.LENGTH_SHORT
            ).show()
        );
    }

    private void addButton(String text, View.OnClickListener listener) {

        Button button = new Button(this);
        button.setText(text);
        button.setTextSize(16);
        button.setAllCaps(false);
        button.setTextColor(Color.WHITE);
        button.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(accentColor)
        );

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                58
            );

        params.setMargins(0, 10, 0, 10);

        mainLayout.addView(button, params);
        button.setOnClickListener(listener);
    }

    private void openStorage() {

        try {
            Intent intent = new Intent(
                Intent.ACTION_OPEN_DOCUMENT_TREE
            );

            startActivityForResult(intent, 100);

        } catch (Exception e) {

            Toast.makeText(
                this,
                "تعذر فتح مدير الملفات",
                Toast.LENGTH_SHORT
            ).show();
        }
    }
}
