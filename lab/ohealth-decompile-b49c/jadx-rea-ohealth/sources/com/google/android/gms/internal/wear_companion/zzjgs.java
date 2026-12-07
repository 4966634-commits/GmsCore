package com.google.android.gms.internal.wear_companion;

import java.sql.Timestamp;
import java.util.Date;

/* loaded from: classes3.dex */
final class zzjgs extends zzjdw {
    public zzjgs(Class cls) {
        super(cls);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjdw
    public final /* synthetic */ Date zza(Date date) {
        return new Timestamp(date.getTime());
    }
}
