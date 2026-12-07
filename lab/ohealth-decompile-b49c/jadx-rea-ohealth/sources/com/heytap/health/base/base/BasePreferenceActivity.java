package com.heytap.health.base.base;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.preference.PreferenceActivity;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ml0;
import com.oplus.aiunit.vision.oth;

/* loaded from: classes8.dex */
public class BasePreferenceActivity extends PreferenceActivity {
    public Context i;

    public void a(boolean z, boolean z2, int i) {
        Window window = getWindow();
        window.getDecorView().setSystemUiVisibility(z ? 9472 : 1280);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        if (z2) {
            return;
        }
        ((ViewGroup) getWindow().getDecorView().findViewById(R.id.content)).setPadding(0, oth.g(), 0, 0);
        getWindow().setStatusBarColor(i);
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        f2b.c(getClass().getSimpleName(), "onCreate()");
        this.i = this;
        if (ml0.o(this)) {
            a(false, false, -1);
        } else {
            a(true, false, -1);
        }
        setRequestedOrientation(1);
    }

    @Override // android.preference.PreferenceActivity, android.app.ListActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        f2b.c(getClass().getSimpleName(), "onDestroy()");
        this.i = null;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        f2b.c(getClass().getSimpleName(), "onPause()");
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        f2b.c(getClass().getSimpleName(), "onResume()");
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        f2b.c(getClass().getSimpleName(), "onStart()");
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        f2b.c(getClass().getSimpleName(), "onStop()");
    }
}
