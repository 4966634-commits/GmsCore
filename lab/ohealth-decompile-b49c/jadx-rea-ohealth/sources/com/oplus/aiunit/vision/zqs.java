package com.oplus.aiunit.vision;

import android.graphics.Point;
import android.graphics.Rect;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.mlkit_vision_barcode.zzu;

/* loaded from: classes4.dex */
public final class zqs implements d31 {
    public final zzu a;

    public zqs(zzu zzuVar) {
        this.a = zzuVar;
    }

    @Override // com.oplus.aiunit.vision.d31
    @Nullable
    public final String a() {
        return this.a.zzb;
    }

    @Override // com.oplus.aiunit.vision.d31
    public final int b() {
        return this.a.zzd;
    }

    @Override // com.oplus.aiunit.vision.d31
    @Nullable
    public final Rect c() {
        zzu zzuVar = this.a;
        if (zzuVar.zze == null) {
            return null;
        }
        int i = 0;
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        while (true) {
            Point[] pointArr = zzuVar.zze;
            if (i >= pointArr.length) {
                return new Rect(iMin, iMin2, iMax, iMax2);
            }
            Point point = pointArr[i];
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
            i++;
        }
    }

    @Override // com.oplus.aiunit.vision.d31
    @Nullable
    public final Point[] d() {
        return this.a.zze;
    }

    @Override // com.oplus.aiunit.vision.d31
    public final int getFormat() {
        return this.a.zza;
    }
}
