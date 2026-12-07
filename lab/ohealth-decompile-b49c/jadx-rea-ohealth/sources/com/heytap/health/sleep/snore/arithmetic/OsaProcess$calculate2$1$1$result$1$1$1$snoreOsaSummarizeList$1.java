package com.heytap.health.sleep.snore.arithmetic;

import com.heytap.databaseengine.model.snore.SnoreOsaSummarize;
import com.oplus.aiunit.vision.ocd;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001an\u00120\u0012.\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0015\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u00030\u0005¢\u0006\u0002\b\u00060\u0002¢\u0006\u0002\b\u0006 \u0004*6\u00120\u0012.\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0015\u0012\f\u0012\n \u0004*\u0004\u0018\u00010\u00030\u00030\u0005¢\u0006\u0002\b\u00060\u0002¢\u0006\u0002\b\u0006\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/ocd;", "", "Lcom/heytap/databaseengine/model/snore/SnoreOsaSummarize;", "kotlin.jvm.PlatformType", "", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/ocd;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.sleep.snore.arithmetic.OsaProcess$calculate2$1$1$result$1$1$1$snoreOsaSummarizeList$1", f = "OsaProcess.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class OsaProcess$calculate2$1$1$result$1$1$1$snoreOsaSummarizeList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ocd<List<SnoreOsaSummarize>>>, Object> {
    final /* synthetic */ long $theDayAfterSleepEndDayTime;
    final /* synthetic */ long $theDayBeforeSleepStartDayTime;
    int label;
    final /* synthetic */ OsaProcess this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OsaProcess$calculate2$1$1$result$1$1$1$snoreOsaSummarizeList$1(OsaProcess osaProcess, long j, long j2, Continuation<? super OsaProcess$calculate2$1$1$result$1$1$1$snoreOsaSummarizeList$1> continuation) {
        super(2, continuation);
        this.this$0 = osaProcess;
        this.$theDayBeforeSleepStartDayTime = j;
        this.$theDayAfterSleepEndDayTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OsaProcess$calculate2$1$1$result$1$1$1$snoreOsaSummarizeList$1(this.this$0, this.$theDayBeforeSleepStartDayTime, this.$theDayAfterSleepEndDayTime, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.sleepDayDataRepository.p0(this.$theDayBeforeSleepStartDayTime, this.$theDayAfterSleepEndDayTime);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ocd<List<SnoreOsaSummarize>>> continuation) {
        return ((OsaProcess$calculate2$1$1$result$1$1$1$snoreOsaSummarizeList$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
