package com.heytap.nearx.cloudconfig.impl;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "invoke", "com/heytap/nearx/cloudconfig/impl/FileServiceImpl$observeFile$1$2"}, k = 3, mv = {1, 1, 16})
/* loaded from: classes8.dex */
final class FileServiceImpl$observeFile$$inlined$getOrPut$lambda$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ String $configId$inlined;
    final /* synthetic */ FileServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileServiceImpl$observeFile$$inlined$getOrPut$lambda$2(FileServiceImpl fileServiceImpl, String str) {
        super(0);
        this.this$0 = fileServiceImpl;
        this.$configId$inlined = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.this$0.configObservableMap.remove(this.$configId$inlined);
    }
}
