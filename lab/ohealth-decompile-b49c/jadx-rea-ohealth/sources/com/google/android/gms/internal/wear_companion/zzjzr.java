package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import okhttp3.MultipartBody;

/* loaded from: classes3.dex */
final class zzjzr extends zzjzu {
    static final zzjzr zza = new zzjzr();

    private zzjzr() {
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjzu
    public final /* synthetic */ void zza(zzjzz zzjzzVar, Object obj) throws IOException {
        MultipartBody.Part part = (MultipartBody.Part) obj;
        if (part != null) {
            zzjzzVar.zzh(part);
        }
    }
}
