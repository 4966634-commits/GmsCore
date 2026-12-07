package com.heytap.health.watchface.business.creation.category.template.trim;

import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.trim.TemplateVideoTrimActivity", f = "TemplateVideoTrimActivity.kt", i = {0, 0, 0, 0, 0}, l = {697}, m = "createCoverUriWithProgress", n = {"trimmedVideoUri", "animator", "progressStart", "progressEnd", TtmlNode.TAG_SPAN}, s = {"L$0", "L$1", "I$0", "I$1", "I$2"})
/* loaded from: classes2.dex */
public final class TemplateVideoTrimActivity$createCoverUriWithProgress$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TemplateVideoTrimActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateVideoTrimActivity$createCoverUriWithProgress$1(TemplateVideoTrimActivity templateVideoTrimActivity, Continuation<? super TemplateVideoTrimActivity$createCoverUriWithProgress$1> continuation) {
        super(continuation);
        this.this$0 = templateVideoTrimActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.sb(null, 0, 0, this);
    }
}
