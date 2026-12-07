package com.oplus.nearx.cloudconfig.device;

import com.oplus.aiunit.vision.c2b;
import com.oplus.aiunit.vision.vv5;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
/* loaded from: classes10.dex */
final class DeviceInfo$versionCode$2 extends Lambda implements Function0<Integer> {
    final /* synthetic */ vv5 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceInfo$versionCode$2(vv5 vv5Var) {
        super(0);
        this.this$0 = vv5Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Integer invoke() {
        return Integer.valueOf(invoke2());
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final int invoke2() {
        try {
            return this.this$0.context.getPackageManager().getPackageInfo(this.this$0.context.getPackageName(), 0).versionCode;
        } catch (Throwable unused) {
            c2b.e(c2b.a, vv5.k, "getVersionCode--Exception", null, new Object[0], 4, null);
            return 0;
        }
    }
}
