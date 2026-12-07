package com.heytap.health.watch.calendar.ui;

import com.coui.appcompat.button.COUIButton;
import com.heytap.health.watch.calendar.R$string;
import com.heytap.health.watch.calendar.aidl.ICalendarSyncListener;
import com.heytap.health.watch.calendar.ui.CalendarManagementActivity$mListener$2$1;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/heytap/health/watch/calendar/ui/CalendarManagementActivity$mListener$2$1", "Lcom/heytap/health/watch/calendar/aidl/ICalendarSyncListener$Stub;", "onSyncing", "", "onSyncSuccess", "onSyncFail", "errorCode", "", "calendar_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class CalendarManagementActivity$mListener$2$1 extends ICalendarSyncListener.Stub {
    final /* synthetic */ CalendarManagementActivity this$0;

    public CalendarManagementActivity$mListener$2$1(CalendarManagementActivity calendarManagementActivity) {
        this.this$0 = calendarManagementActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSyncFail$lambda$2(CalendarManagementActivity calendarManagementActivity, int i) {
        COUIButton cOUIButton = calendarManagementActivity.mBtSync;
        COUIButton cOUIButton2 = null;
        if (cOUIButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBtSync");
            cOUIButton = null;
        }
        cOUIButton.setEnabled(true);
        COUIButton cOUIButton3 = calendarManagementActivity.mBtSync;
        if (cOUIButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBtSync");
        } else {
            cOUIButton2 = cOUIButton3;
        }
        cOUIButton2.setText(calendarManagementActivity.getString(R$string.calendar_management_sync));
        iin.d(calendarManagementActivity.getString(i == 3 ? R$string.calendar_management_sync_fail_watch_no_permission : R$string.calendar_management_sync_fail));
        calendarManagementActivity.mNeedShowToast = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSyncSuccess$lambda$1(CalendarManagementActivity calendarManagementActivity) {
        COUIButton cOUIButton = calendarManagementActivity.mBtSync;
        if (cOUIButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBtSync");
            cOUIButton = null;
        }
        cOUIButton.postDelayed(calendarManagementActivity.mSyncSuccessRunnable, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSyncing$lambda$0(CalendarManagementActivity calendarManagementActivity) {
        COUIButton cOUIButton = calendarManagementActivity.mBtSync;
        COUIButton cOUIButton2 = null;
        if (cOUIButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBtSync");
            cOUIButton = null;
        }
        cOUIButton.setEnabled(false);
        COUIButton cOUIButton3 = calendarManagementActivity.mBtSync;
        if (cOUIButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBtSync");
        } else {
            cOUIButton2 = cOUIButton3;
        }
        cOUIButton2.setText(calendarManagementActivity.getString(R$string.calendar_management_syncing));
    }

    @Override // com.heytap.health.watch.calendar.aidl.ICalendarSyncListener
    public void onSyncFail(final int errorCode) {
        f2b.g("CalHealth.CMA", "onSyncFail errorCode " + errorCode);
        final CalendarManagementActivity calendarManagementActivity = this.this$0;
        calendarManagementActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.hm2
            @Override // java.lang.Runnable
            public final void run() {
                CalendarManagementActivity$mListener$2$1.onSyncFail$lambda$2(calendarManagementActivity, errorCode);
            }
        });
    }

    @Override // com.heytap.health.watch.calendar.aidl.ICalendarSyncListener
    public void onSyncSuccess() {
        f2b.o("CalHealth.CMA", "onSyncSuccess");
        final CalendarManagementActivity calendarManagementActivity = this.this$0;
        calendarManagementActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.im2
            @Override // java.lang.Runnable
            public final void run() {
                CalendarManagementActivity$mListener$2$1.onSyncSuccess$lambda$1(calendarManagementActivity);
            }
        });
    }

    @Override // com.heytap.health.watch.calendar.aidl.ICalendarSyncListener
    public void onSyncing() {
        f2b.o("CalHealth.CMA", "onSyncing");
        final CalendarManagementActivity calendarManagementActivity = this.this$0;
        calendarManagementActivity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.gm2
            @Override // java.lang.Runnable
            public final void run() {
                CalendarManagementActivity$mListener$2$1.onSyncing$lambda$0(calendarManagementActivity);
            }
        });
    }
}
