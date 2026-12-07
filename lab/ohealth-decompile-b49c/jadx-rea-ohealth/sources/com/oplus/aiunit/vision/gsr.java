package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.extractor.AacUtil;
import com.google.android.gms.internal.wear_companion.zzbgn;
import com.google.android.gms.internal.wear_companion.zzbgo;
import com.google.android.gms.internal.wear_companion.zzbgs;
import com.google.android.gms.internal.wear_companion.zzbgt;
import java.util.List;

/* loaded from: classes5.dex */
public final class gsr {
    public final zzbgo a;
    public final zzbgn b;

    public gsr(Context context, String str, axa axaVar) {
        zzbgo zzbgoVar = new zzbgo(context, axaVar, str, "lib_v1.0_log", 5, AacUtil.AAC_XHE_MAX_RATE_BYTES_PER_SECOND);
        zzbgn zzbgnVar = new zzbgn(str, axaVar, context);
        this.a = zzbgoVar;
        this.b = zzbgnVar;
        zzbgnVar.zzc();
    }

    public final void a(com.google.android.clockwork.common.crossstackloggerlib.loggerimpl.zza zzaVar, zzbgt zzbgtVar, String str, String str2, String str3) {
        if (str != null) {
            String strZzb = zzbgn.zzb(str);
            StringBuilder sb = new StringBuilder(String.valueOf(strZzb).length() + 3 + String.valueOf(str2).length());
            sb.append(strZzb);
            sb.append(" : ");
            sb.append(str2);
            str2 = sb.toString();
        }
        this.a.zzb(new zzbgs(str2, zzbgtVar, str3, System.currentTimeMillis()));
    }

    public final void b(String str) {
        this.b.zza(str);
    }

    public final List c() {
        return this.a.zza();
    }
}
