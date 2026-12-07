package com.heytap.health.watchface.business.creation.category.template.fragment;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.ImageNormalTabFragment", f = "ImageNormalTabFragment.kt", i = {0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, l = {1026, AnalyticsListener.EVENT_AUDIO_TRACK_INITIALIZED, 1036}, m = "appendImageViaSmartLayoutChain", n = {"draft", "widgetId", "draft", "widgetId", "rsp", "newItem", "current", "draft", "widgetId", "rsp", "newItem", "current"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes2.dex */
public final class ImageNormalTabFragment$appendImageViaSmartLayoutChain$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ImageNormalTabFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageNormalTabFragment$appendImageViaSmartLayoutChain$1(ImageNormalTabFragment imageNormalTabFragment, Continuation<? super ImageNormalTabFragment$appendImageViaSmartLayoutChain$1> continuation) {
        super(continuation);
        this.this$0 = imageNormalTabFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.U1(null, null, this);
    }
}
