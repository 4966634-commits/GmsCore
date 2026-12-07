package com.google.android.gms.internal.wear_companion;

import android.media.session.PlaybackState;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzdui {
    private final long zza;

    public zzdui(long j) {
        this.zza = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List zza(List customActions) {
        long j;
        Intrinsics.checkNotNullParameter(customActions, "customActions");
        List list = customActions;
        if ((list instanceof Collection) && list.isEmpty()) {
            j = this.zza;
            if (j != -1) {
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Bundle extras = ((PlaybackState.CustomAction) it.next()).getExtras();
                if (extras != null && extras.containsKey("android.support.wearable.media.extra.CUSTOM_ACTION_SHOW_ON_WEAR")) {
                    customActions = new ArrayList();
                    for (Object obj : list) {
                        Bundle extras2 = ((PlaybackState.CustomAction) obj).getExtras();
                        if (extras2 != null && extras2.getBoolean("android.support.wearable.media.extra.CUSTOM_ACTION_SHOW_ON_WEAR")) {
                            customActions.add(obj);
                        }
                    }
                }
            }
            j = this.zza;
            if (j != -1) {
                customActions = CollectionsKt.take(list, (int) j);
            }
        }
        List<PlaybackState.CustomAction> list2 = customActions;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (PlaybackState.CustomAction customAction : list2) {
            String action = customAction.getAction();
            Intrinsics.checkNotNullExpressionValue(action, "getAction(...)");
            arrayList.add(new zzdug(action, customAction.getName().toString(), customAction.getIcon()));
        }
        return arrayList;
    }
}
