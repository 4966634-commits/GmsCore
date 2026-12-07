package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import kotlin.Unit;
import okhttp3.ResponseBody;

/* loaded from: classes3.dex */
final class zzjxo implements zzjyc {
    static final zzjxo zza = new zzjxo();

    @Override // com.google.android.gms.internal.wear_companion.zzjyc
    public final /* synthetic */ Object zza(Object obj) throws IOException {
        ((ResponseBody) obj).close();
        return Unit.INSTANCE;
    }
}
