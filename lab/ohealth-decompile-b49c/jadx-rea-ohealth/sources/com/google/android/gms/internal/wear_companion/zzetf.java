package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.y6a;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class zzetf {
    public static final zzetf zza;
    public static final zzetf zzb;
    public static final zzetf zzc;
    public static final zzetf zzd;
    public static final zzetf zze;
    public static final zzetf zzf;
    public static final zzetf zzg;
    public static final zzetf zzh;
    private static final /* synthetic */ zzetf[] zzl;
    private static final /* synthetic */ EnumEntries zzm;
    private final int zzi;
    private final boolean zzj;
    private final int zzk;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        zzetf zzetfVar = new zzetf("APP_ICON", 0, 0, false, 56, 3, null);
        zza = zzetfVar;
        Object[] objArr = 0 == true ? 1 : 0;
        zzetf zzetfVar2 = new zzetf("SMALL_ICON", 1, objArr, false, 40, 3, null);
        zzb = zzetfVar2;
        Object[] objArr2 = 0 == true ? 1 : 0;
        zzetf zzetfVar3 = new zzetf("LARGE_ICON", 2, objArr2, false, 48, 3, null);
        zzc = zzetfVar3;
        Object[] objArr3 = 0 == true ? 1 : 0;
        zzetf zzetfVar4 = new zzetf("BIG_PICTURE", 3, objArr3, true, 0, 4, null);
        zzd = zzetfVar4;
        zzetf zzetfVar5 = new zzetf("MESSAGE_IMAGE", 4, 0, true, 0, 4, null);
        zze = zzetfVar5;
        Object[] objArr4 = 0 == true ? 1 : 0;
        zzetf zzetfVar6 = new zzetf("MESSAGE_SENDER_AVATAR", 5, 0, objArr4, 260, 3, null);
        zzf = zzetfVar6;
        Object[] objArr5 = 0 == true ? 1 : 0;
        zzetf zzetfVar7 = new zzetf("MESSAGE_DEVICE_AVATAR", 6, objArr5, false, 260, 3, null);
        zzg = zzetfVar7;
        Object[] objArr6 = 0 == true ? 1 : 0;
        zzetf zzetfVar8 = new zzetf("CUSTOM_STYLE_IMAGE", 7, objArr6, true, 0, 4, null);
        zzh = zzetfVar8;
        zzetf[] zzetfVarArr = {zzetfVar, zzetfVar2, zzetfVar3, zzetfVar4, zzetfVar5, zzetfVar6, zzetfVar7, zzetfVar8};
        zzl = zzetfVarArr;
        zzm = EnumEntriesKt.enumEntries(zzetfVarArr);
    }

    public /* synthetic */ zzetf(String str, int i, int i2, boolean z, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzi = 1 != (i4 & 1) ? 0 : 100;
        this.zzj = ((i4 & 2) == 0) & z;
        this.zzk = (i4 & 4) != 0 ? y6a.PRIORITY_HIGH_20 : i3;
    }

    public static zzetf[] values() {
        return (zzetf[]) zzl.clone();
    }

    public final int zza() {
        return this.zzi;
    }

    public final boolean zzb() {
        return this.zzj;
    }

    public final int zzc() {
        return this.zzk;
    }
}
