package com.heytap.health.watch.calendar.ui;

import android.os.RemoteException;
import androidx.media3.exoplayer.ExoPlayer;
import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.health.watch.calendar.aidl.ICalendarSync;
import com.heytap.health.watch.calendar.service.CalendarApi;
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
import kotlinx.coroutines.DelayKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.calendar.ui.CalendarManagementActivity$onCreate$1$1$hasPermissions$1", f = "CalendarManagementActivity.kt", i = {}, l = {Opcodes.IF_ICMPEQ}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCalendarManagementActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarManagementActivity.kt\ncom/heytap/health/watch/calendar/ui/CalendarManagementActivity$onCreate$1$1$hasPermissions$1\n+ 2 CalHealthUtils.kt\ncom/heytap/health/watch/calendar/utils/CalHealthUtils\n*L\n1#1,391:1\n379#2,6:392\n*S KotlinDebug\n*F\n+ 1 CalendarManagementActivity.kt\ncom/heytap/health/watch/calendar/ui/CalendarManagementActivity$onCreate$1$1$hasPermissions$1\n*L\n160#1:392,6\n*E\n"})
/* loaded from: classes2.dex */
public final class CalendarManagementActivity$onCreate$1$1$hasPermissions$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public CalendarManagementActivity$onCreate$1$1$hasPermissions$1(Continuation<? super CalendarManagementActivity$onCreate$1$1$hasPermissions$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CalendarManagementActivity$onCreate$1$1$hasPermissions$1(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.delay(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        el2 el2Var = el2.a;
        try {
            ICalendarSync iCalendarSyncB = CalendarApi.INSTANCE.b();
            if (iCalendarSyncB != null) {
                iCalendarSyncB.onAction(2);
            }
        } catch (RemoteException e) {
            f2b.g("CalHealth.CalUtils", "tryRemoteException " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CalendarManagementActivity$onCreate$1$1$hasPermissions$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
