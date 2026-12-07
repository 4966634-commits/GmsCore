package com.google.android.libraries.wear.companion.contacts.impl;

import android.database.Cursor;
import com.google.android.gms.internal.wear_companion.zzcxe;
import com.google.android.gms.internal.wear_companion.zzcya;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;

/* loaded from: classes4.dex */
public final class zzh implements zzcya {
    final /* synthetic */ Cursor zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ int zzd;
    final /* synthetic */ int zze;
    final /* synthetic */ int zzf;
    final /* synthetic */ int zzg;
    final /* synthetic */ int zzh;
    final /* synthetic */ int zzi;

    public zzh(Cursor cursor, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.zza = cursor;
        this.zzb = i;
        this.zzc = i2;
        this.zzd = i3;
        this.zze = i4;
        this.zzf = i5;
        this.zzg = i6;
        this.zzh = i7;
        this.zzi = i8;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcya
    public final int zza() {
        return this.zza.getCount();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcya
    public final void zzb(Function2 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        Cursor cursor = this.zza;
        try {
            BuildersKt__BuildersKt.runBlocking$default(null, new zzg(block, this, null), 1, null);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(cursor, null);
        } finally {
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzcya
    public final /* synthetic */ Object zzc(int i) {
        Cursor cursor = this.zza;
        if (cursor.moveToPosition(i)) {
            return new zzcxe(cursor.getLong(this.zzb), cursor.getInt(this.zzc) == 1, cursor.getInt(this.zzd), cursor.getInt(this.zze), cursor.getString(this.zzf), cursor.getString(this.zzg), cursor.getString(this.zzh), cursor.getLong(this.zzi));
        }
        int count = cursor.getCount();
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 31 + String.valueOf(count).length());
        sb.append("Couldn't move to row ");
        sb.append(i);
        sb.append(" count is ");
        sb.append(count);
        throw new IllegalArgumentException(sb.toString());
    }
}
