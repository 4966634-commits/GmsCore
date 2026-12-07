package com.google.android.gms.internal.measurement;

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
public class zzmo {
    public static final zzmo zza;
    public static final zzmo zzb;
    public static final zzmo zzc;
    public static final zzmo zzd;
    public static final zzmo zze;
    public static final zzmo zzf;
    public static final zzmo zzg;
    public static final zzmo zzh;
    public static final zzmo zzi;
    public static final zzmo zzj;
    public static final zzmo zzk;
    public static final zzmo zzl;
    public static final zzmo zzm;
    public static final zzmo zzn;
    public static final zzmo zzo;
    public static final zzmo zzp;
    public static final zzmo zzq;
    public static final zzmo zzr;
    private static final /* synthetic */ zzmo[] zzs;
    private final zzmy zzt;
    private final int zzu;

    static {
        zzmo zzmoVar = new zzmo("DOUBLE", 0, zzmy.DOUBLE, 1);
        zza = zzmoVar;
        zzmo zzmoVar2 = new zzmo("FLOAT", 1, zzmy.FLOAT, 5);
        zzb = zzmoVar2;
        zzmy zzmyVar = zzmy.LONG;
        zzmo zzmoVar3 = new zzmo("INT64", 2, zzmyVar, 0);
        zzc = zzmoVar3;
        zzmo zzmoVar4 = new zzmo("UINT64", 3, zzmyVar, 0);
        zzd = zzmoVar4;
        zzmy zzmyVar2 = zzmy.INT;
        zzmo zzmoVar5 = new zzmo("INT32", 4, zzmyVar2, 0);
        zze = zzmoVar5;
        zzmo zzmoVar6 = new zzmo("FIXED64", 5, zzmyVar, 1);
        zzf = zzmoVar6;
        zzmo zzmoVar7 = new zzmo("FIXED32", 6, zzmyVar2, 5);
        zzg = zzmoVar7;
        zzmo zzmoVar8 = new zzmo("BOOL", 7, zzmy.BOOLEAN, 0);
        zzh = zzmoVar8;
        zzmn zzmnVar = new zzmn("STRING", zzmy.STRING);
        zzi = zzmnVar;
        zzmy zzmyVar3 = zzmy.MESSAGE;
        zzmp zzmpVar = new zzmp("GROUP", zzmyVar3);
        zzj = zzmpVar;
        zzmr zzmrVar = new zzmr("MESSAGE", zzmyVar3);
        zzk = zzmrVar;
        zzmt zzmtVar = new zzmt("BYTES", zzmy.BYTE_STRING);
        zzl = zzmtVar;
        zzmo zzmoVar9 = new zzmo("UINT32", 12, zzmyVar2, 0);
        zzm = zzmoVar9;
        zzmo zzmoVar10 = new zzmo("ENUM", 13, zzmy.ENUM, 0);
        zzn = zzmoVar10;
        zzmo zzmoVar11 = new zzmo("SFIXED32", 14, zzmyVar2, 5);
        zzo = zzmoVar11;
        zzmo zzmoVar12 = new zzmo("SFIXED64", 15, zzmyVar, 1);
        zzp = zzmoVar12;
        zzmo zzmoVar13 = new zzmo("SINT32", 16, zzmyVar2, 0);
        zzq = zzmoVar13;
        zzmo zzmoVar14 = new zzmo("SINT64", 17, zzmyVar, 0);
        zzr = zzmoVar14;
        zzs = new zzmo[]{zzmoVar, zzmoVar2, zzmoVar3, zzmoVar4, zzmoVar5, zzmoVar6, zzmoVar7, zzmoVar8, zzmnVar, zzmpVar, zzmrVar, zzmtVar, zzmoVar9, zzmoVar10, zzmoVar11, zzmoVar12, zzmoVar13, zzmoVar14};
    }

    public static zzmo[] values() {
        return (zzmo[]) zzs.clone();
    }

    public final int zza() {
        return this.zzu;
    }

    public final zzmy zzb() {
        return this.zzt;
    }

    private zzmo(String str, int i, zzmy zzmyVar, int i2) {
        this.zzt = zzmyVar;
        this.zzu = i2;
    }
}
