package com.heytap.health.watch.notification.impl.ui;

import androidx.lifecycle.SavedStateHandle;
import com.heytap.health.watch.notification.INotificationBooleanCallback;
import com.heytap.health.watch.notification.INotificationDataCallback;
import com.heytap.health.watch.notification.NotificationRoomBean;
import com.heytap.health.watch.notification.c;
import com.heytap.sporthealth.blib.basic.BasicStateViewModel;
import com.oplus.aiunit.vision.NotificationUIBean;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/heytap/health/watch/notification/impl/ui/NTFSwitchSettingViewModel;", "Lcom/heytap/sporthealth/blib/basic/BasicStateViewModel;", "Lcom/oplus/aiunit/vision/b1d;", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "status", "d0", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNTFSwitchSettingUI.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NTFSwitchSettingUI.kt\ncom/heytap/health/watch/notification/impl/ui/NTFSwitchSettingViewModel\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,120:1\n351#2,11:121\n351#2,11:132\n*S KotlinDebug\n*F\n+ 1 NTFSwitchSettingUI.kt\ncom/heytap/health/watch/notification/impl/ui/NTFSwitchSettingViewModel\n*L\n94#1:121,11\n104#1:132,11\n*E\n"})
/* loaded from: classes2.dex */
public final class NTFSwitchSettingViewModel extends BasicStateViewModel<NotificationUIBean> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NTFSwitchSettingViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super NotificationUIBean> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        c.a.b(new INotificationDataCallback.Stub() { // from class: com.heytap.health.watch.notification.impl.ui.NTFSwitchSettingViewModel$loadData$2$1
            @Override // com.heytap.health.watch.notification.INotificationDataCallback
            public void onResult(List<NotificationRoomBean> list) {
                Object next;
                Intrinsics.checkNotNullParameter(list, "list");
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (Intrinsics.areEqual(((NotificationRoomBean) next).getPackageName(), "main_switch")) {
                            break;
                        }
                    }
                }
                NotificationRoomBean notificationRoomBean = (NotificationRoomBean) next;
                boolean isOpen = notificationRoomBean != null ? notificationRoomBean.getIsOpen() : false;
                CancellableContinuation<NotificationUIBean> cancellableContinuation = cancellableContinuationImpl;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(new NotificationUIBean(isOpen, list)));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Nullable
    public final Object d0(final boolean z, @NotNull Continuation<? super Boolean> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        c.a.e("main_switch", z, new INotificationBooleanCallback.Stub() { // from class: com.heytap.health.watch.notification.impl.ui.NTFSwitchSettingViewModel$changeMainSwitch$2$1

            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            public static final class a implements Function1<NotificationUIBean, NotificationUIBean> {
                public final /* synthetic */ boolean i;

                public a(boolean z) {
                    this.i = z;
                }

                @Override // kotlin.jvm.functions.Function1
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final NotificationUIBean invoke(NotificationUIBean update) {
                    Intrinsics.checkNotNullParameter(update, "$this$update");
                    return NotificationUIBean.b(update, this.i, null, 2, null);
                }
            }

            @Override // com.heytap.health.watch.notification.INotificationBooleanCallback
            public void onResult(boolean result) {
                if (result) {
                    this.this$0.Z(new a(z));
                }
                CancellableContinuation<Boolean> cancellableContinuation = cancellableContinuationImpl;
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuation.resumeWith(Result.m4889constructorimpl(Boolean.valueOf(result)));
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
