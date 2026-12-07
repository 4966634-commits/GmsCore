package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;

/* loaded from: classes8.dex */
public class ps extends qde<Activity> {
    public ps(Activity activity) {
        super(activity);
    }

    @Override // com.oplus.aiunit.vision.qde
    public void a(int i, @NonNull String... strArr) {
        ActivityCompat.requestPermissions(b(), strArr, i);
    }
}
