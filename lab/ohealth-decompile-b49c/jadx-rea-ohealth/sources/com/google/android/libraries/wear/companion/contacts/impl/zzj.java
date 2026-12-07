package com.google.android.libraries.wear.companion.contacts.impl;

import android.database.Cursor;
import com.google.android.gms.internal.wear_companion.zzcxv;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* loaded from: classes4.dex */
public final class zzj implements zzcxv {
    final /* synthetic */ Cursor zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ int zzc;

    public zzj(Cursor cursor, int i, int i2) {
        this.zza = cursor;
        this.zzb = i;
        this.zzc = i2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxv
    public final long zza(int i) {
        Cursor cursor = this.zza;
        cursor.moveToPosition(i);
        return cursor.getLong(this.zzb);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxv
    public final long zzb(int i) {
        Cursor cursor = this.zza;
        cursor.moveToPosition(i);
        return cursor.getLong(this.zzc);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxv
    public final void zzc(Function2 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Cursor cursor = this.zza;
        try {
            BuildersKt__BuildersKt.runBlocking$default(null, new zzi(block, this, null), 1, null);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(cursor, null);
        } finally {
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcxv
    public final int zzd() {
        return this.zza.getCount();
    }
}
