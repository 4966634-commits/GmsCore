package com.heytap.health.watchface.business.creation.category.template.manage;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.manage.TemplateImageManageActivity", f = "TemplateImageManageActivity.kt", i = {0, 0, 0, 0, 0, 0}, l = {690}, m = "enqueuePendingSmartTimeForVideos", n = {"videoItems", "scopedRoot", "template", "timePalette", "targets", "request"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
/* loaded from: classes2.dex */
public final class TemplateImageManageActivity$enqueuePendingSmartTimeForVideos$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateImageManageActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateImageManageActivity$enqueuePendingSmartTimeForVideos$1(TemplateImageManageActivity templateImageManageActivity, Continuation<? super TemplateImageManageActivity$enqueuePendingSmartTimeForVideos$1> continuation) {
        super(continuation);
        this.this$0 = templateImageManageActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.ib(null, null, this);
    }
}
