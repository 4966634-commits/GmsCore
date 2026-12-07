package com.heytap.nearx.taphttp.statitics;

import com.heytap.common.manager.ApkInfo;
import com.oplus.aiunit.vision.nn9;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/heytap/common/manager/ApkInfo;", "invoke"}, k = 3, mv = {1, 4, 0})
/* loaded from: classes8.dex */
final class HttpStatHelper$apkInfo$2 extends Lambda implements Function0<ApkInfo> {
    final /* synthetic */ nn9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpStatHelper$apkInfo$2(nn9 nn9Var) {
        super(0);
        this.this$0 = nn9Var;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final ApkInfo invoke() {
        return new ApkInfo(this.this$0.getContext(), this.this$0.getLogger());
    }
}
