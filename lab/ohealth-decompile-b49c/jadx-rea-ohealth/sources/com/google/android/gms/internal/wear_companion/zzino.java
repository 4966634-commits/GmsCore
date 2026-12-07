package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.protogen.SettingSpec;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzino {
    public static final boolean zza(SettingSpec settingSpec) {
        Intrinsics.checkNotNullParameter(settingSpec, "<this>");
        return settingSpec.getReaders().size() == 1 && settingSpec.getWriters().size() == 1 && settingSpec.getReaders().get(0) == settingSpec.getWriters().get(0);
    }
}
