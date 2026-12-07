package com.heytap.health.watch.watchface.base;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.heytap.health.watch.watchface.business.flexible.bean.ComplicationSummaryBean;
import com.oplus.aiunit.vision.cp9;
import com.oplus.aiunit.vision.d40;
import com.oplus.aiunit.vision.sz3;
import com.oplus.aiunit.vision.ufl;
import java.lang.ref.Reference;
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
@DebugMetadata(c = "com.heytap.health.watch.watchface.base.BaseFlexiblePresenter$onComplicationPreview$1", f = "BaseFlexiblePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nBaseFlexiblePresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseFlexiblePresenter.kt\ncom/heytap/health/watch/watchface/base/BaseFlexiblePresenter$onComplicationPreview$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,983:1\n1#2:984\n1869#3,2:985\n1869#3,2:987\n*S KotlinDebug\n*F\n+ 1 BaseFlexiblePresenter.kt\ncom/heytap/health/watch/watchface/base/BaseFlexiblePresenter$onComplicationPreview$1\n*L\n626#1:985,2\n640#1:987,2\n*E\n"})
/* loaded from: classes2.dex */
public final class BaseFlexiblePresenter$onComplicationPreview$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $providerId;
    final /* synthetic */ int $slotId;
    int label;
    final /* synthetic */ BaseFlexiblePresenter<V> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFlexiblePresenter$onComplicationPreview$1(BaseFlexiblePresenter<V> baseFlexiblePresenter, int i, int i2, Continuation<? super BaseFlexiblePresenter$onComplicationPreview$1> continuation) {
        super(2, continuation);
        this.this$0 = baseFlexiblePresenter;
        this.$providerId = i;
        this.$slotId = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseFlexiblePresenter$onComplicationPreview$1(this.this$0, this.$providerId, this.$slotId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        cp9 cp9Var;
        cp9 cp9Var2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<ComplicationSummaryBean> listB = this.this$0.getMComplicationBean().b();
        int i = this.$slotId;
        Iterator<T> it = listB.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ComplicationSummaryBean) next).getSlotId() == i) {
                break;
            }
        }
        ComplicationSummaryBean complicationSummaryBean = (ComplicationSummaryBean) next;
        if (complicationSummaryBean == null) {
            return Unit.INSTANCE;
        }
        int iIndexOf = this.this$0.getMComplicationBean().b().indexOf(complicationSummaryBean);
        if (this.$providerId == 0) {
            Iterator<T> it2 = this.this$0.q0().iterator();
            while (it2.hasNext()) {
                ((d40) it2.next()).k(null, iIndexOf);
            }
            Reference reference = this.this$0.i;
            if (reference != null && (cp9Var2 = (cp9) reference.get()) != null) {
                cp9Var2.K6(this.this$0.q0());
            }
            return Unit.INSTANCE;
        }
        sz3 sz3Var = sz3.a;
        ufl uflVarN = this.this$0.q.n();
        Intrinsics.checkNotNullExpressionValue(uflVarN, "getStoreHelper(...)");
        String strO = sz3Var.o(uflVarN, this.$providerId, complicationSummaryBean.getProviderMode());
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = 2;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(strO, options);
        Iterator<T> it3 = this.this$0.q0().iterator();
        while (it3.hasNext()) {
            ((d40) it3.next()).k(bitmapDecodeFile, iIndexOf);
        }
        Reference reference2 = this.this$0.i;
        if (reference2 != null && (cp9Var = (cp9) reference2.get()) != null) {
            cp9Var.K6(this.this$0.q0());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseFlexiblePresenter$onComplicationPreview$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
