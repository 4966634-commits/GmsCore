package com.google.android.gms.internal.measurement;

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
public final class zzjv {
    public static final zzjv zza;
    public static final zzjv zzb;
    public static final zzjv zzc;
    public static final zzjv zzd;
    public static final zzjv zze;
    public static final zzjv zzf;
    public static final zzjv zzg;
    public static final zzjv zzh;
    public static final zzjv zzi;
    public static final zzjv zzj;
    private static final /* synthetic */ zzjv[] zzk;
    private final Class<?> zzl;

    static {
        zzjv zzjvVar = new zzjv("VOID", 0, Void.class, Void.class, null);
        zza = zzjvVar;
        Class cls = Integer.TYPE;
        zzjv zzjvVar2 = new zzjv("INT", 1, cls, Integer.class, 0);
        zzb = zzjvVar2;
        zzjv zzjvVar3 = new zzjv("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = zzjvVar3;
        zzjv zzjvVar4 = new zzjv("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = zzjvVar4;
        zzjv zzjvVar5 = new zzjv("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE));
        zze = zzjvVar5;
        zzjv zzjvVar6 = new zzjv("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = zzjvVar6;
        zzjv zzjvVar7 = new zzjv("STRING", 6, String.class, String.class, "");
        zzg = zzjvVar7;
        zzjv zzjvVar8 = new zzjv("BYTE_STRING", 7, zzhx.class, zzhx.class, zzhx.zza);
        zzh = zzjvVar8;
        zzjv zzjvVar9 = new zzjv("ENUM", 8, cls, Integer.class, null);
        zzi = zzjvVar9;
        zzjv zzjvVar10 = new zzjv("MESSAGE", 9, Object.class, Object.class, null);
        zzj = zzjvVar10;
        zzk = new zzjv[]{zzjvVar, zzjvVar2, zzjvVar3, zzjvVar4, zzjvVar5, zzjvVar6, zzjvVar7, zzjvVar8, zzjvVar9, zzjvVar10};
    }

    private zzjv(String str, int i, Class cls, Class cls2, Object obj) {
        this.zzl = cls2;
    }

    public static zzjv[] values() {
        return (zzjv[]) zzk.clone();
    }

    public final Class<?> zza() {
        return this.zzl;
    }
}
