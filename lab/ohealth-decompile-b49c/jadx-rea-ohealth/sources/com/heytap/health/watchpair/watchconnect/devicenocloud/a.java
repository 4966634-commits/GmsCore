package com.heytap.health.watchpair.watchconnect.devicenocloud;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.gson.annotations.SerializedName;
import com.oplus.pantaconnect.sdk.discovery.fusion.ServiceNodeBundleKeys;
import java.util.List;

/* loaded from: classes2.dex */
public class a {

    @SerializedName("deviceModel")
    private String a;

    @SerializedName(TtmlNode.TAG_BODY)
    private C0459a b;

    /* renamed from: com.heytap.health.watchpair.watchconnect.devicenocloud.a$a, reason: collision with other inner class name */
    public class C0459a {

        @SerializedName(ServiceNodeBundleKeys.DEVICE_NAME)
        private String a;

        @SerializedName("skuList")
        private List<b> b;

        public String a() {
            return this.a;
        }

        public List<b> b() {
            return this.b;
        }
    }

    public class b {

        @SerializedName("defaultSku")
        private int a;

        @SerializedName("skuCode")
        private String b;

        @SerializedName("skuDesc")
        private String c;

        @SerializedName("skuAlias")
        private String d;

        public int a() {
            return this.a;
        }

        public String b() {
            return this.d;
        }

        public String c() {
            return this.b;
        }

        public String d() {
            return this.c;
        }
    }

    public C0459a a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }
}
