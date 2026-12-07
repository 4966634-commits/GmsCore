package com.google.android.gms.internal.wear_companion;

import com.google.android.libraries.wear.protogen.SettingSpec;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class zziov {
    public static final Object zza(zzr zzrVar, SettingSpec settingSpec) {
        Intrinsics.checkNotNullParameter(zzrVar, "<this>");
        Intrinsics.checkNotNullParameter(settingSpec, "settingSpec");
        if (!zzrVar.zza()) {
            return null;
        }
        zzv zzvVarZzb = zzrVar.zzb();
        Intrinsics.checkNotNullExpressionValue(zzvVarZzb, "getSettingValue(...)");
        Class payloadType = settingSpec.getPayloadType();
        if (Intrinsics.areEqual(payloadType, Integer.TYPE) || Intrinsics.areEqual(payloadType, Integer.class)) {
            if (zzvVarZzb.zzb()) {
                return Integer.valueOf(zzvVarZzb.zzc());
            }
            return null;
        }
        if (Intrinsics.areEqual(payloadType, Boolean.TYPE) || Intrinsics.areEqual(payloadType, Boolean.class)) {
            if (zzvVarZzb.zzd()) {
                return Boolean.valueOf(zzvVarZzb.zze());
            }
            return null;
        }
        if (Intrinsics.areEqual(payloadType, String.class) || Intrinsics.areEqual(payloadType, String.class)) {
            if (zzvVarZzb.zzi()) {
                return zzvVarZzb.zzj();
            }
            return null;
        }
        if (Intrinsics.areEqual(payloadType, Float.TYPE) || Intrinsics.areEqual(payloadType, Float.class)) {
            if (zzvVarZzb.zzk()) {
                return Float.valueOf(zzvVarZzb.zzl());
            }
            return null;
        }
        if (Intrinsics.areEqual(payloadType, Long.TYPE) || Intrinsics.areEqual(payloadType, Long.class)) {
            if (zzvVarZzb.zzm()) {
                return Long.valueOf(zzvVarZzb.zzn());
            }
            return null;
        }
        if (!zzvVarZzb.zzg()) {
            return null;
        }
        byte[] bArrZzs = zzvVarZzb.zzh().zzs();
        Intrinsics.checkNotNullExpressionValue(bArrZzs, "toByteArray(...)");
        return settingSpec.fromBytes(bArrZzs);
    }
}
