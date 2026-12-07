package com.heytap.httpdns.serverHost;

import com.oplus.aiunit.vision.qv9;
import com.oplus.aiunit.vision.rv9;
import com.oplus.aiunit.vision.sv9;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/qv9;", "it", "Lcom/oplus/aiunit/vision/sv9;", "invoke", "(Lcom/oplus/aiunit/vision/qv9;)Lcom/oplus/aiunit/vision/sv9;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class DnsServerClient$sendRequest$1 extends Lambda implements Function1<qv9, sv9> {
    final /* synthetic */ rv9 $handle;
    final /* synthetic */ qv9 $this_sendRequest;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DnsServerClient$sendRequest$1(qv9 qv9Var, rv9 rv9Var) {
        super(1);
        this.$this_sendRequest = qv9Var;
        this.$handle = rv9Var;
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final sv9 invoke(@NotNull qv9 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return this.$handle.a(this.$this_sendRequest);
    }
}
