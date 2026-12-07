package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.File;

/* loaded from: classes4.dex */
public abstract class va4 {
    @NonNull
    public static va4 a(CrashlyticsReport crashlyticsReport, String str, File file) {
        return new bx0(crashlyticsReport, str, file);
    }

    public abstract CrashlyticsReport b();

    public abstract File c();

    public abstract String d();
}
