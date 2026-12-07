package com.heytap.health.watchface.business.creation.category.template.fragment;

import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.heytap.health.watchface.business.creation.category.template.fragment.ImageMultiTabFragment$observeTemplateImages$1;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.ImageMultiTabFragment$observeTemplateImages$1$1$1", f = "ImageMultiTabFragment.kt", i = {0, 0}, l = {FitnessProto$FitnessCmdId.CMD_MCU_CALORIE_GOAL_VALUE}, m = "emit", n = {"state", "tid"}, s = {"L$0", "L$1"})
/* loaded from: classes2.dex */
public final class ImageMultiTabFragment$observeTemplateImages$1$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ImageMultiTabFragment$observeTemplateImages$1.AnonymousClass1.C04481<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ImageMultiTabFragment$observeTemplateImages$1$1$1$emit$1(ImageMultiTabFragment$observeTemplateImages$1.AnonymousClass1.C04481<? super T> c04481, Continuation<? super ImageMultiTabFragment$observeTemplateImages$1$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = c04481;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
