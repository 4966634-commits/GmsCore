package com.oplus.aiunit.vision;

import com.google.gson.annotations.SerializedName;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes10.dex */
public class o06 {

    @SerializedName(ServiceNodeBundleKeys.DEVICE_NAME)
    private String a;

    @SerializedName("slogan")
    private String b;

    @SerializedName("imageUrl")
    private String c;

    @SerializedName("skuList")
    private List<b> d;

    public class a {

        @SerializedName("imageUrl")
        private String a;

        @SerializedName("imageTypeCode")
        private String b;

        public String a() {
            return this.b;
        }

        public String b() {
            return this.a;
        }
    }

    public static class b {

        @SerializedName("defaultSku")
        private int a;

        @SerializedName("skuCode")
        private String b;

        @SerializedName("skuDesc")
        private String c;

        @SerializedName("defaultPackageCode")
        private String d;

        @SerializedName("imageList")
        private List<a> e;

        public int a() {
            return this.a;
        }

        public List<a> b() {
            return this.e;
        }

        public String c() {
            return this.b;
        }

        public String d() {
            return this.c;
        }

        public boolean e() {
            return this.a == 1;
        }

        public void f(int i) {
            this.a = i;
        }

        public void g(String str) {
            this.b = str;
        }

        public void h(String str) {
            this.c = str;
        }

        public String toString() {
            return "ModelSku{defaultSku=" + this.a + ", skuCode='" + this.b + "', skuDesc='" + this.c + "', defaultPackageCode='" + this.d + "', imageList=" + this.e + AbstractJsonLexerKt.END_OBJ;
        }
    }

    public String a() {
        return this.a;
    }

    public List<b> b() {
        return this.d;
    }

    public void c(String str) {
        this.a = str;
    }

    public void d(List<b> list) {
        this.d = list;
    }
}
