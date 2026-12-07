package com.heytap.health.watchface.business.creation.category.template.preview.vp.video;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.preview.vp.video.TemplateVpVideoTrackHolder", f = "TemplateVpVideoTrackHolder.kt", i = {}, l = {874, 880, 891, 893}, m = "awaitPresentedThenMarkLegacy", n = {}, s = {})
/* loaded from: classes2.dex */
public final class TemplateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateVpVideoTrackHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1(TemplateVpVideoTrackHolder templateVpVideoTrackHolder, Continuation<? super TemplateVpVideoTrackHolder$awaitPresentedThenMarkLegacy$1> continuation) {
        super(continuation);
        this.this$0 = templateVpVideoTrackHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.r(this);
    }
}
