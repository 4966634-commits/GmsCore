package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.common.images.RecyclableDrawable;
import com.google.android.libraries.wear.companion.settings.notifications.AppType;
import com.google.android.libraries.wear.companion.settings.notifications.CrossDeviceAppMuteState;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgas implements CrossDeviceAppMuteState {
    private final String zza;
    private final boolean zzb;
    private final boolean zzc;
    private final String zzd;
    private final Set zze;
    private final boolean zzf;
    private final RecyclableDrawable zzg;

    public zzgas(String name, boolean z, boolean z2, String packageName, Set types, boolean z3, RecyclableDrawable icon) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(types, "types");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.zza = name;
        this.zzb = z;
        this.zzc = z2;
        this.zzd = packageName;
        this.zze = types;
        this.zzf = z3;
        this.zzg = icon;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CrossDeviceAppMuteState) {
            CrossDeviceAppMuteState crossDeviceAppMuteState = (CrossDeviceAppMuteState) obj;
            if (Intrinsics.areEqual(this.zza, crossDeviceAppMuteState.getName()) && this.zzb == crossDeviceAppMuteState.getCanMutate() && this.zzc == crossDeviceAppMuteState.isMuted() && Intrinsics.areEqual(this.zzd, crossDeviceAppMuteState.getPackageName()) && Intrinsics.areEqual(this.zze, crossDeviceAppMuteState.getTypes()) && this.zzf == crossDeviceAppMuteState.getInSync()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.NotificationMuteState
    public final boolean getCanMutate() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.NotificationMuteState
    public final RecyclableDrawable getIcon() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.CrossDeviceAppMuteState
    public final boolean getInSync() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.NotificationMuteState
    public final String getName() {
        return this.zza;
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.CrossDeviceAppMuteState
    public final String getPackageName() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.CrossDeviceAppMuteState
    public final Set<AppType> getTypes() {
        return this.zze;
    }

    public final int hashCode() {
        return Objects.hash(this.zza, Boolean.valueOf(this.zzb), Boolean.valueOf(this.zzc), this.zzd, this.zze, Boolean.valueOf(this.zzf));
    }

    @Override // com.google.android.libraries.wear.companion.settings.notifications.NotificationMuteState
    public final boolean isMuted() {
        return this.zzc;
    }

    public final String toString() {
        String str = this.zza;
        int length = String.valueOf(str).length();
        boolean z = this.zzb;
        int length2 = String.valueOf(z).length();
        boolean z2 = this.zzc;
        int length3 = String.valueOf(z2).length();
        String str2 = this.zzd;
        int length4 = String.valueOf(str2).length();
        Set set = this.zze;
        int length5 = String.valueOf(set).length();
        boolean z3 = this.zzf;
        StringBuilder sb = new StringBuilder(length + 45 + length2 + 12 + length3 + 16 + length4 + 10 + length5 + 11 + String.valueOf(z3).length() + 1);
        sb.append("CrossDeviceAppMuteState(name = ");
        sb.append(str);
        sb.append(", canMutate = ");
        sb.append(z);
        sb.append(", isMuted = ");
        sb.append(z2);
        sb.append(", packageName = ");
        sb.append(str2);
        sb.append(", types = ");
        sb.append(set);
        sb.append(", inSync = ");
        sb.append(z3);
        sb.append(")");
        return sb.toString();
    }
}
