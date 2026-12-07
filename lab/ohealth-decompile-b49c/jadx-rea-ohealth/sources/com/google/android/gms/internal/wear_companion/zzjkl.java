package com.google.android.gms.internal.wear_companion;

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
public final class zzjkl {
    public static final zzjkl zza;
    public static final zzjkl zzb;
    public static final zzjkl zzc;
    public static final zzjkl zzd;
    public static final zzjkl zze;
    public static final zzjkl zzf;
    public static final zzjkl zzg;
    public static final zzjkl zzh;
    public static final zzjkl zzi;
    public static final zzjkl zzj;
    private static final /* synthetic */ zzjkl[] zzn;
    private final Class zzk;
    private final Class zzl;
    private final Object zzm;

    static {
        zzjkl zzjklVar = new zzjkl("VOID", 0, Void.class, Void.class, null);
        zza = zzjklVar;
        Class cls = Integer.TYPE;
        zzjkl zzjklVar2 = new zzjkl("INT", 1, cls, Integer.class, 0);
        zzb = zzjklVar2;
        zzjkl zzjklVar3 = new zzjkl("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = zzjklVar3;
        zzjkl zzjklVar4 = new zzjkl("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = zzjklVar4;
        zzjkl zzjklVar5 = new zzjkl("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE));
        zze = zzjklVar5;
        zzjkl zzjklVar6 = new zzjkl("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = zzjklVar6;
        zzjkl zzjklVar7 = new zzjkl("STRING", 6, String.class, String.class, "");
        zzg = zzjklVar7;
        zzjkl zzjklVar8 = new zzjkl("BYTE_STRING", 7, zzjhx.class, zzjhx.class, zzjhx.zzb);
        zzh = zzjklVar8;
        zzjkl zzjklVar9 = new zzjkl("ENUM", 8, cls, Integer.class, null);
        zzi = zzjklVar9;
        zzjkl zzjklVar10 = new zzjkl("MESSAGE", 9, Object.class, Object.class, null);
        zzj = zzjklVar10;
        zzn = new zzjkl[]{zzjklVar, zzjklVar2, zzjklVar3, zzjklVar4, zzjklVar5, zzjklVar6, zzjklVar7, zzjklVar8, zzjklVar9, zzjklVar10};
    }

    private zzjkl(String str, int i, Class cls, Class cls2, Object obj) {
        this.zzk = cls;
        this.zzl = cls2;
        this.zzm = obj;
    }

    public static zzjkl[] values() {
        return (zzjkl[]) zzn.clone();
    }

    public final Class zza() {
        return this.zzl;
    }
}
