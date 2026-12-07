package com.google.android.gms.internal.wear_companion;

import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zzbya {
    private zzbya() {
        throw null;
    }

    public final zzbyb zza(String address) throws IllegalArgumentException {
        Intrinsics.checkNotNullParameter(address, "address");
        String upperCase = address.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (upperCase.length() == 17) {
            for (int i = 0; i < 17; i++) {
                char cCharAt = upperCase.charAt(i);
                int i2 = i % 3;
                if (i2 == 0 || i2 == 1) {
                    if ((Intrinsics.compare((int) cCharAt, 48) >= 0 && Intrinsics.compare((int) cCharAt, 57) <= 0) || (Intrinsics.compare((int) cCharAt, 65) >= 0 && Intrinsics.compare((int) cCharAt, 70) <= 0)) {
                    }
                } else if (i2 != 2 || cCharAt == ':') {
                }
            }
            return new zzbyb(upperCase, null);
        }
        throw new IllegalArgumentException("Invalid Bluetooth address format: ".concat(address));
    }

    public /* synthetic */ zzbya(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
