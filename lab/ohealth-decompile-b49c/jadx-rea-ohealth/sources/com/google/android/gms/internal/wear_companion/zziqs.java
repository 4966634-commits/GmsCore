package com.google.android.gms.internal.wear_companion;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Calendar;
import java.util.Date;
import java.util.Formattable;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zziqs extends zzitl implements zzith {
    protected final Object[] zza;
    protected final StringBuilder zzb;
    private int zzc;

    public zziqs(zzisc zziscVar, Object[] objArr, StringBuilder sb) {
        super(zziscVar);
        this.zzc = 0;
        this.zza = objArr;
        this.zzb = sb;
    }

    public static StringBuilder zza(zziqx zziqxVar, StringBuilder sb) {
        if (zziqxVar.zzh() == null) {
            sb.append(zzird.zza(zziqxVar.zzj()));
            return sb;
        }
        zziqs zziqsVar = new zziqs(zziqxVar.zzh(), zziqxVar.zzi(), sb);
        StringBuilder sb2 = (StringBuilder) zziqsVar.zzl();
        zziqxVar.zzi();
        if (zziqsVar.zzj() <= 0) {
            sb2.append(" [ERROR: UNUSED LOG ARGUMENTS]");
        }
        return sb2;
    }

    private static void zzm(StringBuilder sb, Object obj, String str) {
        sb.append("[INVALID: format=");
        sb.append(str);
        sb.append(", type=");
        sb.append(obj.getClass().getCanonicalName());
        sb.append(", value=");
        sb.append(zzird.zza(obj));
        sb.append("]");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzitl
    public final void zzb(int i, int i2, zzitg zzitgVar) {
        zzh().zzd(this.zzb, zzi(), this.zzc, i);
        zzitgVar.zze(this, this.zza);
        this.zzc = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    @Override // com.google.android.gms.internal.wear_companion.zzith
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzc(Object obj, zziqt zziqtVar, zziqu zziquVar) throws IOException {
        boolean zIsValidCodePoint;
        int iOrdinal = zziqtVar.zzc().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                zIsValidCodePoint = obj instanceof Boolean;
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        throw null;
                    }
                    zIsValidCodePoint = (obj instanceof Double) || (obj instanceof Float) || (obj instanceof BigDecimal);
                } else if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof BigInteger)) {
                }
            } else if (!(obj instanceof Character)) {
                if ((obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short)) {
                    zIsValidCodePoint = Character.isValidCodePoint(((Number) obj).intValue());
                }
            }
            if (!zIsValidCodePoint) {
                zzm(this.zzb, obj, zziqtVar.zze());
                return;
            }
        }
        StringBuilder sb = this.zzb;
        int i = zziqr.zza[zziqtVar.ordinal()];
        if (i != 1) {
            if (i == 2 || i == 3) {
                if (zziquVar.zze()) {
                    sb.append(obj);
                    return;
                }
            } else if (i != 4) {
                if (i == 5 && zziquVar.zze()) {
                    if (obj instanceof Character) {
                        sb.append(obj);
                        return;
                    }
                    int iIntValue = ((Number) obj).intValue();
                    if ((iIntValue >>> 16) == 0) {
                        sb.append((char) iIntValue);
                        return;
                    } else {
                        sb.append(Character.toChars(iIntValue));
                        return;
                    }
                }
            } else if (zziquVar.zzd(128, false, false).equals(zziquVar)) {
                zzird.zzc(sb, (Number) obj, zziquVar);
                return;
            }
        } else if (obj instanceof Formattable) {
            zzird.zzb((Formattable) obj, sb, zziquVar);
            return;
        } else if (zziquVar.zze()) {
            sb.append(zzird.zza(obj));
            return;
        }
        String strZze = zziqtVar.zze();
        if (!zziquVar.zze()) {
            int iZzb = zziqtVar.zzb();
            if (zziquVar.zzk()) {
                iZzb &= 65503;
            }
            StringBuilder sb2 = new StringBuilder("%");
            zziquVar.zzl(sb2);
            sb2.append((char) iZzb);
            strZze = sb2.toString();
        }
        sb.append(String.format(zzird.zza, strZze, obj));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzith
    public final void zzd(Object obj, zzite zziteVar, zziqu zziquVar) {
        if ((obj instanceof Date) || (obj instanceof Calendar) || (obj instanceof Long)) {
            StringBuilder sb = new StringBuilder("%");
            zziquVar.zzl(sb);
            sb.append(true != zziquVar.zzk() ? 't' : 'T');
            sb.append(zziteVar.zzb());
            this.zzb.append(String.format(zzird.zza, sb.toString(), obj));
            return;
        }
        StringBuilder sb2 = this.zzb;
        char cZzb = zziteVar.zzb();
        StringBuilder sb3 = new StringBuilder(String.valueOf(cZzb).length() + 2);
        sb3.append("%t");
        sb3.append(cZzb);
        zzm(sb2, obj, sb3.toString());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzith
    public final void zze() {
        this.zzb.append("[ERROR: MISSING LOG ARGUMENT]");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzith
    public final void zzf() {
        this.zzb.append(AbstractJsonLexerKt.NULL);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzitl
    public final /* synthetic */ Object zzg() {
        zzitm zzitmVarZzh = zzh();
        String strZzi = zzi();
        int i = this.zzc;
        int length = zzi().length();
        StringBuilder sb = this.zzb;
        zzitmVarZzh.zzd(sb, strZzi, i, length);
        return sb;
    }
}
