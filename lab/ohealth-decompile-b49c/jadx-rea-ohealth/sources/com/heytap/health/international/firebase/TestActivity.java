package com.heytap.health.international.firebase;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.heytap.health.base.R$color;

/* loaded from: classes10.dex */
public class TestActivity extends Activity {
    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        TextView textView = new TextView(this);
        textView.setTextSize(16.0f);
        textView.setTextColor(getColor(R$color.lib_base_space_black_color));
        textView.setText("this is a test ui");
        setContentView(textView);
    }
}
