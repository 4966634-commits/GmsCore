package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import java.util.Set;

/* loaded from: classes3.dex */
public final class mfq {
    public final ArrayMap a;
    public final ArrayMap b;
    public final nlm c;
    public int d;
    public boolean e;

    public final Set a() {
        return this.a.keySet();
    }

    public final void b(bg0 bg0Var, ConnectionResult connectionResult, @Nullable String str) {
        ArrayMap arrayMap = this.a;
        arrayMap.put(bg0Var, connectionResult);
        ArrayMap arrayMap2 = this.b;
        arrayMap2.put(bg0Var, str);
        this.d--;
        if (!connectionResult.isSuccess()) {
            this.e = true;
        }
        if (this.d == 0) {
            if (!this.e) {
                this.c.c(arrayMap2);
            } else {
                this.c.b(new AvailabilityException(arrayMap));
            }
        }
    }
}
