package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.common.images.RecyclableDrawable;
import com.google.android.libraries.wear.companion.settings.notifications.AppMuteState;
import com.google.android.libraries.wear.companion.settings.notifications.AppType;
import com.google.android.libraries.wear.companion.settings.notifications.LocalAppMuteState;
import com.google.android.libraries.wear.companion.settings.notifications.NotificationPermissionStateType;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* loaded from: classes3.dex */
public final class zzgaw implements LocalAppMuteState {
    private final AppMuteState zza;
    private final RecyclableDrawable zzb;

    public zzgaw(AppMuteState appMuteState, CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(appMuteState, "appMuteState");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.zza = appMuteState;
        this.zzb = zzgcp.zza.zza(appMuteState.getApp(), dispatcher);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LocalAppMuteState)) {
            return false;
        }
        LocalAppMuteState localAppMuteState = (LocalAppMuteState) obj;
        return Intrinsics.areEqual(getName(), localAppMuteState.getName()) && Intrinsics.areEqual(getPackageName(), localAppMuteState.getPackageName()) && getType() == localAppMuteState.getType() && getCanMutate() == localAppMuteState.getCanMutate() && this.zza.isMuted() == localAppMuteState.isMuted();
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.NotificationMuteState
    public final boolean getCanMutate() {
        NotificationPermissionStateType defaultNotificationPermission = this.zza.getApp().getDefaultNotificationPermission();
        Intrinsics.checkNotNullParameter(defaultNotificationPermission, "<this>");
        return (defaultNotificationPermission == NotificationPermissionStateType.FIXED_GRANTED || defaultNotificationPermission == NotificationPermissionStateType.FIXED_DENIED) ? false : true;
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.NotificationMuteState
    public final RecyclableDrawable getIcon() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.NotificationMuteState
    public final String getName() {
        return this.zza.getApp().getName();
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.LocalAppMuteState
    public final String getPackageName() {
        return this.zza.getApp().getPackageName();
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.LocalAppMuteState
    public final AppType getType() {
        return this.zza.getApp().getType();
    }

    public final int hashCode() {
        return Objects.hash(getName(), getPackageName(), getType(), Boolean.valueOf(getCanMutate()), Boolean.valueOf(this.zza.isMuted()));
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.NotificationMuteState
    public final boolean isMuted() {
        return this.zza.isMuted();
    }

    public final String toString() {
        AppMuteState appMuteState = this.zza;
        String name = getName();
        String packageName = getPackageName();
        AppType type = getType();
        boolean canMutate = getCanMutate();
        boolean zIsMuted = appMuteState.isMuted();
        int length = String.valueOf(name).length();
        int length2 = String.valueOf(packageName).length();
        int length3 = String.valueOf(type).length();
        StringBuilder sb = new StringBuilder(length + 48 + length2 + 9 + length3 + 14 + String.valueOf(canMutate).length() + 12 + String.valueOf(zIsMuted).length() + 1);
        sb.append("LocalAppMuteStateAdapter(name = ");
        sb.append(name);
        sb.append(", packageName = ");
        sb.append(packageName);
        sb.append(", type = ");
        sb.append(type);
        sb.append(", canMutate = ");
        sb.append(canMutate);
        sb.append(", isMuted = ");
        sb.append(zIsMuted);
        sb.append(")");
        return sb.toString();
    }

    public final AppMuteState zza() {
        return this.zza;
    }
}
