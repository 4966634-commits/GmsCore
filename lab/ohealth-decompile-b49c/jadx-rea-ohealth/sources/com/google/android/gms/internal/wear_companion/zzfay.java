package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.notification.parser.InboxStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzfay {
    private zzfay() {
        throw null;
    }

    public final void zza(InboxStyle style, zzacn builder) {
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.zzaj(zzacs.zzh);
        List<CharSequence> texts = style.getTexts();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(texts, 10));
        Iterator<T> it = texts.iterator();
        while (it.hasNext()) {
            arrayList.add(zzetd.zza.zzb((CharSequence) it.next()));
        }
        String strJoinToString$default2 = CollectionsKt.joinToString$default(arrayList, "<br><br>", null, null, 0, null, zzfax.zza, 30, null);
        if (arrayList.isEmpty()) {
            strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "\n\n", null, null, 0, null, zzfaw.zza, 30, null);
        } else {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (((zzetc) it2.next()).zzb() == null) {
                    strJoinToString$default = null;
                    break;
                }
            }
            strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "\n\n", null, null, 0, null, zzfaw.zza, 30, null);
        }
        builder.zzo(strJoinToString$default2);
        if (strJoinToString$default != null) {
            builder.zzp(strJoinToString$default);
        }
        CharSequence body = style.getBody();
        if (body != null) {
            zzetc zzetcVarZzb = zzetd.zza.zzb(body);
            builder.zze(zzetcVarZzb.zza());
            String strZzb = zzetcVarZzb.zzb();
            if (strZzb != null) {
                builder.zzf(strZzb);
            }
        }
        CharSequence bigTitle = style.getBigTitle();
        if (bigTitle != null) {
            zzetc zzetcVarZzb2 = zzetd.zza.zzb(bigTitle);
            builder.zzq(zzetcVarZzb2.zza());
            String strZzb2 = zzetcVarZzb2.zzb();
            if (strZzb2 != null) {
                builder.zzr(strZzb2);
            }
        }
    }

    public /* synthetic */ zzfay(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
