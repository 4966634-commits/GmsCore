package com.google.android.gms.internal.wear_companion;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzc' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes3.dex */
public final class zzjnf {
    public static final zzjnf zza;
    public static final zzjnf zzb;
    public static final zzjnf zzc;
    public static final zzjnf zzd;
    public static final zzjnf zze;
    public static final zzjnf zzf;
    public static final zzjnf zzg;
    public static final zzjnf zzh;
    public static final zzjnf zzi;
    public static final zzjnf zzj;
    public static final zzjnf zzk;
    public static final zzjnf zzl;
    public static final zzjnf zzm;
    public static final zzjnf zzn;
    public static final zzjnf zzo;
    public static final zzjnf zzp;
    public static final zzjnf zzq;
    public static final zzjnf zzr;
    private static final /* synthetic */ zzjnf[] zzu;
    private final zzjng zzs;
    private final int zzt;

    static {
        zzjnf zzjnfVar = new zzjnf("DOUBLE", 0, zzjng.DOUBLE, 1);
        zza = zzjnfVar;
        zzjnf zzjnfVar2 = new zzjnf("FLOAT", 1, zzjng.FLOAT, 5);
        zzb = zzjnfVar2;
        zzjng zzjngVar = zzjng.LONG;
        zzjnf zzjnfVar3 = new zzjnf("INT64", 2, zzjngVar, 0);
        zzc = zzjnfVar3;
        zzjnf zzjnfVar4 = new zzjnf("UINT64", 3, zzjngVar, 0);
        zzd = zzjnfVar4;
        zzjng zzjngVar2 = zzjng.INT;
        zzjnf zzjnfVar5 = new zzjnf("INT32", 4, zzjngVar2, 0);
        zze = zzjnfVar5;
        zzjnf zzjnfVar6 = new zzjnf("FIXED64", 5, zzjngVar, 1);
        zzf = zzjnfVar6;
        zzjnf zzjnfVar7 = new zzjnf("FIXED32", 6, zzjngVar2, 5);
        zzg = zzjnfVar7;
        zzjnf zzjnfVar8 = new zzjnf("BOOL", 7, zzjng.BOOLEAN, 0);
        zzh = zzjnfVar8;
        zzjnf zzjnfVar9 = new zzjnf("STRING", 8, zzjng.STRING, 2);
        zzi = zzjnfVar9;
        zzjng zzjngVar3 = zzjng.MESSAGE;
        zzjnf zzjnfVar10 = new zzjnf("GROUP", 9, zzjngVar3, 3);
        zzj = zzjnfVar10;
        zzjnf zzjnfVar11 = new zzjnf("MESSAGE", 10, zzjngVar3, 2);
        zzk = zzjnfVar11;
        zzjnf zzjnfVar12 = new zzjnf("BYTES", 11, zzjng.BYTE_STRING, 2);
        zzl = zzjnfVar12;
        zzjnf zzjnfVar13 = new zzjnf("UINT32", 12, zzjngVar2, 0);
        zzm = zzjnfVar13;
        zzjnf zzjnfVar14 = new zzjnf("ENUM", 13, zzjng.ENUM, 0);
        zzn = zzjnfVar14;
        zzjnf zzjnfVar15 = new zzjnf("SFIXED32", 14, zzjngVar2, 5);
        zzo = zzjnfVar15;
        zzjnf zzjnfVar16 = new zzjnf("SFIXED64", 15, zzjngVar, 1);
        zzp = zzjnfVar16;
        zzjnf zzjnfVar17 = new zzjnf("SINT32", 16, zzjngVar2, 0);
        zzq = zzjnfVar17;
        zzjnf zzjnfVar18 = new zzjnf("SINT64", 17, zzjngVar, 0);
        zzr = zzjnfVar18;
        zzu = new zzjnf[]{zzjnfVar, zzjnfVar2, zzjnfVar3, zzjnfVar4, zzjnfVar5, zzjnfVar6, zzjnfVar7, zzjnfVar8, zzjnfVar9, zzjnfVar10, zzjnfVar11, zzjnfVar12, zzjnfVar13, zzjnfVar14, zzjnfVar15, zzjnfVar16, zzjnfVar17, zzjnfVar18};
    }

    private zzjnf(String str, int i, zzjng zzjngVar, int i2) {
        this.zzs = zzjngVar;
        this.zzt = i2;
    }

    public static zzjnf[] values() {
        return (zzjnf[]) zzu.clone();
    }

    public final zzjng zza() {
        return this.zzs;
    }

    public final int zzb() {
        return this.zzt;
    }
}
