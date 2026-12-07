package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.util.Optional;
import okhttp3.ResponseBody;

/* loaded from: classes3.dex */
final class zzjzb implements zzjyc {
    final zzjyc zza;

    public zzjzb(zzjyc zzjycVar) {
        this.zza = zzjycVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjyc
    public final /* synthetic */ Object zza(Object obj) throws IOException {
        return Optional.ofNullable(this.zza.zza((ResponseBody) obj));
    }
}
