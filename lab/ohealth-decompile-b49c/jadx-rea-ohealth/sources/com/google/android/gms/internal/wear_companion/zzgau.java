package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.companion.common.images.RecyclableDrawable;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzgau {
    private final String zza;
    private final Set zzb;
    private final Set zzc;
    private final RecyclableDrawable zzd;

    public zzgau(String name, Set types, Set permissionStates, RecyclableDrawable icon) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(types, "types");
        Intrinsics.checkNotNullParameter(permissionStates, "permissionStates");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.zza = name;
        this.zzb = types;
        this.zzc = permissionStates;
        this.zzd = icon;
    }

    public final String zza() {
        return this.zza;
    }

    public final Set zzb() {
        return this.zzb;
    }

    public final Set zzc() {
        return this.zzc;
    }

    public final RecyclableDrawable zzd() {
        return this.zzd;
    }
}
