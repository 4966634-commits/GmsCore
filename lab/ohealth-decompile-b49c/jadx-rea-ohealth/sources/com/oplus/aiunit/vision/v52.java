package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public final class v52 implements jw6 {
    public static final String c;
    public static final String d;
    public static final String e;
    public static final Set<hx6> f;
    public static final v52 g;
    public static final v52 h;

    @NonNull
    public final String a;

    @Nullable
    public final String b;

    static {
        String strA = mpl.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        c = strA;
        String strA2 = mpl.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        d = strA2;
        String strA3 = mpl.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        e = strA3;
        f = Collections.unmodifiableSet(new HashSet(Arrays.asList(hx6.b("proto"), hx6.b("json"))));
        g = new v52(strA, null);
        h = new v52(strA2, strA3);
    }

    public v52(@NonNull String str, @Nullable String str2) {
        this.a = str;
        this.b = str2;
    }

    @NonNull
    public static v52 c(@NonNull byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new v52(str2, str3);
    }

    @Override // com.oplus.aiunit.vision.jw6
    public Set<hx6> a() {
        return f;
    }

    @Nullable
    public byte[] b() {
        String str = this.b;
        if (str == null && this.a == null) {
            return null;
        }
        String str2 = this.a;
        if (str == null) {
            str = "";
        }
        return String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(Charset.forName("UTF-8"));
    }

    @Nullable
    public String d() {
        return this.b;
    }

    @NonNull
    public String e() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.jo5
    @Nullable
    public byte[] getExtras() {
        return b();
    }

    @Override // com.oplus.aiunit.vision.jo5
    @NonNull
    public String getName() {
        return "cct";
    }
}
