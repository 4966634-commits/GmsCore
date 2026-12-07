package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import com.heytap.health.watch.commonnotification.NTFCmdId;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateVideoPackExporter$SlotExportDispatcher", f = "TemplateVideoPackExporter.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {1965, NTFCmdId.CID_NTF_SYNC_NEED_ALL_ICON_VALUE}, m = "runBatch", n = {"block", "$this$withLock_u24default$iv", "permits", "$i$f$withLock", "block", "$this$withLock_u24default$iv", "permits", "$i$f$withLock", "$i$a$-withLock$default-TemplateVideoPackExporter$SlotExportDispatcher$runBatch$2"}, s = {"L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1", "I$2"})
/* loaded from: classes2.dex */
public final class TemplateVideoPackExporter$SlotExportDispatcher$runBatch$1<T> extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateVideoPackExporter.SlotExportDispatcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVideoPackExporter$SlotExportDispatcher$runBatch$1(TemplateVideoPackExporter.SlotExportDispatcher slotExportDispatcher, Continuation<? super TemplateVideoPackExporter$SlotExportDispatcher$runBatch$1> continuation) {
        super(continuation);
        this.this$0 = slotExportDispatcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.b(0, null, this);
    }
}
