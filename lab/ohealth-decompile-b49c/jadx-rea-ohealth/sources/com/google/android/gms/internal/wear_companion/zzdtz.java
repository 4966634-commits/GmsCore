package com.google.android.gms.internal.wear_companion;

import android.graphics.Bitmap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdtz {
    public static final zzdtz zza = new zzdtz();

    private zzdtz() {
    }

    public final Integer zza(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Bitmap bitmapZza = zzche.zza.zza(bitmap, 64, false);
        int width = bitmapZza.getWidth();
        int height = bitmapZza.getHeight();
        int[] iArr = new int[width * height];
        bitmapZza.getPixels(iArr, 0, width, 0, 0, width, height);
        List listZza = zzjrv.zza(zzjrm.zza(iArr, 64), 1);
        Intrinsics.checkNotNull(listZza);
        return (Integer) CollectionsKt.firstOrNull(listZza);
    }
}
