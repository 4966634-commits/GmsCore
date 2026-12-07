package com.google.android.gms.internal.wear_companion;

import android.util.Log;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.oplus.aiunit.vision.v1o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzdna extends zzbhk {
    final /* synthetic */ zzdnl zza;
    private final ImmutableList zzb;

    public zzdna(zzdnl zzdnlVar, ImmutableSet allowlist) {
        Intrinsics.checkNotNullParameter(allowlist, "allowlist");
        this.zza = zzdnlVar;
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = allowlist.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Intrinsics.checkNotNull(str);
            Pattern patternCompile = Pattern.compile(StringsKt.endsWith$default(str, "(.*)", false, 2, (Object) null) ? str : String.valueOf(str).concat("(.*)"));
            if (patternCompile != null) {
                arrayList.add(patternCompile);
            }
        }
        ImmutableList immutableListZza = zzipa.zza(arrayList);
        this.zzb = immutableListZza;
        String[] strArr = zzdnl.zzy;
        if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
            int length = (4063 - strArr[1].length()) - strArr[0].length();
            new StringBuilder(String.valueOf(immutableListZza).length() + 50);
            Objects.toString(immutableListZza);
            for (String str2 : StringsKt.chunked("ProvisioningUrlChecker initialized with patterns: ".concat(String.valueOf(immutableListZza)), length)) {
                String str3 = strArr[1];
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str2).length());
                sb.append(str3);
                sb.append(" ");
                sb.append(str2);
                Log.d(strArr[0], sb.toString());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.wear_companion.zzbhk
    public final boolean zza(String strippedUrl) {
        Intrinsics.checkNotNullParameter(strippedUrl, "strippedUrl");
        v1o it = this.zzb.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            if (((Pattern) it.next()).matcher(strippedUrl).matches()) {
                String[] strArr = zzdnl.zzy;
                if (Log.isLoggable(strArr[0], zzbne.zza() ? 3 : 4)) {
                    for (String str : StringsKt.chunked("URL allowlist match: ".concat(String.valueOf(strippedUrl)), (4063 - strArr[1].length()) - strArr[0].length())) {
                        String str2 = strArr[1];
                        StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(str).length());
                        sb.append(str2);
                        sb.append(" ");
                        sb.append(str);
                        Log.d(strArr[0], sb.toString());
                    }
                }
                return true;
            }
        }
        String[] strArr2 = zzdnl.zzy;
        if (Log.isLoggable(strArr2[0], 5)) {
            for (String str3 : StringsKt.chunked("URL doesn't match allowlist: ".concat(String.valueOf(strippedUrl)), (4063 - strArr2[1].length()) - strArr2[0].length())) {
                String str4 = strArr2[1];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + 1 + String.valueOf(str3).length());
                sb2.append(str4);
                sb2.append(" ");
                sb2.append(str3);
                Log.w(strArr2[0], sb2.toString());
            }
        }
        return false;
    }
}
