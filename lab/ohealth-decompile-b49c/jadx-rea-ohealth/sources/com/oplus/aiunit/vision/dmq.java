package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.exifinterface.media.ExifInterface;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class dmq implements ioq {
    public final Double i;

    public dmq(Double d) {
        if (d == null) {
            this.i = Double.valueOf(Double.NaN);
        } else {
            this.i = d;
        }
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final ioq a(String str, krr krrVar, List<ioq> list) {
        if ("toString".equals(str)) {
            return new woq(zzf());
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", zzf(), str));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof dmq) {
            return this.i.equals(((dmq) obj).i);
        }
        return false;
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    public final String toString() {
        return zzf();
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final ioq zzc() {
        return new dmq(this.i);
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Boolean zzd() {
        return Boolean.valueOf((Double.isNaN(this.i.doubleValue()) || this.i.doubleValue() == AudioStats.AUDIO_AMPLITUDE_NONE) ? false : true);
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Double zze() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final String zzf() throws NumberFormatException {
        if (Double.isNaN(this.i.doubleValue())) {
            return "NaN";
        }
        if (Double.isInfinite(this.i.doubleValue())) {
            return this.i.doubleValue() > AudioStats.AUDIO_AMPLITUDE_NONE ? "Infinity" : "-Infinity";
        }
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(this.i.doubleValue());
        BigDecimal bigDecimal = bigDecimalValueOf.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimalValueOf.stripTrailingZeros();
        DecimalFormat decimalFormat = new DecimalFormat("0E0");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormat.setMinimumFractionDigits((bigDecimal.scale() > 0 ? bigDecimal.precision() : bigDecimal.scale()) - 1);
        String str = decimalFormat.format(bigDecimal);
        int iIndexOf = str.indexOf(ExifInterface.LONGITUDE_EAST);
        if (iIndexOf <= 0) {
            return str;
        }
        int i = Integer.parseInt(str.substring(iIndexOf + 1));
        return ((i >= 0 || i <= -7) && (i < 0 || i >= 21)) ? str.replace("E-", "e-").replace(ExifInterface.LONGITUDE_EAST, "e+") : bigDecimal.toPlainString();
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Iterator<ioq> zzh() {
        return null;
    }
}
