package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzdl;

@VisibleForTesting
/* loaded from: classes3.dex */
public final class k1s {
    public final Context a;

    @Nullable
    public String b;

    @Nullable
    public String c;

    @Nullable
    public String d;

    @Nullable
    public Boolean e;
    public long f;

    @Nullable
    public zzdl g;
    public boolean h;

    @Nullable
    public Long i;

    @Nullable
    public String j;

    @VisibleForTesting
    public k1s(Context context, @Nullable zzdl zzdlVar, @Nullable Long l) {
        this.h = true;
        ise.l(context);
        Context applicationContext = context.getApplicationContext();
        ise.l(applicationContext);
        this.a = applicationContext;
        this.i = l;
        if (zzdlVar != null) {
            this.g = zzdlVar;
            this.b = zzdlVar.zzf;
            this.c = zzdlVar.zze;
            this.d = zzdlVar.zzd;
            this.h = zzdlVar.zzc;
            this.f = zzdlVar.zzb;
            this.j = zzdlVar.zzh;
            Bundle bundle = zzdlVar.zzg;
            if (bundle != null) {
                this.e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
