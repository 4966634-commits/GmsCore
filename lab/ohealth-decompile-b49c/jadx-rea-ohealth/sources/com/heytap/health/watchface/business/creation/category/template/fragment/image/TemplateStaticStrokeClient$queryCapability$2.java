package com.heytap.health.watchface.business.creation.category.template.fragment.image;

import com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateStaticStrokeClient;
import com.oplus.aiunit.vision.hnp;
import com.oplus.gallery.openapi.stroke.ExtStrokeApi;
import com.oplus.gallery.openapi.stroke.IExtGalleryStrokeOpenService;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient$c;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/heytap/health/watchface/business/creation/category/template/fragment/image/TemplateStaticStrokeClient$c;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.watchface.business.creation.category.template.fragment.image.TemplateStaticStrokeClient$queryCapability$2", f = "TemplateStaticStrokeClient.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
final class TemplateStaticStrokeClient$queryCapability$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TemplateStaticStrokeClient.StrokeCapability>, Object> {
    int label;
    final /* synthetic */ TemplateStaticStrokeClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TemplateStaticStrokeClient$queryCapability$2(TemplateStaticStrokeClient templateStaticStrokeClient, Continuation<? super TemplateStaticStrokeClient$queryCapability$2> continuation) {
        super(2, continuation);
        this.this$0 = templateStaticStrokeClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TemplateStaticStrokeClient$queryCapability$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        List<Integer> listEmptyList;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            TemplateStaticStrokeClient templateStaticStrokeClient = this.this$0;
            this.label = 1;
            obj = templateStaticStrokeClient.k(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        IExtGalleryStrokeOpenService iExtGalleryStrokeOpenService = (IExtGalleryStrokeOpenService) obj;
        if (iExtGalleryStrokeOpenService == null) {
            hnp.g("strokePreview", "queryCapability bindService failed");
            return new TemplateStaticStrokeClient.StrokeCapability(false, CollectionsKt.emptyList());
        }
        try {
            List<String> supportedCapabilities = iExtGalleryStrokeOpenService.getSupportedCapabilities();
            List list = supportedCapabilities != null ? CollectionsKt.toList(supportedCapabilities) : null;
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
            boolean zContains = list.contains(ExtStrokeApi.CAPABILITY_EXTERNAL_STROKE);
            if (zContains) {
                int[] supportedStrokeStyles = iExtGalleryStrokeOpenService.getSupportedStrokeStyles();
                listEmptyList = supportedStrokeStyles != null ? ArraysKt.toList(supportedStrokeStyles) : null;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            hnp.d("strokePreview", "queryCapability supported=" + zContains + " styles=" + listEmptyList + " capabilities=" + list);
            return new TemplateStaticStrokeClient.StrokeCapability(zContains, listEmptyList);
        } catch (Exception e) {
            hnp.g("strokePreview", "queryCapability failed: " + e.getMessage());
            return new TemplateStaticStrokeClient.StrokeCapability(false, CollectionsKt.emptyList());
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TemplateStaticStrokeClient.StrokeCapability> continuation) {
        return ((TemplateStaticStrokeClient$queryCapability$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
