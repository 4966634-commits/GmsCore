package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.oa0;

/* loaded from: classes9.dex */
public final class yw0 extends oa0 {
    public final Integer a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;

    public static final class b extends oa0.a {
        public Integer a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;
        public String j;
        public String k;
        public String l;

        @Override // com.oplus.aiunit.vision.oa0.a
        public oa0 a() {
            return new yw0(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l);
        }

        @Override // com.oplus.aiunit.vision.oa0.a
        public oa0.a b(@Nullable String str) {
            this.l = str;
            return this;
        }

        @Override // com.oplus.aiunit.vision.oa0.a
        public oa0.a c(@Nullable String str) {
            this.j = str;
            return this;
        }

        @Override // com.oplus.aiunit.vision.oa0.a
        public oa0.a d(@Nullable String str) {
            this.d = str;
            return this;
        }

        @Override // com.oplus.aiunit.vision.oa0.a
        public oa0.a e(@Nullable String str) {
            this.h = str;
            return this;
        }

        @Override // com.oplus.aiunit.vision.oa0.a
        public oa0.a f(@Nullable String str) {
            this.c = str;
            return this;
        }

        @Override // com.oplus.aiunit.vision.oa0.a
        public oa0.a g(@Nullable String str) {
            this.i = str;
            return this;
        }

        @Override // com.oplus.aiunit.vision.oa0.a
        public oa0.a h(@Nullable String str) {
            this.g = str;
            return this;
        }

        @Override // com.oplus.aiunit.vision.oa0.a
        public oa0.a i(@Nullable String str) {
            this.k = str;
            return this;
        }

        @Override // com.oplus.aiunit.vision.oa0.a
        public oa0.a j(@Nullable String str) {
            this.b = str;
            return this;
        }

        @Override // com.oplus.aiunit.vision.oa0.a
        public oa0.a k(@Nullable String str) {
            this.f = str;
            return this;
        }

        @Override // com.oplus.aiunit.vision.oa0.a
        public oa0.a l(@Nullable String str) {
            this.e = str;
            return this;
        }

        @Override // com.oplus.aiunit.vision.oa0.a
        public oa0.a m(@Nullable Integer num) {
            this.a = num;
            return this;
        }
    }

    @Override // com.oplus.aiunit.vision.oa0
    @Nullable
    public String b() {
        return this.l;
    }

    @Override // com.oplus.aiunit.vision.oa0
    @Nullable
    public String c() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.oa0
    @Nullable
    public String d() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.oa0
    @Nullable
    public String e() {
        return this.h;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof oa0) {
            oa0 oa0Var = (oa0) obj;
            Integer num = this.a;
            if (num != null ? num.equals(oa0Var.m()) : oa0Var.m() == null) {
                String str = this.b;
                if (str != null ? str.equals(oa0Var.j()) : oa0Var.j() == null) {
                    String str2 = this.c;
                    if (str2 != null ? str2.equals(oa0Var.f()) : oa0Var.f() == null) {
                        String str3 = this.d;
                        if (str3 != null ? str3.equals(oa0Var.d()) : oa0Var.d() == null) {
                            String str4 = this.e;
                            if (str4 != null ? str4.equals(oa0Var.l()) : oa0Var.l() == null) {
                                String str5 = this.f;
                                if (str5 != null ? str5.equals(oa0Var.k()) : oa0Var.k() == null) {
                                    String str6 = this.g;
                                    if (str6 != null ? str6.equals(oa0Var.h()) : oa0Var.h() == null) {
                                        String str7 = this.h;
                                        if (str7 != null ? str7.equals(oa0Var.e()) : oa0Var.e() == null) {
                                            String str8 = this.i;
                                            if (str8 != null ? str8.equals(oa0Var.g()) : oa0Var.g() == null) {
                                                String str9 = this.j;
                                                if (str9 != null ? str9.equals(oa0Var.c()) : oa0Var.c() == null) {
                                                    String str10 = this.k;
                                                    if (str10 != null ? str10.equals(oa0Var.i()) : oa0Var.i() == null) {
                                                        String str11 = this.l;
                                                        if (str11 != null ? str11.equals(oa0Var.b()) : oa0Var.b() == null) {
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.oa0
    @Nullable
    public String f() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.oa0
    @Nullable
    public String g() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.oa0
    @Nullable
    public String h() {
        return this.g;
    }

    public int hashCode() {
        Integer num = this.a;
        int iHashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.g;
        int iHashCode7 = (iHashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.h;
        int iHashCode8 = (iHashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.i;
        int iHashCode9 = (iHashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.j;
        int iHashCode10 = (iHashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.k;
        int iHashCode11 = (iHashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.l;
        return iHashCode11 ^ (str11 != null ? str11.hashCode() : 0);
    }

    @Override // com.oplus.aiunit.vision.oa0
    @Nullable
    public String i() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.oa0
    @Nullable
    public String j() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.oa0
    @Nullable
    public String k() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.oa0
    @Nullable
    public String l() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.oa0
    @Nullable
    public Integer m() {
        return this.a;
    }

    public String toString() {
        return "AndroidClientInfo{sdkVersion=" + this.a + ", model=" + this.b + ", hardware=" + this.c + ", device=" + this.d + ", product=" + this.e + ", osBuild=" + this.f + ", manufacturer=" + this.g + ", fingerprint=" + this.h + ", locale=" + this.i + ", country=" + this.j + ", mccMnc=" + this.k + ", applicationBuild=" + this.l + "}";
    }

    public yw0(@Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11) {
        this.a = num;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = str9;
        this.k = str10;
        this.l = str11;
    }
}
