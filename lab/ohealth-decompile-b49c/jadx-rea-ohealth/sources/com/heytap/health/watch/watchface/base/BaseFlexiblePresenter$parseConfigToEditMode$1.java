package com.heytap.health.watch.watchface.base;

import android.text.TextUtils;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.watch.watchface.business.flexible.bean.AlbumInfoExtraData;
import com.heytap.health.watch.watchface.business.flexible.bean.ComplicationSummaryBean;
import com.oplus.aiunit.vision.hnp;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.watchface.base.BaseFlexiblePresenter$parseConfigToEditMode$1", f = "BaseFlexiblePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nBaseFlexiblePresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseFlexiblePresenter.kt\ncom/heytap/health/watch/watchface/base/BaseFlexiblePresenter$parseConfigToEditMode$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,983:1\n1869#2:984\n1870#2:986\n1#3:985\n*S KotlinDebug\n*F\n+ 1 BaseFlexiblePresenter.kt\ncom/heytap/health/watch/watchface/base/BaseFlexiblePresenter$parseConfigToEditMode$1\n*L\n147#1:984\n147#1:986\n*E\n"})
/* loaded from: classes2.dex */
public final class BaseFlexiblePresenter$parseConfigToEditMode$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BaseFlexiblePresenter<V> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFlexiblePresenter$parseConfigToEditMode$1(BaseFlexiblePresenter<V> baseFlexiblePresenter, Continuation<? super BaseFlexiblePresenter$parseConfigToEditMode$1> continuation) {
        super(2, continuation);
        this.this$0 = baseFlexiblePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseFlexiblePresenter$parseConfigToEditMode$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (!TextUtils.isEmpty(this.this$0.getMExtraInfo())) {
            BaseFlexiblePresenter<V> baseFlexiblePresenter = this.this$0;
            Object objA = GsonUtil.a(baseFlexiblePresenter.getMExtraInfo(), AlbumInfoExtraData.class);
            Intrinsics.checkNotNullExpressionValue(objA, "fromJson(...)");
            baseFlexiblePresenter.R0((AlbumInfoExtraData) objA);
            List<ComplicationSummaryBean> complicationSummaryBean = this.this$0.getMConfigDataSnapshot().getComplicationSummaryBean();
            BaseFlexiblePresenter<V> baseFlexiblePresenter2 = this.this$0;
            for (ComplicationSummaryBean complicationSummaryBean2 : complicationSummaryBean) {
                Iterator<T> it = baseFlexiblePresenter2.getMComplicationBean().b().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((ComplicationSummaryBean) next).getSlotId() == complicationSummaryBean2.getSlotId()) {
                        break;
                    }
                }
                ComplicationSummaryBean complicationSummaryBean3 = (ComplicationSummaryBean) next;
                if (complicationSummaryBean3 != null) {
                    complicationSummaryBean3.setComplicationName(complicationSummaryBean2.getComplicationName());
                    complicationSummaryBean3.setProviderId(complicationSummaryBean2.getProviderId());
                }
            }
            this.this$0.getMTimeBean().copyFrom(this.this$0.getMConfigDataSnapshot().getAlbumTimeBean());
            this.this$0.getMPhotoBean().copyFrom(this.this$0.getMConfigDataSnapshot().getAlbumPhotoBean());
        }
        String TAG = this.this$0.k;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        hnp.a(TAG, "load get data ConfigDataSnapshot " + this.this$0.getMConfigDataSnapshot());
        this.this$0.z0();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseFlexiblePresenter$parseConfigToEditMode$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
