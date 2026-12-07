package com.google.android.gms.smartdevice.directtransfer;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.smartdevice.zzad;
import com.google.android.gms.internal.smartdevice.zzam;

/* loaded from: classes3.dex */
public class DirectTransfer {
    @NonNull
    public static SourceDirectTransferClient getSourceDirectTransferClient(@NonNull Context context) {
        return new zzad(context);
    }

    @NonNull
    public static TargetDirectTransferClient getTargetDirectTransferClient(@NonNull Context context) {
        return new zzam(context);
    }
}
