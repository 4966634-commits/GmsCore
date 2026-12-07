package com.google.android.gms.internal.wear_companion;

import java.util.NoSuchElementException;
import java.util.StringTokenizer;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public class zzfkg implements zzfjz {
    private Integer zza;
    private Integer zzb;
    private Integer zzc;
    private Integer zzd;
    private String zze;
    private zzfkf zzf;

    public zzfkg(String str) {
        zzg(str);
    }

    private static Integer zzh(StringTokenizer stringTokenizer) {
        try {
            String strNextToken = stringTokenizer.nextToken();
            if (strNextToken.length() > 1 && strNextToken.startsWith("0")) {
                throw new NumberFormatException("Number part has a leading 0: '" + strNextToken + "'");
            }
            return Integer.valueOf(strNextToken);
        } catch (NoSuchElementException unused) {
            throw new NumberFormatException("Number is invalid");
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzfjz) && compareTo((zzfjz) obj) == 0;
    }

    public int hashCode() {
        return this.zzf.hashCode() + 11;
    }

    public String toString() {
        return this.zzf.toString();
    }

    @Override // java.lang.Comparable
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public int compareTo(zzfjz zzfjzVar) {
        return zzfjzVar instanceof zzfkg ? this.zzf.compareTo(((zzfkg) zzfjzVar).zzf) : compareTo(new zzfkg(zzfjzVar.toString()));
    }

    public int zzb() {
        Integer num = this.zza;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public int zzc() {
        Integer num = this.zzb;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public int zzd() {
        Integer num = this.zzc;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public int zze() {
        Integer num = this.zzd;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public String zzf() {
        return this.zze;
    }

    public final void zzg(String str) {
        String strSubstring;
        String strSubstring2;
        this.zzf = new zzfkf(str);
        int iIndexOf = str.indexOf(45);
        boolean zMatches = false;
        if (iIndexOf < 0) {
            strSubstring = str;
            strSubstring2 = null;
        } else {
            strSubstring = str.substring(0, iIndexOf);
            strSubstring2 = str.substring(iIndexOf + 1);
        }
        if (strSubstring2 != null) {
            try {
                if (strSubstring2.length() == 1 || !strSubstring2.startsWith("0")) {
                    this.zzd = Integer.valueOf(strSubstring2);
                } else {
                    this.zze = strSubstring2;
                }
            } catch (NumberFormatException unused) {
                this.zze = strSubstring2;
            }
        }
        if (!strSubstring.contains(".") && !strSubstring.startsWith("0")) {
            try {
                this.zza = Integer.valueOf(strSubstring);
                return;
            } catch (NumberFormatException unused2) {
                this.zze = str;
                this.zzd = null;
                return;
            }
        }
        StringTokenizer stringTokenizer = new StringTokenizer(strSubstring, ".");
        try {
            this.zza = zzh(stringTokenizer);
            if (stringTokenizer.hasMoreTokens()) {
                this.zzb = zzh(stringTokenizer);
            }
            if (stringTokenizer.hasMoreTokens()) {
                this.zzc = zzh(stringTokenizer);
            }
            if (stringTokenizer.hasMoreTokens()) {
                this.zze = stringTokenizer.nextToken();
                zMatches = Pattern.compile("\\d+").matcher(this.zze).matches();
            }
            if (!strSubstring.contains("..") && !strSubstring.startsWith(".")) {
                if (!strSubstring.endsWith(".") && !zMatches) {
                    return;
                }
            }
        } catch (NumberFormatException unused3) {
        }
        this.zze = str;
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
        this.zzd = null;
    }
}
