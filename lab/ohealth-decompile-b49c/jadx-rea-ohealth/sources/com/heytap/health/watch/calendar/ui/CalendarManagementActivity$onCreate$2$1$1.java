package com.heytap.health.watch.calendar.ui;

import android.os.RemoteException;
import com.coui.appcompat.button.COUIButton;
import com.heytap.health.watch.calendar.R$string;
import com.heytap.health.watch.calendar.aidl.ICalendarSync;
import com.heytap.health.watch.calendar.service.CalendarApi;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.fw8;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.watch.calendar.ui.CalendarManagementActivity$onCreate$2$1$1", f = "CalendarManagementActivity.kt", i = {}, l = {182}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CalendarManagementActivity$onCreate$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ CalendarManagementActivity this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.watch.calendar.ui.CalendarManagementActivity$onCreate$2$1$1$1", f = "CalendarManagementActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.heytap.health.watch.calendar.ui.CalendarManagementActivity$onCreate$2$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ CalendarManagementActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CalendarManagementActivity calendarManagementActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = calendarManagementActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            COUIButton cOUIButton = this.this$0.mBtSync;
            if (cOUIButton == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBtSync");
                cOUIButton = null;
            }
            cOUIButton.setText(this.this$0.getString(R$string.calendar_management_syncing));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarManagementActivity$onCreate$2$1$1(CalendarManagementActivity calendarManagementActivity, Continuation<? super CalendarManagementActivity$onCreate$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = calendarManagementActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CalendarManagementActivity$onCreate$2$1$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        COUIButton cOUIButton = null;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ICalendarSync iCalendarSyncB = CalendarApi.INSTANCE.b();
                if (iCalendarSyncB != null) {
                    iCalendarSyncB.onAction(3);
                }
                CoroutineContext coroutineContextF = fw8.a.f();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineContextF, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.mNeedShowToast = true;
        } catch (RemoteException e) {
            f2b.g("CalHealth.CMA", "RemoteException " + e.getMessage());
            COUIButton cOUIButton2 = this.this$0.mBtSync;
            if (cOUIButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBtSync");
            } else {
                cOUIButton = cOUIButton2;
            }
            cOUIButton.setEnabled(true);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CalendarManagementActivity$onCreate$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
