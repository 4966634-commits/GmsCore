package com.heytap.health.watchface.business.creation.category.template.engine.apply;

import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateApplyMapper", f = "TemplateApplyMapper.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {1973}, m = "buildMultiStaticSlotSources", n = {"context", HttpHeaders.CTX, "imageItems", "packRoot", "backplateItems", "referenceItem", "overlayBundle", "screenW", "screenH"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1"})
/* loaded from: classes2.dex */
public final class TemplateApplyMapper$buildMultiStaticSlotSources$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateApplyMapper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateApplyMapper$buildMultiStaticSlotSources$1(TemplateApplyMapper templateApplyMapper, Continuation<? super TemplateApplyMapper$buildMultiStaticSlotSources$1> continuation) {
        super(continuation);
        this.this$0 = templateApplyMapper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.J(null, null, null, null, this);
    }
}
