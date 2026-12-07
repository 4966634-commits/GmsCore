package com.oplus.aiunit.vision;

import android.graphics.Point;
import android.graphics.Rect;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.mlkit_vision_barcode.zzyb;

/* loaded from: classes4.dex */
public final class wks implements d31 {
    public final zzyb a;

    public wks(zzyb zzybVar) {
        this.a = zzybVar;
    }

    @Override // com.oplus.aiunit.vision.d31
    @Nullable
    public final String a() {
        return this.a.zzm();
    }

    @Override // com.oplus.aiunit.vision.d31
    public final int b() {
        return this.a.zzb();
    }

    @Override // com.oplus.aiunit.vision.d31
    @Nullable
    public final Rect c() {
        Point[] pointArrZzo = this.a.zzo();
        if (pointArrZzo == null) {
            return null;
        }
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        for (Point point : pointArrZzo) {
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
        }
        return new Rect(iMin, iMin2, iMax, iMax2);
    }

    @Override // com.oplus.aiunit.vision.d31
    @Nullable
    public final Point[] d() {
        return this.a.zzo();
    }

    @Override // com.oplus.aiunit.vision.d31
    public final int getFormat() {
        return this.a.zza();
    }
}
