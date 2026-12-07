package com.google.android.gms.internal.wear_companion;

import android.os.Bundle;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdrp {
    public static final String zza(final Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Set<String> setKeySet = bundle.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        return CollectionsKt.joinToString$default(setKeySet, Consistents.SPLIT_DOS, null, null, 0, null, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzdro
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                String str = (String) obj;
                Object obj2 = bundle.get(str);
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 2 + String.valueOf(obj2).length());
                sb.append(str);
                sb.append(": ");
                sb.append(obj2);
                return sb.toString();
            }
        }, 30, null);
    }
}
