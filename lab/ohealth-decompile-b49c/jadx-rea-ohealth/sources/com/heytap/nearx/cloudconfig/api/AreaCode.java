package com.heytap.nearx.cloudconfig.api;

import com.oplus.aiunit.vision.b2b;
import com.oplus.aiunit.vision.sm0;
import com.oplus.aiunit.vision.sv7;
import com.oplus.aiunit.vision.um0;
import com.oplus.aiunit.vision.vm0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\bj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/nearx/cloudconfig/api/AreaCode;", "", "", "code", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "kotlin.jvm.PlatformType", "host", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/sv7;", "areaHost$com_heytap_nearx_cloudconfig", "()Lcom/oplus/aiunit/vision/sv7;", "areaHost", "Ljava/lang/String;", "getCode", "CN", "EU", "SA", "US", "SEA", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public enum AreaCode {
    CN("cn"),
    EU("eu"),
    SA("in"),
    US("us"),
    SEA("sg");


    @NotNull
    private final String code;

    AreaCode(String str) {
        this.code = str;
    }

    @NotNull
    public final sv7 areaHost$com_heytap_nearx_cloudconfig() {
        return new sv7(um0.a(this));
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    public final String host() {
        try {
            return sm0.$EnumSwitchMapping$0[ordinal()] != 1 ? vm0.b(this.code) : vm0.a();
        } catch (Throwable th) {
            b2b.b.h("AreaCode", "无效的url, 请确保您已接入 cloudconfig-env 模块", th, new Object[0]);
            return "";
        }
    }
}
