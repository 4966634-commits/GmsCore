package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.common.images.RecyclableDrawable;
import com.google.android.libraries.wear.companion.settings.notifications.App;
import com.google.android.libraries.wear.companion.settings.notifications.AppType;
import com.google.android.libraries.wear.companion.settings.notifications.CrossDeviceAppMuteState;
import com.google.android.libraries.wear.companion.settings.notifications.LocalAppMuteState;
import com.google.android.libraries.wear.companion.settings.notifications.NotificationMuteState;
import com.google.android.libraries.wear.companion.settings.notifications.NotificationPermissionStateType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzgcp {
    public static final zzgcp zza = new zzgcp();

    private zzgcp() {
    }

    public final RecyclableDrawable zza(App app, CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(app, "<this>");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        RecyclableDrawable optimizedIcon = app.getOptimizedIcon();
        return optimizedIcon == null ? new zzciu(new zzgco(app, null), dispatcher) : optimizedIcon;
    }

    public final List zzb(NotificationMuteState notificationMuteState) {
        Intrinsics.checkNotNullParameter(notificationMuteState, "<this>");
        if (notificationMuteState instanceof LocalAppMuteState) {
            LocalAppMuteState localAppMuteState = (LocalAppMuteState) notificationMuteState;
            return CollectionsKt.listOf(new zzgab(localAppMuteState.getPackageName(), localAppMuteState.getType()));
        }
        if (!(notificationMuteState instanceof CrossDeviceAppMuteState)) {
            throw new NoWhenBranchMatchedException();
        }
        CrossDeviceAppMuteState crossDeviceAppMuteState = (CrossDeviceAppMuteState) notificationMuteState;
        Set<AppType> types = crossDeviceAppMuteState.getTypes();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(types, 10));
        Iterator<T> it = types.iterator();
        while (it.hasNext()) {
            arrayList.add(new zzgab(crossDeviceAppMuteState.getPackageName(), (AppType) it.next()));
        }
        return arrayList;
    }

    public final List zzc(App app) {
        Intrinsics.checkNotNullParameter(app, "<this>");
        return CollectionsKt.listOf(new zzgab(app.getPackageName(), app.getType()));
    }

    public final boolean zzd(NotificationPermissionStateType notificationPermissionStateType) {
        Intrinsics.checkNotNullParameter(notificationPermissionStateType, "<this>");
        return notificationPermissionStateType != NotificationPermissionStateType.FIXED_DENIED;
    }
}
