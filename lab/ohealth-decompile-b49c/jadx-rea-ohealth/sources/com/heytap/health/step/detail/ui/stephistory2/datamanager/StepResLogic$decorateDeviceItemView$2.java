package com.heytap.health.step.detail.ui.stephistory2.datamanager;

import android.content.Context;
import android.widget.TextView;
import com.heytap.health.step.R$drawable;
import com.heytap.health.step.R$plurals;
import com.heytap.health.step.detail.ui.stephistory2.datamanager.StepResLogic;
import com.heytap.health.step.detail.ui.stephistory2.net.MobileMsgBean;
import com.heytap.health.step.detail.ui.stephistory2.view.StepResItemView;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.xim;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/heytap/health/step/detail/ui/stephistory2/view/StepResItemView;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.datamanager.StepResLogic$decorateDeviceItemView$2", f = "StepResLogic.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {192}, m = "invokeSuspend", n = {"$this$map$iv", "$this$mapTo$iv$iv", "destination$iv$iv", "item$iv$iv", "it", "$this$invokeSuspend_u24lambda_u241_u24lambda_u240", "$i$f$map", "$i$f$mapTo", "$i$a$-map-StepResLogic$decorateDeviceItemView$2$1", "$i$a$-apply-StepResLogic$decorateDeviceItemView$2$1$1"}, s = {"L$0", "L$3", "L$4", "L$6", "L$7", "L$9", "I$0", "I$1", "I$2", "I$3"})
@SourceDebugExtension({"SMAP\nStepResLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepResLogic.kt\ncom/heytap/health/step/detail/ui/stephistory2/datamanager/StepResLogic$decorateDeviceItemView$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,307:1\n1563#2:308\n1634#2,3:309\n*S KotlinDebug\n*F\n+ 1 StepResLogic.kt\ncom/heytap/health/step/detail/ui/stephistory2/datamanager/StepResLogic$decorateDeviceItemView$2\n*L\n190#1:308\n190#1:309,3\n*E\n"})
/* loaded from: classes11.dex */
public final class StepResLogic$decorateDeviceItemView$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends StepResItemView>>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ List<MobileMsgBean> $mobileList;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ StepResLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepResLogic$decorateDeviceItemView$2(List<MobileMsgBean> list, Context context, StepResLogic stepResLogic, Continuation<? super StepResLogic$decorateDeviceItemView$2> continuation) {
        super(2, continuation);
        this.$mobileList = list;
        this.$context = context;
        this.this$0 = stepResLogic;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepResLogic$decorateDeviceItemView$2(this.$mobileList, this.$context, this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0120  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x00c4 -> B:15:0x00ce). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Collection arrayList;
        Object obj2;
        Context context;
        StepResLogic stepResLogic;
        Iterator it;
        Object obj3;
        int i;
        int i2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        int i4 = 0;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            List<MobileMsgBean> list = this.$mobileList;
            Context context2 = this.$context;
            StepResLogic stepResLogic2 = this.this$0;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            obj2 = list;
            context = context2;
            stepResLogic = stepResLogic2;
            it = list.iterator();
            obj3 = obj2;
            i = 0;
            i2 = 0;
            if (it.hasNext()) {
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$1;
            i2 = this.I$0;
            arrayList = (Collection) this.L$11;
            TextView textView = (TextView) this.L$10;
            StepResItemView stepResItemView = (StepResItemView) this.L$9;
            StepResItemView stepResItemView2 = (StepResItemView) this.L$8;
            MobileMsgBean mobileMsgBean = (MobileMsgBean) this.L$7;
            Iterator it2 = (Iterator) this.L$5;
            Collection collection = (Collection) this.L$4;
            Object obj4 = (Iterable) this.L$3;
            StepResLogic stepResLogic3 = (StepResLogic) this.L$2;
            Context context3 = (Context) this.L$1;
            obj3 = (Iterable) this.L$0;
            ResultKt.throwOnFailure(obj);
            StepResLogic stepResLogic4 = stepResLogic3;
            Context context4 = context3;
            Iterator it3 = it2;
            Object obj5 = obj4;
            StepResItemView stepResItemView3 = stepResItemView2;
            MobileMsgBean mobileMsgBean2 = mobileMsgBean;
            TextView textView2 = textView;
            StepResItemView stepResItemView4 = stepResItemView;
            Collection collection2 = collection;
            Object objG = obj;
            textView2.setText((CharSequence) objG);
            if (Intrinsics.areEqual(mobileMsgBean2.getMobileUniqueId(), xim.k())) {
                stepResItemView4.k.setVisibility(i4);
            }
            stepResItemView4.l.setText(w0h.h(R$plurals.step_steps1, mobileMsgBean2.getStep()));
            stepResItemView4.i.setImageDrawable(mobileMsgBean2.getDeviceType() != StepResLogic.DeviceType.MOBILE.getDeviceType() ? w0h.g(R$drawable.step_phone) : w0h.g(R$drawable.step_watch));
            arrayList.add(stepResItemView3);
            arrayList = collection2;
            it = it3;
            obj2 = obj5;
            stepResLogic = stepResLogic4;
            context = context4;
            i4 = 0;
            if (it.hasNext()) {
                Object next = it.next();
                MobileMsgBean mobileMsgBean3 = (MobileMsgBean) next;
                StepResItemView stepResItemView5 = new StepResItemView(context);
                textView2 = stepResItemView5.j;
                this.L$0 = SpillingKt.nullOutSpilledVariable(obj3);
                this.L$1 = context;
                this.L$2 = stepResLogic;
                this.L$3 = SpillingKt.nullOutSpilledVariable(obj2);
                this.L$4 = arrayList;
                this.L$5 = it;
                this.L$6 = SpillingKt.nullOutSpilledVariable(next);
                this.L$7 = mobileMsgBean3;
                this.L$8 = stepResItemView5;
                this.L$9 = stepResItemView5;
                this.L$10 = textView2;
                this.L$11 = arrayList;
                this.I$0 = i2;
                this.I$1 = i;
                this.I$2 = i4;
                this.I$3 = i4;
                this.label = 1;
                objG = stepResLogic.g(mobileMsgBean3, this);
                if (objG == coroutine_suspended) {
                    return coroutine_suspended;
                }
                stepResLogic4 = stepResLogic;
                context4 = context;
                it3 = it;
                obj5 = obj2;
                stepResItemView3 = stepResItemView5;
                mobileMsgBean2 = mobileMsgBean3;
                collection2 = arrayList;
                stepResItemView4 = stepResItemView3;
                textView2.setText((CharSequence) objG);
                if (Intrinsics.areEqual(mobileMsgBean2.getMobileUniqueId(), xim.k())) {
                }
                stepResItemView4.l.setText(w0h.h(R$plurals.step_steps1, mobileMsgBean2.getStep()));
                stepResItemView4.i.setImageDrawable(mobileMsgBean2.getDeviceType() != StepResLogic.DeviceType.MOBILE.getDeviceType() ? w0h.g(R$drawable.step_phone) : w0h.g(R$drawable.step_watch));
                arrayList.add(stepResItemView3);
                arrayList = collection2;
                it = it3;
                obj2 = obj5;
                stepResLogic = stepResLogic4;
                context = context4;
                i4 = 0;
                if (it.hasNext()) {
                    return (List) arrayList;
                }
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends StepResItemView>> continuation) {
        return ((StepResLogic$decorateDeviceItemView$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
