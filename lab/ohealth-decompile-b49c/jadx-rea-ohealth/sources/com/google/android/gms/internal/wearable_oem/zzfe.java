package com.google.android.gms.internal.wearable_oem;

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
public final class zzfe {
    public static final zzfe zza;
    public static final zzfe zzb;
    public static final zzfe zzc;
    public static final zzfe zzd;
    public static final zzfe zze;
    public static final zzfe zzf;
    public static final zzfe zzg;
    public static final zzfe zzh;
    public static final zzfe zzi;
    public static final zzfe zzj;
    public static final zzfe zzk;
    public static final zzfe zzl;
    public static final zzfe zzm;
    public static final zzfe zzn;
    public static final zzfe zzo;
    public static final zzfe zzp;
    public static final zzfe zzq;
    public static final zzfe zzr;
    private static final /* synthetic */ zzfe[] zzt;
    private final zzff zzs;

    static {
        zzfe zzfeVar = new zzfe("DOUBLE", 0, zzff.DOUBLE, 1);
        zza = zzfeVar;
        zzfe zzfeVar2 = new zzfe("FLOAT", 1, zzff.FLOAT, 5);
        zzb = zzfeVar2;
        zzff zzffVar = zzff.LONG;
        zzfe zzfeVar3 = new zzfe("INT64", 2, zzffVar, 0);
        zzc = zzfeVar3;
        zzfe zzfeVar4 = new zzfe("UINT64", 3, zzffVar, 0);
        zzd = zzfeVar4;
        zzff zzffVar2 = zzff.INT;
        zzfe zzfeVar5 = new zzfe("INT32", 4, zzffVar2, 0);
        zze = zzfeVar5;
        zzfe zzfeVar6 = new zzfe("FIXED64", 5, zzffVar, 1);
        zzf = zzfeVar6;
        zzfe zzfeVar7 = new zzfe("FIXED32", 6, zzffVar2, 5);
        zzg = zzfeVar7;
        zzfe zzfeVar8 = new zzfe("BOOL", 7, zzff.BOOLEAN, 0);
        zzh = zzfeVar8;
        zzfe zzfeVar9 = new zzfe("STRING", 8, zzff.STRING, 2);
        zzi = zzfeVar9;
        zzff zzffVar3 = zzff.MESSAGE;
        zzfe zzfeVar10 = new zzfe("GROUP", 9, zzffVar3, 3);
        zzj = zzfeVar10;
        zzfe zzfeVar11 = new zzfe("MESSAGE", 10, zzffVar3, 2);
        zzk = zzfeVar11;
        zzfe zzfeVar12 = new zzfe("BYTES", 11, zzff.BYTE_STRING, 2);
        zzl = zzfeVar12;
        zzfe zzfeVar13 = new zzfe("UINT32", 12, zzffVar2, 0);
        zzm = zzfeVar13;
        zzfe zzfeVar14 = new zzfe("ENUM", 13, zzff.ENUM, 0);
        zzn = zzfeVar14;
        zzfe zzfeVar15 = new zzfe("SFIXED32", 14, zzffVar2, 5);
        zzo = zzfeVar15;
        zzfe zzfeVar16 = new zzfe("SFIXED64", 15, zzffVar, 1);
        zzp = zzfeVar16;
        zzfe zzfeVar17 = new zzfe("SINT32", 16, zzffVar2, 0);
        zzq = zzfeVar17;
        zzfe zzfeVar18 = new zzfe("SINT64", 17, zzffVar, 0);
        zzr = zzfeVar18;
        zzt = new zzfe[]{zzfeVar, zzfeVar2, zzfeVar3, zzfeVar4, zzfeVar5, zzfeVar6, zzfeVar7, zzfeVar8, zzfeVar9, zzfeVar10, zzfeVar11, zzfeVar12, zzfeVar13, zzfeVar14, zzfeVar15, zzfeVar16, zzfeVar17, zzfeVar18};
    }

    private zzfe(String str, int i, zzff zzffVar, int i2) {
        this.zzs = zzffVar;
    }

    public static zzfe[] values() {
        return (zzfe[]) zzt.clone();
    }

    public final zzff zza() {
        return this.zzs;
    }
}
