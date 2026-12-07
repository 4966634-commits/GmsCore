package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import okhttp3.ResponseBody;

/* loaded from: classes3.dex */
final class zzjxp implements zzjyc {
    static final zzjxp zza = new zzjxp();

    @Override // com.google.android.gms.internal.wear_companion.zzjyc
    public final /* synthetic */ Object zza(Object obj) throws IOException {
        ((ResponseBody) obj).close();
        return null;
    }
}
