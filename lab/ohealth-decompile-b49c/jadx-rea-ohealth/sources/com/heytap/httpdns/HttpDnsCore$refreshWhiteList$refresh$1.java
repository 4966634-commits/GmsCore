package com.heytap.httpdns;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 4, 0})
/* loaded from: classes2.dex */
final class HttpDnsCore$refreshWhiteList$refresh$1 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ boolean $force;
    final /* synthetic */ HttpDnsCore this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpDnsCore$refreshWhiteList$refresh$1(HttpDnsCore httpDnsCore, boolean z) {
        super(0);
        this.this$0 = httpDnsCore;
        this.$force = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Boolean invoke() {
        return Boolean.valueOf(invoke2());
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final boolean invoke2() {
        if (this.$force) {
            return this.this$0.getWhiteDnsLogic().x();
        }
        if (this.this$0.getWhiteDnsLogic().w()) {
            return this.this$0.getWhiteDnsLogic().x();
        }
        return false;
    }
}
