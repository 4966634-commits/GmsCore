package com.google.android.gms.internal.wear_companion;

import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* loaded from: classes3.dex */
public final class zzcyi extends RoomDatabase.Callback {
    final /* synthetic */ long zza;
    final /* synthetic */ zzdrl zzb;

    public zzcyi(long j, zzdrl zzdrlVar) {
        this.zza = j;
        this.zzb = zzdrlVar;
    }

    @Override // androidx.room.RoomDatabase.Callback
    public final void onOpen(SupportSQLiteDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        long jM6224getInWholeMillisecondsimpl = Duration.m6224getInWholeMillisecondsimpl(this.zza);
        StringBuilder sb = new StringBuilder(String.valueOf(jM6224getInWholeMillisecondsimpl).length() + 23);
        sb.append("PRAGMA busy_timeout = ");
        sb.append(jM6224getInWholeMillisecondsimpl);
        sb.append(";");
        db.query(sb.toString());
    }
}
