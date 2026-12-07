package com.heytap.health.watchface.business.creation.category.template.fragment;

import android.graphics.Bitmap;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.oplus.aiunit.vision.TemplateUiState;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/x2n;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/x2n;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.BaseTemplateTabFragment$awaitSamplingImageReady$2", f = "BaseTemplateTabFragment.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class BaseTemplateTabFragment$awaitSamplingImageReady$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateUiState>, Object> {
    int label;
    final /* synthetic */ BaseTemplateTabFragment this$0;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/oplus/aiunit/vision/x2n;", "state", "", "<anonymous>", "(Lcom/oplus/aiunit/vision/x2n;)Z"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.BaseTemplateTabFragment$awaitSamplingImageReady$2$1", f = "BaseTemplateTabFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nBaseTemplateTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseTemplateTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/BaseTemplateTabFragment$awaitSamplingImageReady$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,205:1\n1761#2,3:206\n*S KotlinDebug\n*F\n+ 1 BaseTemplateTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/BaseTemplateTabFragment$awaitSamplingImageReady$2$1\n*L\n105#1:206,3\n*E\n"})
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.BaseTemplateTabFragment$awaitSamplingImageReady$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<TemplateUiState, Continuation<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(TemplateUiState templateUiState, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass1) create(templateUiState, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Bitmap dofBitmap;
            TemplateUiState templateUiState = (TemplateUiState) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<TemplateImageItem> listB = templateUiState.getImage().b();
            boolean z = false;
            if (!(listB instanceof Collection) || !listB.isEmpty()) {
                for (TemplateImageItem templateImageItem : listB) {
                    Bitmap origin = templateImageItem.getOrigin();
                    if ((origin != null && !origin.isRecycled()) || ((dofBitmap = templateImageItem.getDofBitmap()) != null && !dofBitmap.isRecycled())) {
                        z = true;
                        break;
                    }
                }
            }
            return Boxing.boxBoolean(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTemplateTabFragment$awaitSamplingImageReady$2(BaseTemplateTabFragment baseTemplateTabFragment, Continuation<? super BaseTemplateTabFragment$awaitSamplingImageReady$2> continuation) {
        super(2, continuation);
        this.this$0 = baseTemplateTabFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseTemplateTabFragment$awaitSamplingImageReady$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        StateFlow<TemplateUiState> stateFlowG1 = this.this$0.p0().g1();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
        this.label = 1;
        Object objFirst = FlowKt.first(stateFlowG1, anonymousClass1, this);
        return objFirst == coroutine_suspended ? coroutine_suspended : objFirst;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateUiState> continuation) {
        return ((BaseTemplateTabFragment$awaitSamplingImageReady$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
