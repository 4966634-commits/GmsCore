package com.google.android.gms.smartdevice;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.smartdevice.postsetup.SourcePostSetupClient;
import com.google.android.gms.smartdevice.postsetup.TargetPostSetupClient;

/* loaded from: classes3.dex */
public class SmartDevice {
    @NonNull
    public static SourcePostSetupClient getSourcePostSetupClient(@NonNull Context context) {
        return new SourcePostSetupClient(context);
    }

    @NonNull
    public static TargetPostSetupClient getTargetPostSetupClient(@NonNull Context context) {
        return new TargetPostSetupClient(context);
    }
}
