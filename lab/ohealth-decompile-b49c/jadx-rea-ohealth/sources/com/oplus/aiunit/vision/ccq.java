package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.c;

/* loaded from: classes3.dex */
public class ccq extends com.google.android.gms.common.api.c {
    public final String b = "Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.";

    public ccq(String str) {
    }

    @Override // com.google.android.gms.common.api.c
    public final void registerConnectionFailedListener(@NonNull c.b bVar) {
        throw new UnsupportedOperationException(this.b);
    }

    @Override // com.google.android.gms.common.api.c
    public final void unregisterConnectionFailedListener(@NonNull c.b bVar) {
        throw new UnsupportedOperationException(this.b);
    }
}
