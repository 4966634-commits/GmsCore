package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.simpleframework.xml.strategy.Name;

/* loaded from: classes3.dex */
public final class woq implements ioq, Iterable<ioq> {
    public final String i;

    public woq(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.i = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b9  */
    @Override // com.oplus.aiunit.vision.ioq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ioq a(String str, krr krrVar, List<ioq> list) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        double d;
        char c;
        int i;
        woq woqVar;
        int i2;
        int i3;
        krr krrVar2;
        String strZzf;
        if ("charAt".equals(str) || "concat".equals(str) || "hasOwnProperty".equals(str) || "indexOf".equals(str) || "lastIndexOf".equals(str) || "match".equals(str) || "replace".equals(str) || "search".equals(str) || "slice".equals(str) || "split".equals(str) || "substring".equals(str) || "toLowerCase".equals(str) || "toLocaleLowerCase".equals(str) || "toString".equals(str) || "toUpperCase".equals(str) || "toLocaleUpperCase".equals(str)) {
            str2 = "hasOwnProperty";
            str3 = "trim";
        } else {
            str2 = "hasOwnProperty";
            str3 = "trim";
            if (!str3.equals(str)) {
                throw new IllegalArgumentException(String.format("%s is not a String function", str));
            }
        }
        str.getClass();
        switch (str.hashCode()) {
            case -1789698943:
                str4 = str2;
                str5 = "charAt";
                str6 = "toString";
                str7 = "toLocaleLowerCase";
                d = AudioStats.AUDIO_AMPLITUDE_NONE;
                if (str.equals(str4)) {
                    c = 0;
                    break;
                } else {
                    c = 65535;
                    break;
                }
            case -1776922004:
                str5 = "charAt";
                str6 = "toString";
                str7 = "toLocaleLowerCase";
                d = AudioStats.AUDIO_AMPLITUDE_NONE;
                if (str.equals(str6)) {
                    str4 = str2;
                    c = 1;
                    break;
                } else {
                    c = 65535;
                    str4 = str2;
                    break;
                }
            case -1464939364:
                str5 = "charAt";
                str7 = "toLocaleLowerCase";
                if (str.equals(str7)) {
                    str4 = str2;
                    str6 = "toString";
                    c = 2;
                } else {
                    c = 65535;
                    str4 = str2;
                    str6 = "toString";
                }
                d = AudioStats.AUDIO_AMPLITUDE_NONE;
                break;
            case -1361633751:
                str5 = "charAt";
                if (!str.equals(str5)) {
                    c = 65535;
                    str4 = str2;
                    str6 = "toString";
                    str7 = "toLocaleLowerCase";
                    d = AudioStats.AUDIO_AMPLITUDE_NONE;
                    break;
                } else {
                    str4 = str2;
                    str6 = "toString";
                    str7 = "toLocaleLowerCase";
                    c = 3;
                    d = AudioStats.AUDIO_AMPLITUDE_NONE;
                }
            case -1354795244:
                c = !str.equals("concat") ? (char) 65535 : (char) 4;
                str4 = str2;
                str5 = "charAt";
                str6 = "toString";
                str7 = "toLocaleLowerCase";
                d = AudioStats.AUDIO_AMPLITUDE_NONE;
                break;
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    c = 5;
                }
                str4 = str2;
                str5 = "charAt";
                str6 = "toString";
                str7 = "toLocaleLowerCase";
                d = AudioStats.AUDIO_AMPLITUDE_NONE;
                break;
            case -906336856:
                if (str.equals("search")) {
                    c = 6;
                }
                str4 = str2;
                str5 = "charAt";
                str6 = "toString";
                str7 = "toLocaleLowerCase";
                d = AudioStats.AUDIO_AMPLITUDE_NONE;
                break;
            case -726908483:
                if (str.equals("toLocaleUpperCase")) {
                    c = 7;
                }
                str4 = str2;
                str5 = "charAt";
                str6 = "toString";
                str7 = "toLocaleLowerCase";
                d = AudioStats.AUDIO_AMPLITUDE_NONE;
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    c = '\b';
                }
                str4 = str2;
                str5 = "charAt";
                str6 = "toString";
                str7 = "toLocaleLowerCase";
                d = AudioStats.AUDIO_AMPLITUDE_NONE;
                break;
            case -399551817:
                if (str.equals("toUpperCase")) {
                    c = '\t';
                }
                str4 = str2;
                str5 = "charAt";
                str6 = "toString";
                str7 = "toLocaleLowerCase";
                d = AudioStats.AUDIO_AMPLITUDE_NONE;
                break;
            case 3568674:
                if (str.equals(str3)) {
                    c = '\n';
                }
                str4 = str2;
                str5 = "charAt";
                str6 = "toString";
                str7 = "toLocaleLowerCase";
                d = AudioStats.AUDIO_AMPLITUDE_NONE;
                break;
            case 103668165:
                if (str.equals("match")) {
                    c = 11;
                }
                str4 = str2;
                str5 = "charAt";
                str6 = "toString";
                str7 = "toLocaleLowerCase";
                d = AudioStats.AUDIO_AMPLITUDE_NONE;
                break;
            case 109526418:
                if (str.equals("slice")) {
                    c = '\f';
                }
                str4 = str2;
                str5 = "charAt";
                str6 = "toString";
                str7 = "toLocaleLowerCase";
                d = AudioStats.AUDIO_AMPLITUDE_NONE;
                break;
            case 109648666:
                if (str.equals("split")) {
                    c = '\r';
                }
                str4 = str2;
                str5 = "charAt";
                str6 = "toString";
                str7 = "toLocaleLowerCase";
                d = AudioStats.AUDIO_AMPLITUDE_NONE;
                break;
            case 530542161:
                if (str.equals("substring")) {
                    c = 14;
                }
                str4 = str2;
                str5 = "charAt";
                str6 = "toString";
                str7 = "toLocaleLowerCase";
                d = AudioStats.AUDIO_AMPLITUDE_NONE;
                break;
            case 1094496948:
                if (str.equals("replace")) {
                    c = 15;
                }
                str4 = str2;
                str5 = "charAt";
                str6 = "toString";
                str7 = "toLocaleLowerCase";
                d = AudioStats.AUDIO_AMPLITUDE_NONE;
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    c = 16;
                }
                str4 = str2;
                str5 = "charAt";
                str6 = "toString";
                str7 = "toLocaleLowerCase";
                d = AudioStats.AUDIO_AMPLITUDE_NONE;
                break;
        }
        switch (c) {
            case 0:
                hlr.g(str4, 1, list);
                String str8 = this.i;
                ioq ioqVarB = krrVar.b(list.get(0));
                if (Name.LENGTH.equals(ioqVarB.zzf())) {
                    return ioq.a0;
                }
                double dDoubleValue = ioqVarB.zze().doubleValue();
                return (dDoubleValue != Math.floor(dDoubleValue) || (i = (int) dDoubleValue) < 0 || i >= str8.length()) ? ioq.b0 : ioq.a0;
            case 1:
                hlr.g(str6, 0, list);
                return this;
            case 2:
                hlr.g(str7, 0, list);
                return new woq(this.i.toLowerCase());
            case 3:
                hlr.n(str5, 1, list);
                int iA = !list.isEmpty() ? (int) hlr.a(krrVar.b(list.get(0)).zze().doubleValue()) : 0;
                String str9 = this.i;
                return (iA < 0 || iA >= str9.length()) ? ioq.c0 : new woq(String.valueOf(str9.charAt(iA)));
            case 4:
                woqVar = this;
                if (!list.isEmpty()) {
                    StringBuilder sb = new StringBuilder(woqVar.i);
                    for (int i4 = 0; i4 < list.size(); i4++) {
                        sb.append(krrVar.b(list.get(i4)).zzf());
                    }
                    return new woq(sb.toString());
                }
                return woqVar;
            case 5:
                hlr.g("toLowerCase", 0, list);
                return new woq(this.i.toLowerCase(Locale.ENGLISH));
            case 6:
                hlr.n("search", 1, list);
                return Pattern.compile(!list.isEmpty() ? krrVar.b(list.get(0)).zzf() : ioq.P.zzf()).matcher(this.i).find() ? new dmq(Double.valueOf(r0.start())) : new dmq(Double.valueOf(-1.0d));
            case 7:
                hlr.g("toLocaleUpperCase", 0, list);
                return new woq(this.i.toUpperCase());
            case '\b':
                hlr.n("lastIndexOf", 2, list);
                String str10 = this.i;
                String strZzf2 = list.size() <= 0 ? ioq.P.zzf() : krrVar.b(list.get(0)).zzf();
                return new dmq(Double.valueOf(str10.lastIndexOf(strZzf2, (int) (Double.isNaN(list.size() < 2 ? Double.NaN : krrVar.b(list.get(1)).zze().doubleValue()) ? Double.POSITIVE_INFINITY : hlr.a(r3)))));
            case '\t':
                hlr.g("toUpperCase", 0, list);
                return new woq(this.i.toUpperCase(Locale.ENGLISH));
            case '\n':
                hlr.g("toUpperCase", 0, list);
                return new woq(this.i.trim());
            case 11:
                hlr.n("match", 1, list);
                Matcher matcher = Pattern.compile(list.size() <= 0 ? "" : krrVar.b(list.get(0)).zzf()).matcher(this.i);
                return matcher.find() ? new tkq(new woq(matcher.group())) : ioq.S;
            case '\f':
                hlr.n("slice", 2, list);
                String str11 = this.i;
                double dA = hlr.a(!list.isEmpty() ? krrVar.b(list.get(0)).zze().doubleValue() : d);
                int iMax = (int) (dA < d ? Math.max(str11.length() + dA, d) : Math.min(dA, str11.length()));
                double dA2 = hlr.a(list.size() > 1 ? krrVar.b(list.get(1)).zze().doubleValue() : str11.length());
                return new woq(str11.substring(iMax, Math.max(0, ((int) (dA2 < AudioStats.AUDIO_AMPLITUDE_NONE ? Math.max(str11.length() + dA2, AudioStats.AUDIO_AMPLITUDE_NONE) : Math.min(dA2, str11.length()))) - iMax) + iMax));
            case '\r':
                hlr.n("split", 2, list);
                String str12 = this.i;
                if (str12.length() == 0) {
                    return new tkq(this);
                }
                ArrayList arrayList = new ArrayList();
                if (list.isEmpty()) {
                    arrayList.add(this);
                } else {
                    String strZzf3 = krrVar.b(list.get(0)).zzf();
                    long jM = list.size() > 1 ? hlr.m(krrVar.b(list.get(1)).zze().doubleValue()) : 2147483647L;
                    if (jM == 0) {
                        return new tkq();
                    }
                    String[] strArrSplit = str12.split(Pattern.quote(strZzf3), ((int) jM) + 1);
                    int length = strArrSplit.length;
                    if (!strZzf3.isEmpty() || strArrSplit.length <= 0) {
                        i2 = 0;
                    } else {
                        boolean zIsEmpty = strArrSplit[0].isEmpty();
                        i2 = zIsEmpty;
                        if (strArrSplit[strArrSplit.length - 1].isEmpty()) {
                            length = strArrSplit.length - 1;
                            i2 = zIsEmpty;
                        }
                    }
                    if (strArrSplit.length > jM) {
                        length--;
                    }
                    while (i2 < length) {
                        arrayList.add(new woq(strArrSplit[i2]));
                        i2++;
                    }
                }
                return new tkq(arrayList);
            case 14:
                hlr.n("substring", 2, list);
                String str13 = this.i;
                int iA2 = !list.isEmpty() ? (int) hlr.a(krrVar.b(list.get(0)).zze().doubleValue()) : 0;
                int iA3 = list.size() > 1 ? (int) hlr.a(krrVar.b(list.get(1)).zze().doubleValue()) : str13.length();
                int iMin = Math.min(Math.max(iA2, 0), str13.length());
                int iMin2 = Math.min(Math.max(iA3, 0), str13.length());
                return new woq(str13.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
            case 15:
                woqVar = this;
                hlr.n("replace", 2, list);
                ioq ioqVarC = ioq.P;
                String strZzf4 = ioqVarC.zzf();
                if (!list.isEmpty()) {
                    strZzf4 = krrVar.b(list.get(0)).zzf();
                    if (list.size() > 1) {
                        ioqVarC = krrVar.b(list.get(1));
                    }
                }
                String str14 = woqVar.i;
                int iIndexOf = str14.indexOf(strZzf4);
                if (iIndexOf >= 0) {
                    if (ioqVarC instanceof gnq) {
                        i3 = 0;
                        ioqVarC = ((gnq) ioqVarC).c(krrVar, Arrays.asList(new woq(strZzf4), new dmq(Double.valueOf(iIndexOf)), woqVar));
                    } else {
                        i3 = 0;
                    }
                    return new woq(str14.substring(i3, iIndexOf) + ioqVarC.zzf() + str14.substring(iIndexOf + strZzf4.length()));
                }
                return woqVar;
            case 16:
                hlr.n("indexOf", 2, list);
                String str15 = this.i;
                if (list.size() <= 0) {
                    strZzf = ioq.P.zzf();
                    krrVar2 = krrVar;
                } else {
                    krrVar2 = krrVar;
                    strZzf = krrVar2.b(list.get(0)).zzf();
                }
                return new dmq(Double.valueOf(str15.indexOf(strZzf, (int) hlr.a(list.size() < 2 ? d : krrVar2.b(list.get(1)).zze().doubleValue()))));
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof woq) {
            return this.i.equals(((woq) obj).i);
        }
        return false;
    }

    public final int hashCode() {
        return this.i.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator<ioq> iterator() {
        return new npq(this);
    }

    public final String toString() {
        return "\"" + this.i + "\"";
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final ioq zzc() {
        return new woq(this.i);
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Boolean zzd() {
        return Boolean.valueOf(!this.i.isEmpty());
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Double zze() {
        if (this.i.isEmpty()) {
            return Double.valueOf(AudioStats.AUDIO_AMPLITUDE_NONE);
        }
        try {
            return Double.valueOf(this.i);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final String zzf() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.ioq
    public final Iterator<ioq> zzh() {
        return new tpq(this);
    }
}
