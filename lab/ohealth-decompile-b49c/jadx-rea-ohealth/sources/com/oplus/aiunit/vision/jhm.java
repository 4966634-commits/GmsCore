package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/jhm;", "", "<init>", "()V", "", "b", "()Z", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class jhm {

    @NotNull
    public static final jhm a = new jhm();

    public static final boolean c(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.e8() || applyInfo.D8(es5.BaseDevice.a.c.c);
    }

    public final boolean b() {
        return xim.y() && !((Boolean) ur5.d(lo4.managerApi.getCurrActiveMac()).a(new Function1() { // from class: com.oplus.aiunit.vision.hhm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(jhm.c((uv5) obj));
            }
        })).booleanValue();
    }
}
