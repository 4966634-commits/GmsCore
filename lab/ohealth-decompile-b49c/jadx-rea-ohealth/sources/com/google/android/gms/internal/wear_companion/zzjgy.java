package com.google.android.gms.internal.wear_companion;

import com.heytap.sporthealth.blib.Consistents;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes3.dex */
public final class zzjgy implements Closeable, Flushable, AutoCloseable {
    private static final Pattern zza = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
    private static final String[] zzb = new String[128];
    private static final String[] zzc;
    private final Writer zzd;
    private int[] zze = new int[32];
    private int zzf = 0;
    private zzjad zzg;
    private String zzh;
    private String zzi;
    private boolean zzj;
    private zzjbi zzk;
    private boolean zzl;
    private String zzm;
    private boolean zzn;

    static {
        for (int i = 0; i <= 31; i++) {
            zzb[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = zzb;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        zzc = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public zzjgy(Writer writer) {
        zzv(6);
        this.zzk = zzjbi.LEGACY_STRICT;
        this.zzn = true;
        Objects.requireNonNull(writer, "out == null");
        this.zzd = writer;
        zza(zzjad.zza);
    }

    private final void zzA() throws IOException {
        if (this.zzj) {
            return;
        }
        Writer writer = this.zzd;
        writer.write(this.zzg.zza());
        int i = this.zzf;
        for (int i2 = 1; i2 < i; i2++) {
            writer.write(this.zzg.zzb());
        }
    }

    private final void zzB() throws IOException {
        int iZzw = zzw();
        if (iZzw == 1) {
            zzx(2);
            zzA();
            return;
        }
        if (iZzw == 2) {
            this.zzd.append((CharSequence) this.zzi);
            zzA();
        } else {
            if (iZzw == 4) {
                this.zzd.append((CharSequence) this.zzh);
                zzx(5);
                return;
            }
            if (iZzw != 6) {
                if (iZzw != 7) {
                    throw new IllegalStateException("Nesting problem.");
                }
                if (this.zzk != zzjbi.LENIENT) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            zzx(7);
        }
    }

    private final zzjgy zzt(int i, char c) throws IOException {
        zzB();
        zzv(i);
        this.zzd.write(c);
        return this;
    }

    private final zzjgy zzu(int i, int i2, char c) throws IOException {
        int iZzw = zzw();
        if (iZzw != i2 && iZzw != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        String str = this.zzm;
        if (str != null) {
            throw new IllegalStateException("Dangling name: ".concat(str));
        }
        this.zzf--;
        if (iZzw == i2) {
            zzA();
        }
        this.zzd.write(c);
        return this;
    }

    private final void zzv(int i) {
        int i2 = this.zzf;
        int[] iArr = this.zze;
        if (i2 == iArr.length) {
            this.zze = Arrays.copyOf(iArr, i2 + i2);
        }
        int[] iArr2 = this.zze;
        int i3 = this.zzf;
        this.zzf = i3 + 1;
        iArr2[i3] = i;
    }

    private final int zzw() {
        int i = this.zzf;
        if (i != 0) {
            return this.zze[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private final void zzx(int i) {
        this.zze[this.zzf - 1] = i;
    }

    private final void zzy() throws IOException {
        if (this.zzm != null) {
            int iZzw = zzw();
            if (iZzw == 5) {
                this.zzd.write(this.zzi);
            } else if (iZzw != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            zzA();
            zzx(4);
            zzz(this.zzm);
            this.zzm = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zzz(String str) throws IOException {
        String str2;
        String[] strArr = this.zzl ? zzc : zzb;
        Writer writer = this.zzd;
        writer.write(34);
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i2 < i) {
                        writer.write(str, i2, i - i2);
                    }
                    writer.write(str2);
                    i2 = i3;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i2 < i) {
                }
                writer.write(str2);
                i2 = i3;
            }
            i = i3;
        }
        if (i2 < length) {
            writer.write(str, i2, length - i2);
        }
        writer.write(34);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zzd.close();
        int i = this.zzf;
        if (i > 1 || (i == 1 && this.zze[0] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.zzf = 0;
    }

    @Override // java.io.Flushable
    public final void flush() throws IOException {
        if (this.zzf == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.zzd.flush();
    }

    public final void zza(zzjad zzjadVar) {
        Objects.requireNonNull(zzjadVar);
        this.zzg = zzjadVar;
        this.zzi = Consistents.CONTACT_DOS;
        if (zzjadVar.zzc()) {
            this.zzh = ": ";
            if (this.zzg.zza().isEmpty()) {
                this.zzi = Consistents.SPLIT_DOS;
            }
        } else {
            this.zzh = ":";
        }
        boolean z = false;
        if (this.zzg.zza().isEmpty() && this.zzg.zzb().isEmpty()) {
            z = true;
        }
        this.zzj = z;
    }

    public final void zzb(zzjbi zzjbiVar) {
        Objects.requireNonNull(zzjbiVar);
        this.zzk = zzjbiVar;
    }

    public final zzjbi zzc() {
        return this.zzk;
    }

    public final void zzd(boolean z) {
        this.zzl = z;
    }

    public final boolean zze() {
        return this.zzl;
    }

    public final void zzf(boolean z) {
        this.zzn = z;
    }

    public final boolean zzg() {
        return this.zzn;
    }

    public final zzjgy zzh() throws IOException {
        zzy();
        zzt(1, AbstractJsonLexerKt.BEGIN_LIST);
        return this;
    }

    public final zzjgy zzi() throws IOException {
        zzu(1, 2, AbstractJsonLexerKt.END_LIST);
        return this;
    }

    public final zzjgy zzj() throws IOException {
        zzy();
        zzt(3, AbstractJsonLexerKt.BEGIN_OBJ);
        return this;
    }

    public final zzjgy zzk() throws IOException {
        zzu(3, 5, AbstractJsonLexerKt.END_OBJ);
        return this;
    }

    public final zzjgy zzl(String str) throws IOException {
        Objects.requireNonNull(str, "name == null");
        if (this.zzm != null) {
            throw new IllegalStateException("Already wrote a name, expecting a value.");
        }
        int iZzw = zzw();
        if (iZzw != 3 && iZzw != 5) {
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        this.zzm = str;
        return this;
    }

    public final zzjgy zzm(String str) throws IOException {
        if (str == null) {
            zzs();
            return this;
        }
        zzy();
        zzB();
        zzz(str);
        return this;
    }

    public final zzjgy zzn(boolean z) throws IOException {
        zzy();
        zzB();
        this.zzd.write(true != z ? "false" : "true");
        return this;
    }

    public final zzjgy zzo(Boolean bool) throws IOException {
        if (bool == null) {
            zzs();
            return this;
        }
        zzy();
        zzB();
        this.zzd.write(true != bool.booleanValue() ? "false" : "true");
        return this;
    }

    public final zzjgy zzp(double d) throws IOException {
        zzy();
        if (this.zzk == zzjbi.LENIENT || !(Double.isNaN(d) || Double.isInfinite(d))) {
            zzB();
            this.zzd.append((CharSequence) Double.toString(d));
            return this;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(d).length() + 39);
        sb.append("Numeric values must be finite, but was ");
        sb.append(d);
        throw new IllegalArgumentException(sb.toString());
    }

    public final zzjgy zzq(long j) throws IOException {
        zzy();
        zzB();
        this.zzd.write(Long.toString(j));
        return this;
    }

    public final zzjgy zzr(Number number) throws IOException {
        if (number == null) {
            zzs();
            return this;
        }
        zzy();
        String string = number.toString();
        Class<?> cls = number.getClass();
        if (cls != Integer.class && cls != Long.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class) {
            if (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN")) {
                if (this.zzk != zzjbi.LENIENT) {
                    throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(string));
                }
            } else if (cls != Float.class && cls != Double.class && !zza.matcher(string).matches()) {
                String strValueOf = String.valueOf(cls);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 47 + string.length());
                sb.append("String created by ");
                sb.append(strValueOf);
                sb.append(" is not a valid JSON number: ");
                sb.append(string);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        zzB();
        this.zzd.append((CharSequence) string);
        return this;
    }

    public final zzjgy zzs() throws IOException {
        if (this.zzm != null) {
            if (!this.zzn) {
                this.zzm = null;
                return this;
            }
            zzy();
        }
        zzB();
        this.zzd.write(AbstractJsonLexerKt.NULL);
        return this;
    }
}
