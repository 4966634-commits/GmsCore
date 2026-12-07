package com.google.android.gms.internal.wearable_oem;

import androidx.camera.video.AudioStats;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzb' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes3.dex */
public final class zzde {
    public static final zzde zza;
    public static final zzde zzb;
    public static final zzde zzc;
    public static final zzde zzd;
    public static final zzde zze;
    public static final zzde zzf;
    public static final zzde zzg;
    public static final zzde zzh;
    public static final zzde zzi;
    public static final zzde zzj;
    private static final /* synthetic */ zzde[] zzl;
    private final Class zzk;

    static {
        zzde zzdeVar = new zzde("VOID", 0, Void.class, Void.class, null);
        zza = zzdeVar;
        Class cls = Integer.TYPE;
        zzde zzdeVar2 = new zzde("INT", 1, cls, Integer.class, 0);
        zzb = zzdeVar2;
        zzde zzdeVar3 = new zzde("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = zzdeVar3;
        zzde zzdeVar4 = new zzde("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = zzdeVar4;
        zzde zzdeVar5 = new zzde("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE));
        zze = zzdeVar5;
        zzde zzdeVar6 = new zzde("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = zzdeVar6;
        zzde zzdeVar7 = new zzde("STRING", 6, String.class, String.class, "");
        zzg = zzdeVar7;
        zzde zzdeVar8 = new zzde("BYTE_STRING", 7, zzbu.class, zzbu.class, zzbu.zzb);
        zzh = zzdeVar8;
        zzde zzdeVar9 = new zzde("ENUM", 8, cls, Integer.class, null);
        zzi = zzdeVar9;
        zzde zzdeVar10 = new zzde("MESSAGE", 9, Object.class, Object.class, null);
        zzj = zzdeVar10;
        zzl = new zzde[]{zzdeVar, zzdeVar2, zzdeVar3, zzdeVar4, zzdeVar5, zzdeVar6, zzdeVar7, zzdeVar8, zzdeVar9, zzdeVar10};
    }

    private zzde(String str, int i, Class cls, Class cls2, Object obj) {
        this.zzk = cls2;
    }

    public static zzde[] values() {
        return (zzde[]) zzl.clone();
    }

    public final Class zza() {
        return this.zzk;
    }
}
