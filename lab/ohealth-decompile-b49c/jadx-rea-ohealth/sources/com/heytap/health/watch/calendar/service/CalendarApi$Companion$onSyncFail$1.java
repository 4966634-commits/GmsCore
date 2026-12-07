package com.heytap.health.watch.calendar.service;

import android.os.RemoteException;
import com.heytap.health.watch.calendar.aidl.ICalendarSync;
import com.oplus.aiunit.vision.el2;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.calendar.service.CalendarApi$Companion$onSyncFail$1", f = "CalendarApiProvider.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCalendarApiProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarApiProvider.kt\ncom/heytap/health/watch/calendar/service/CalendarApi$Companion$onSyncFail$1\n+ 2 CalHealthUtils.kt\ncom/heytap/health/watch/calendar/utils/CalHealthUtils\n*L\n1#1,194:1\n379#2,6:195\n*S KotlinDebug\n*F\n+ 1 CalendarApiProvider.kt\ncom/heytap/health/watch/calendar/service/CalendarApi$Companion$onSyncFail$1\n*L\n178#1:195,6\n*E\n"})
/* loaded from: classes2.dex */
public final class CalendarApi$Companion$onSyncFail$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $errorCode;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarApi$Companion$onSyncFail$1(int i, Continuation<? super CalendarApi$Companion$onSyncFail$1> continuation) {
        super(2, continuation);
        this.$errorCode = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CalendarApi$Companion$onSyncFail$1(this.$errorCode, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        el2 el2Var = el2.a;
        int i = this.$errorCode;
        try {
            ICalendarSync iCalendarSyncB = CalendarApi.INSTANCE.b();
            if (iCalendarSyncB != null) {
                iCalendarSyncB.onSyncFail(i);
            }
        } catch (RemoteException e) {
            f2b.g("CalHealth.CalUtils", "tryRemoteException " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CalendarApi$Companion$onSyncFail$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
