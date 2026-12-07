package com.google.android.gms.internal.wear_companion;

import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes3.dex */
public final class zzbtd {
    private static final String zza;

    static {
        String strZzb = zzbne.zzb("[AgsaVersionCheck]");
        zzbni.zzb(strZzb);
        zza = strZzb;
    }

    public static final boolean zza(PackageManager packageManager, String str) {
        Intrinsics.checkNotNullParameter(packageManager, "<this>");
        Intrinsics.checkNotNullParameter("14.28", "requiredVersion");
        if (StringsKt.isBlank("14.28")) {
            return false;
        }
        try {
            String str2 = zzbte.zzd(packageManager).versionName;
            if (str2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            String str3 = zza;
            if (Log.isLoggable(str3, 2)) {
                StringBuilder sb = new StringBuilder(str2.length() + 31);
                sb.append("Agsa Version: ");
                sb.append(str2);
                sb.append(", required: ");
                sb.append("14.28");
                Iterator<String> it = StringsKt.chunked(sb.toString(), 4064 - str3.length()).iterator();
                while (it.hasNext()) {
                    Log.v(str3, it.next());
                }
            }
            return !zzb("14.28", str2);
        } catch (PackageManager.NameNotFoundException e) {
            String str4 = zza;
            if (Log.isLoggable(str4, 5)) {
                Iterator<String> it2 = StringsKt.chunked("Could not find agsa package.", 4064 - str4.length()).iterator();
                while (it2.hasNext()) {
                    Log.w(str4, it2.next(), e);
                }
            }
            return false;
        }
    }

    @VisibleForTesting
    private static final boolean zzb(String str, String str2) {
        List listZip = CollectionsKt.zip(StringsKt.split$default((CharSequence) "14.28", new String[]{"."}, false, 0, 6, (Object) null), StringsKt.split$default((CharSequence) str2, new String[]{"."}, false, 0, 6, (Object) null));
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZip, 10));
        Iterator it = listZip.iterator();
        while (true) {
            int iIntValue = 0;
            if (!it.hasNext()) {
                break;
            }
            Pair pair = (Pair) it.next();
            String str3 = (String) pair.component1();
            String str4 = (String) pair.component2();
            Integer intOrNull = StringsKt.toIntOrNull(str3);
            Integer numValueOf = Integer.valueOf(intOrNull != null ? intOrNull.intValue() : 0);
            Integer intOrNull2 = StringsKt.toIntOrNull(str4);
            if (intOrNull2 != null) {
                iIntValue = intOrNull2.intValue();
            }
            arrayList.add(TuplesKt.to(numValueOf, Integer.valueOf(iIntValue)));
        }
        ArrayList arrayList2 = new ArrayList();
        boolean z = false;
        for (Object obj : arrayList) {
            if (z) {
                arrayList2.add(obj);
            } else {
                Pair pair2 = (Pair) obj;
                if (((Number) pair2.component1()).intValue() != ((Number) pair2.component2()).intValue()) {
                    arrayList2.add(obj);
                    z = true;
                }
            }
        }
        Pair pair3 = (Pair) CollectionsKt.firstOrNull((List) arrayList2);
        return pair3 != null && ((Number) pair3.component1()).intValue() > ((Number) pair3.component2()).intValue();
    }
}
