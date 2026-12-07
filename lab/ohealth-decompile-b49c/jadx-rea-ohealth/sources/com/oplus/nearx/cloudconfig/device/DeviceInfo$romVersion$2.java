package com.oplus.nearx.cloudconfig.device;

import com.oplus.aiunit.vision.pim;
import com.oplus.aiunit.vision.vv5;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 16})
/* loaded from: classes10.dex */
final class DeviceInfo$romVersion$2 extends Lambda implements Function0<String> {
    final /* synthetic */ vv5 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceInfo$romVersion$2(vv5 vv5Var) {
        super(0);
        this.this$0 = vv5Var;
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final String invoke() {
        return pim.c.b(this.this$0.OBRAND_ROM_VERSION, "");
    }
}
