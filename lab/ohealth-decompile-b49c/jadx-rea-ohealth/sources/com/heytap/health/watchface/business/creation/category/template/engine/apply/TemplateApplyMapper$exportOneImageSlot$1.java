package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateApplyMapper", f = "TemplateApplyMapper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {1761, 1764}, m = "exportOneImageSlot", n = {"context", HttpHeaders.CTX, "item", "packRoot", "overlayBundle", "applySlotTiming", "packParams", "this_$iv", "name$iv", "$completion", "index", "screenW", "screenH", "isLinkage", "slotW", "slotH", "$i$f$stageSuspend", "t0$iv", "$i$a$-stageSuspend-TemplateApplyMapper$exportOneImageSlot$exportOutcome$1", "context", HttpHeaders.CTX, "item", "packRoot", "overlayBundle", "applySlotTiming", "packParams", "index", "screenW", "screenH", "isLinkage", "slotW", "slotH"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "I$0", "I$1", "I$2", "Z$0", "I$3", "I$4", "I$5", "J$0", "I$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "Z$0", "I$3", "I$4"})
/* loaded from: classes2.dex */
public final class TemplateApplyMapper$exportOneImageSlot$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    int I$4;
    int I$5;
    int I$6;
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateApplyMapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateApplyMapper$exportOneImageSlot$1(TemplateApplyMapper templateApplyMapper, Continuation<? super TemplateApplyMapper$exportOneImageSlot$1> continuation) {
        super(continuation);
        this.this$0 = templateApplyMapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.k0(null, null, 0, null, 0, 0, null, false, this);
    }
}
