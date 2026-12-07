package com.google.android.gms.internal.wear_companion;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class zzjax extends zzjar {
    private final Object zza;

    public zzjax(Boolean bool) {
        Objects.requireNonNull(bool);
        this.zza = bool;
    }

    private static boolean zzk(zzjax zzjaxVar) {
        Object obj = zzjaxVar.zza;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzjax.class != obj.getClass()) {
            return false;
        }
        zzjax zzjaxVar = (zzjax) obj;
        Object obj2 = this.zza;
        if (obj2 == null) {
            return zzjaxVar.zza == null;
        }
        if (zzk(this) && zzk(zzjaxVar)) {
            return ((obj2 instanceof BigInteger) || (zzjaxVar.zza instanceof BigInteger)) ? zzj().equals(zzjaxVar.zzj()) : zzg().longValue() == zzjaxVar.zzg().longValue();
        }
        if (obj2 instanceof Number) {
            Object obj3 = zzjaxVar.zza;
            if (obj3 instanceof Number) {
                if ((obj2 instanceof BigDecimal) && (obj3 instanceof BigDecimal)) {
                    return zzi().compareTo(zzjaxVar.zzi()) == 0;
                }
                double dZzh = zzh();
                double dZzh2 = zzjaxVar.zzh();
                if (dZzh != dZzh2) {
                    return Double.isNaN(dZzh) && Double.isNaN(dZzh2);
                }
                return true;
            }
        }
        return obj2.equals(zzjaxVar.zza);
    }

    public final int hashCode() {
        long jDoubleToLongBits;
        Object obj = this.zza;
        if (obj == null) {
            return 31;
        }
        if (zzk(this)) {
            jDoubleToLongBits = zzg().longValue();
        } else {
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(zzg().doubleValue());
        }
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    public final boolean zza() {
        return this.zza instanceof Boolean;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjar
    public final String zzb() {
        Object obj = this.zza;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Number) {
            return zzg().toString();
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).toString();
        }
        throw new AssertionError("Unexpected value type: ".concat(String.valueOf(obj.getClass())));
    }

    public final boolean zze() {
        Object obj = this.zza;
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(zzb());
    }

    public final boolean zzf() {
        return this.zza instanceof Number;
    }

    public final Number zzg() {
        Object obj = this.zza;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new zzjct((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public final double zzh() {
        return this.zza instanceof Number ? zzg().doubleValue() : Double.parseDouble(zzb());
    }

    public final BigDecimal zzi() {
        Object obj = this.zza;
        return obj instanceof BigDecimal ? (BigDecimal) obj : zzjdc.zza(zzb());
    }

    public final BigInteger zzj() {
        Object obj = this.zza;
        return obj instanceof BigInteger ? (BigInteger) obj : zzk(this) ? BigInteger.valueOf(zzg().longValue()) : zzjdc.zzb(zzb());
    }

    public zzjax(Number number) {
        Objects.requireNonNull(number);
        this.zza = number;
    }

    public zzjax(String str) {
        Objects.requireNonNull(str);
        this.zza = str;
    }
}
