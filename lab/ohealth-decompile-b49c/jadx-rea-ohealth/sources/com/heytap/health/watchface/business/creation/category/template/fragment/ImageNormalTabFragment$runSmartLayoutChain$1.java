package com.heytap.health.watchface.business.creation.category.template.fragment;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.ImageNormalTabFragment", f = "ImageNormalTabFragment.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {1081}, m = "runSmartLayoutChain", n = {"draft", "template", "frameItem", "editActivity", "rootDir", "deviceInfo", "timeStyles", "timeRender", "primaryTime", "timeRect", "hydrated", "isSmart"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "I$0"})
/* loaded from: classes2.dex */
public final class ImageNormalTabFragment$runSmartLayoutChain$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ImageNormalTabFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageNormalTabFragment$runSmartLayoutChain$1(ImageNormalTabFragment imageNormalTabFragment, Continuation<? super ImageNormalTabFragment$runSmartLayoutChain$1> continuation) {
        super(continuation);
        this.this$0 = imageNormalTabFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.F3(null, this);
    }
}
