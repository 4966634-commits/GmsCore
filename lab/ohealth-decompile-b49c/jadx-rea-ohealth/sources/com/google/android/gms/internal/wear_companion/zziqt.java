package com.google.android.gms.internal.wear_companion;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzd' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes3.dex */
public final class zziqt {
    public static final zziqt zza;
    public static final zziqt zzb;
    public static final zziqt zzc;
    public static final zziqt zzd;
    public static final zziqt zze;
    public static final zziqt zzf;
    public static final zziqt zzg;
    public static final zziqt zzh;
    public static final zziqt zzi;
    public static final zziqt zzj;
    private static final zziqt[] zzk;
    private static final /* synthetic */ zziqt[] zzp;
    private final char zzl;
    private final zziqv zzm;
    private final int zzn;
    private final String zzo;

    static {
        zziqt zziqtVar = new zziqt("STRING", 0, 's', zziqv.GENERAL, "-#", true);
        zza = zziqtVar;
        zziqt zziqtVar2 = new zziqt("BOOLEAN", 1, 'b', zziqv.BOOLEAN, "-", true);
        zzb = zziqtVar2;
        zziqt zziqtVar3 = new zziqt("CHAR", 2, 'c', zziqv.CHARACTER, "-", true);
        zzc = zziqtVar3;
        zziqv zziqvVar = zziqv.INTEGRAL;
        zziqt zziqtVar4 = new zziqt("DECIMAL", 3, 'd', zziqvVar, "-0+ ,(", false);
        zzd = zziqtVar4;
        zziqt zziqtVar5 = new zziqt("OCTAL", 4, 'o', zziqvVar, "-#0(", false);
        zze = zziqtVar5;
        zziqt zziqtVar6 = new zziqt("HEX", 5, 'x', zziqvVar, "-#0(", true);
        zzf = zziqtVar6;
        zziqv zziqvVar2 = zziqv.FLOAT;
        zziqt zziqtVar7 = new zziqt("FLOAT", 6, 'f', zziqvVar2, "-#0+ ,(", false);
        zzg = zziqtVar7;
        zziqt zziqtVar8 = new zziqt("EXPONENT", 7, 'e', zziqvVar2, "-#0+ (", true);
        zzh = zziqtVar8;
        zziqt zziqtVar9 = new zziqt("GENERAL", 8, 'g', zziqvVar2, "-0+ ,(", true);
        zzi = zziqtVar9;
        zziqt zziqtVar10 = new zziqt("EXPONENT_HEX", 9, 'a', zziqvVar2, "-#0+ ", true);
        zzj = zziqtVar10;
        zzp = new zziqt[]{zziqtVar, zziqtVar2, zziqtVar3, zziqtVar4, zziqtVar5, zziqtVar6, zziqtVar7, zziqtVar8, zziqtVar9, zziqtVar10};
        zzk = new zziqt[26];
        for (zziqt zziqtVar11 : values()) {
            zzk[zzf(zziqtVar11.zzl)] = zziqtVar11;
        }
    }

    private zziqt(String str, int i, char c, zziqv zziqvVar, String str2, boolean z) {
        this.zzl = c;
        this.zzm = zziqvVar;
        this.zzn = zziqu.zzc(str2, z);
        StringBuilder sb = new StringBuilder(String.valueOf(c).length() + 1);
        sb.append("%");
        sb.append(c);
        this.zzo = sb.toString();
    }

    public static zziqt[] values() {
        return (zziqt[]) zzp.clone();
    }

    public static zziqt zza(char c) {
        zziqt zziqtVar = zzk[zzf(c)];
        if ((c & ' ') != 0) {
            return zziqtVar;
        }
        if (zziqtVar == null || (zziqtVar.zzn & 128) == 0) {
            return null;
        }
        return zziqtVar;
    }

    private static int zzf(char c) {
        return (c | ' ') - 97;
    }

    public final char zzb() {
        return this.zzl;
    }

    public final zziqv zzc() {
        return this.zzm;
    }

    public final int zzd() {
        return this.zzn;
    }

    public final String zze() {
        return this.zzo;
    }
}
