package com.heytap.health.sleep.view;

import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.sleep.view.SleepRegularityChart;
import java.util.ArrayList;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sleep.view.SleepRegularityChart$startAnimation$1", f = "SleepRegularityChart.kt", i = {0}, l = {358}, m = "invokeSuspend", n = {DataCollection.COUNT}, s = {"I$0"})
/* loaded from: classes11.dex */
public final class SleepRegularityChart$startAnimation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $duration;
    final /* synthetic */ List<SleepRegularityChart.b> $tempList;
    int I$0;
    int label;
    final /* synthetic */ SleepRegularityChart this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.sleep.view.SleepRegularityChart$startAnimation$1$1", f = "SleepRegularityChart.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.sleep.view.SleepRegularityChart$startAnimation$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<SleepRegularityChart.b> $list;
        int label;
        final /* synthetic */ SleepRegularityChart this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SleepRegularityChart sleepRegularityChart, List<SleepRegularityChart.b> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = sleepRegularityChart;
            this.$list = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$list, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.setData(this.$list);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepRegularityChart$startAnimation$1(long j, List<SleepRegularityChart.b> list, SleepRegularityChart sleepRegularityChart, Continuation<? super SleepRegularityChart$startAnimation$1> continuation) {
        super(2, continuation);
        this.$duration = j;
        this.$tempList = list;
        this.this$0 = sleepRegularityChart;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SleepRegularityChart$startAnimation$1(this.$duration, this.$tempList, this.this$0, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x002f -> B:14:0x0032). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            i = 0;
            if (i < this.$duration) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = this.I$0;
            ResultKt.throwOnFailure(obj);
            i += 10;
            ArrayList arrayList = new ArrayList();
            int size = this.$tempList.size();
            for (int i3 = 0; i3 < size; i3++) {
                SleepRegularityChart.b bVar = this.$tempList.get(i3);
                if (bVar == null) {
                    Boxing.boxBoolean(arrayList.add(null));
                } else {
                    SleepRegularityChart.b bVarB = SleepRegularityChart.b.b(bVar, 0, 0, 3, null);
                    arrayList.add(bVarB);
                    bVarB.e((int) (((bVarB.getMax() * 1.0f) * i) / this.$duration));
                }
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new AnonymousClass1(this.this$0, arrayList, null), 3, null);
            if (i < this.$duration) {
                this.I$0 = i;
                this.label = 1;
                if (DelayKt.delay(10L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i += 10;
                ArrayList arrayList2 = new ArrayList();
                int size2 = this.$tempList.size();
                while (i3 < size2) {
                }
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new AnonymousClass1(this.this$0, arrayList2, null), 3, null);
                if (i < this.$duration) {
                    return Unit.INSTANCE;
                }
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SleepRegularityChart$startAnimation$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
