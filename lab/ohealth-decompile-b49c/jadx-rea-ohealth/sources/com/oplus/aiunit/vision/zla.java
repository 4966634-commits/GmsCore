package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import kotlin.KotlinVersion;

/* loaded from: classes4.dex */
public final class zla {
    @Nullable
    public static String a() {
        try {
            return KotlinVersion.CURRENT.toString();
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }
}
