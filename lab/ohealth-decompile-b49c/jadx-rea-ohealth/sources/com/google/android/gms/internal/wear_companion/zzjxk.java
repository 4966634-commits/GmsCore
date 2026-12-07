package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import okhttp3.ResponseBody;

/* loaded from: classes3.dex */
final class zzjxk implements zzjyc {
    static final zzjxk zza = new zzjxk();

    @Override // com.google.android.gms.internal.wear_companion.zzjyc
    public final /* synthetic */ Object zza(Object obj) throws IOException {
        ResponseBody responseBody = (ResponseBody) obj;
        try {
            return zzkam.zzl(responseBody);
        } finally {
            responseBody.close();
        }
    }
}
