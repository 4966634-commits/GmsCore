package com.heytap.sports.cast.watch.ipc;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.sport.services.CourseProjectionSurfaceMode;
import com.heytap.sports.cast.manager.SportNotifyManager;
import com.heytap.sports.cast.watch.course.CourseProjectionTransportEndAction;
import com.heytap.sports.cast.watch.course.CourseProjectionTransportStopAction;
import com.heytap.sports.cast.watch.course.b;
import com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl;
import com.heytap.sports.cast.watch.ipc.SportCastTransportApiProvider$binder$1;
import com.heytap.sports.cast.watch.lifecycle.SportSwitchManager;
import com.oplus.aiunit.vision.whe;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000M\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016Jh\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0016J \u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\nH\u0016J\u0010\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0003H\u0016J\u001a\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u001eH\u0016J\u001a\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u001eH\u0016J\u001a\u0010 \u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u001eH\u0016J0\u0010!\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020\n2\u0006\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\nH\u0016J\u0010\u0010&\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0005H\u0016J\u001a\u0010'\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u001eH\u0016J\u001a\u0010(\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010)\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0005H\u0016J\u0010\u0010*\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0005H\u0016J\b\u0010+\u001a\u00020\u0003H\u0016J\u0010\u0010,\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010-\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010.\u001a\u00020\u0007H\u0016J\u0010\u0010/\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0003H\u0016J\u0018\u00100\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u00101\u001a\u00020\nH\u0016J\u0010\u00102\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u001a\u00103\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u00104\u001a\u00020\nH\u0016J\u0012\u00105\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u00106\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u000107H\u0016J\u0012\u00108\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u000107H\u0016¨\u00069"}, d2 = {"com/heytap/sports/cast/watch/ipc/SportCastTransportApiProvider$binder$1", "Lcom/heytap/sports/cast/watch/ipc/ISportCastTransportAidl$Stub;", "isSportCastSupported", "", "expectedDeviceId", "", "startReverse", "", "requestToken", "endpoint", "", "sportMode", "goalType", "goalValue", "courseId", "sportDurationSeconds", "isCourseFatBurn", "courseReturnIntent", "Landroid/app/PendingIntent;", "callback", "Lcom/heytap/sports/cast/watch/ipc/ISportCastReverseCallback;", "cancelReverse", "reportPhoneSportStatus", "sessionId", "", "mcuState", "reportMainAppForeground", DownloadService.KEY_FOREGROUND, "showCourseFloatWindow", zzfjs.zzad, "Lcom/heytap/sports/cast/watch/ipc/ISportCastOperationCallback;", "showCourseNotification", "showCourseNotificationOnly", "setCourseVideoDragBounds", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "clearCourseVideoDragBounds", "stopCourseProjection", "finishCourseProjection", "pauseCourseProjectionFromVideo", "resumeCourseProjectionFromVideo", "isCourseProjectionPaused", "confirmCourseProjectionEndContinue", "confirmCourseProjectionEndWithoutSave", "dismissCourseProjectionInvalidResult", "setCoursePageForeground", "reportForegroundConsentResult", Constants.EXTRA_INTENT_ACTION, "reportForegroundConsentDialogUnavailable", "setCourseProjectionSurfaceMode", "surfaceMode", "upgradeCourseProjectionSurfaceToFloat", "registerCourseWatchOverlayCallback", "Lcom/heytap/sports/cast/watch/ipc/ICourseWatchOverlayCallback;", "unregisterCourseWatchOverlayCallback", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastTransportApiProvider$binder$1 extends ISportCastTransportAidl.Stub {
    final /* synthetic */ SportCastTransportApiProvider this$0;

    public SportCastTransportApiProvider$binder$1(SportCastTransportApiProvider sportCastTransportApiProvider) {
        this.this$0 = sportCastTransportApiProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit cancelReverse$lambda$1(SportCastTransportApiProvider sportCastTransportApiProvider, String str) {
        sportCastTransportApiProvider.y(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit clearCourseVideoDragBounds$lambda$8(SportCastTransportApiProvider sportCastTransportApiProvider, String str) {
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        if (sportCastTransportApiProvider.Y(str) && sportNotifyManagerB != null) {
            sportNotifyManagerB.t1();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit confirmCourseProjectionEndContinue$lambda$15(long j) {
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        if (sportNotifyManagerB != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("extra_session_id", j);
            Unit unit = Unit.INSTANCE;
            sportNotifyManagerB.o2("com.heytap.sports.ACTION_CANCEL_END_CONFIRMATION", bundle);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit confirmCourseProjectionEndWithoutSave$lambda$17(long j) {
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        if (sportNotifyManagerB != null) {
            Bundle bundle = new Bundle();
            bundle.putLong("extra_session_id", j);
            Unit unit = Unit.INSTANCE;
            sportNotifyManagerB.o2("com.heytap.sports.ACTION_END_WITHOUT_SAVE", bundle);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit dismissCourseProjectionInvalidResult$lambda$18() {
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        if (sportNotifyManagerB != null) {
            SportNotifyManager.p2(sportNotifyManagerB, "com.heytap.sports.ACTION_SPORT_RES_INVALID", null, 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit finishCourseProjection$lambda$11(final SportCastTransportApiProvider sportCastTransportApiProvider, final String str, final ISportCastOperationCallback iSportCastOperationCallback) {
        final SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        if (com.heytap.sports.cast.watch.course.a.a.a(sportCastTransportApiProvider.courseSessions.f(str), sportNotifyManagerB != null) == CourseProjectionTransportEndAction.END_WATCH_SPORT) {
            if (sportNotifyManagerB != null) {
                sportNotifyManagerB.e2(new Function1() { // from class: com.oplus.aiunit.vision.a4k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SportCastTransportApiProvider$binder$1.finishCourseProjection$lambda$11$lambda$10(sportNotifyManagerB, sportCastTransportApiProvider, str, iSportCastOperationCallback, ((Boolean) obj).booleanValue());
                    }
                });
            }
            return Unit.INSTANCE;
        }
        if (sportNotifyManagerB != null) {
            sportNotifyManagerB.r1();
        }
        sportCastTransportApiProvider.courseSessions.a(str);
        sportCastTransportApiProvider.z(iSportCastOperationCallback, str, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit finishCourseProjection$lambda$11$lambda$10(SportNotifyManager sportNotifyManager, SportCastTransportApiProvider sportCastTransportApiProvider, String str, ISportCastOperationCallback iSportCastOperationCallback, boolean z) {
        if (!z) {
            sportNotifyManager.r1();
        }
        sportCastTransportApiProvider.courseSessions.a(str);
        sportCastTransportApiProvider.z(iSportCastOperationCallback, str, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit pauseCourseProjectionFromVideo$lambda$12(SportCastTransportApiProvider sportCastTransportApiProvider, String str) {
        if (!sportCastTransportApiProvider.Y(str)) {
            return Unit.INSTANCE;
        }
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        if (sportNotifyManagerB != null) {
            sportNotifyManagerB.a4();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit registerCourseWatchOverlayCallback$lambda$24(SportCastTransportApiProvider sportCastTransportApiProvider, ICourseWatchOverlayCallback iCourseWatchOverlayCallback) {
        sportCastTransportApiProvider.overlayCallbacks.register(iCourseWatchOverlayCallback);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reportForegroundConsentDialogUnavailable$lambda$21(long j) {
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        if (sportNotifyManagerB != null) {
            sportNotifyManagerB.f3(j);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reportForegroundConsentResult$lambda$20(long j, int i) {
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        if (sportNotifyManagerB != null) {
            sportNotifyManagerB.h3(j, i);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reportMainAppForeground$lambda$3(SportCastTransportApiProvider sportCastTransportApiProvider, boolean z) {
        sportCastTransportApiProvider.mainAppForegroundReporter.invoke(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reportPhoneSportStatus$lambda$2(SportCastTransportApiProvider sportCastTransportApiProvider, long j, int i, int i2) {
        sportCastTransportApiProvider.K(j, i, i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit resumeCourseProjectionFromVideo$lambda$13(SportCastTransportApiProvider sportCastTransportApiProvider, String str) {
        if (!sportCastTransportApiProvider.Y(str)) {
            return Unit.INSTANCE;
        }
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        if (sportNotifyManagerB != null) {
            sportNotifyManagerB.b4();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setCoursePageForeground$lambda$19(boolean z) {
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        if (sportNotifyManagerB != null) {
            sportNotifyManagerB.l4(z);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setCourseProjectionSurfaceMode$lambda$22(String str, int i, SportCastTransportApiProvider sportCastTransportApiProvider) {
        if (str == null) {
            return Unit.INSTANCE;
        }
        CourseProjectionSurfaceMode courseProjectionSurfaceMode = i == 1 ? CourseProjectionSurfaceMode.INLINE : CourseProjectionSurfaceMode.FLOAT;
        sportCastTransportApiProvider.courseSessions.d(str, courseProjectionSurfaceMode);
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        if (sportNotifyManagerB != null) {
            sportNotifyManagerB.r4(courseProjectionSurfaceMode);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setCourseVideoDragBounds$lambda$7(SportCastTransportApiProvider sportCastTransportApiProvider, String str, int i, int i2, int i3, int i4) {
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        if (sportCastTransportApiProvider.Y(str) && sportNotifyManagerB != null) {
            sportNotifyManagerB.t4(i, i2, i3, i4);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showCourseFloatWindow$lambda$4(SportCastTransportApiProvider sportCastTransportApiProvider, String str, ISportCastOperationCallback iSportCastOperationCallback) {
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        boolean z = sportCastTransportApiProvider.Y(str) && sportNotifyManagerB != null;
        if (z) {
            Intrinsics.checkNotNull(sportNotifyManagerB);
            sportNotifyManagerB.j4(true);
            sportNotifyManagerB.D4();
        }
        sportCastTransportApiProvider.z(iSportCastOperationCallback, str, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showCourseNotification$lambda$5(SportCastTransportApiProvider sportCastTransportApiProvider, String str, ISportCastOperationCallback iSportCastOperationCallback) {
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        boolean z = sportCastTransportApiProvider.Y(str) && sportNotifyManagerB != null;
        if (z) {
            Intrinsics.checkNotNull(sportNotifyManagerB);
            sportNotifyManagerB.j4(false);
            sportNotifyManagerB.t1();
            sportNotifyManagerB.D4();
        }
        sportCastTransportApiProvider.z(iSportCastOperationCallback, str, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showCourseNotificationOnly$lambda$6(SportCastTransportApiProvider sportCastTransportApiProvider, String str, ISportCastOperationCallback iSportCastOperationCallback) {
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        boolean z = sportCastTransportApiProvider.Y(str) && sportNotifyManagerB != null;
        if (z) {
            Intrinsics.checkNotNull(sportNotifyManagerB);
            sportNotifyManagerB.j4(false);
            sportNotifyManagerB.t1();
            sportNotifyManagerB.F4();
        }
        sportCastTransportApiProvider.z(iSportCastOperationCallback, str, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startReverse$lambda$0(SportCastTransportApiProvider sportCastTransportApiProvider, String str, String str2, int i, int i2, int i3, int i4, String str3, int i5, boolean z, PendingIntent pendingIntent, ISportCastReverseCallback iSportCastReverseCallback) {
        sportCastTransportApiProvider.R(str, str2, i, i2, i3, i4, str3, i5, z, pendingIntent, iSportCastReverseCallback);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit stopCourseProjection$lambda$9(SportCastTransportApiProvider sportCastTransportApiProvider, String str, ISportCastOperationCallback iSportCastOperationCallback) {
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        CourseProjectionTransportStopAction courseProjectionTransportStopActionA = b.a.a(sportCastTransportApiProvider.courseSessions.f(str), sportNotifyManagerB != null);
        if (sportNotifyManagerB != null) {
            sportNotifyManagerB.r1();
        }
        boolean z = courseProjectionTransportStopActionA == CourseProjectionTransportStopAction.STOP_LOCAL_DISPLAY;
        if (z && sportNotifyManagerB != null) {
            SportNotifyManager.p2(sportNotifyManagerB, "com.heytap.sports.ACTION_STOP_LOCAL_DISPLAY", null, 2, null);
        }
        sportCastTransportApiProvider.courseSessions.a(str);
        sportCastTransportApiProvider.z(iSportCastOperationCallback, str, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit unregisterCourseWatchOverlayCallback$lambda$25(SportCastTransportApiProvider sportCastTransportApiProvider, ICourseWatchOverlayCallback iCourseWatchOverlayCallback) {
        sportCastTransportApiProvider.overlayCallbacks.unregister(iCourseWatchOverlayCallback);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit upgradeCourseProjectionSurfaceToFloat$lambda$23(String str, SportCastTransportApiProvider sportCastTransportApiProvider) {
        if (str == null) {
            return Unit.INSTANCE;
        }
        sportCastTransportApiProvider.courseSessions.h(str);
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        if (sportNotifyManagerB != null) {
            sportNotifyManagerB.r4(CourseProjectionSurfaceMode.FLOAT);
        }
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void cancelReverse(final String requestToken) {
        Intrinsics.checkNotNullParameter(requestToken, "requestToken");
        final SportCastTransportApiProvider sportCastTransportApiProvider = this.this$0;
        sportCastTransportApiProvider.N(new Function0() { // from class: com.oplus.aiunit.vision.p4k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider$binder$1.cancelReverse$lambda$1(sportCastTransportApiProvider, requestToken);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void clearCourseVideoDragBounds(final String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        final SportCastTransportApiProvider sportCastTransportApiProvider = this.this$0;
        sportCastTransportApiProvider.N(new Function0() { // from class: com.oplus.aiunit.vision.t4k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider$binder$1.clearCourseVideoDragBounds$lambda$8(sportCastTransportApiProvider, token);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void confirmCourseProjectionEndContinue(final long sessionId) {
        this.this$0.N(new Function0() { // from class: com.oplus.aiunit.vision.e4k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider$binder$1.confirmCourseProjectionEndContinue$lambda$15(sessionId);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void confirmCourseProjectionEndWithoutSave(final long sessionId) {
        this.this$0.N(new Function0() { // from class: com.oplus.aiunit.vision.k4k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider$binder$1.confirmCourseProjectionEndWithoutSave$lambda$17(sessionId);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void dismissCourseProjectionInvalidResult() {
        this.this$0.N(new Function0() { // from class: com.oplus.aiunit.vision.o4k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider$binder$1.dismissCourseProjectionInvalidResult$lambda$18();
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void finishCourseProjection(final String token, final ISportCastOperationCallback callback) {
        Intrinsics.checkNotNullParameter(token, "token");
        final SportCastTransportApiProvider sportCastTransportApiProvider = this.this$0;
        sportCastTransportApiProvider.N(new Function0() { // from class: com.oplus.aiunit.vision.b4k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider$binder$1.finishCourseProjection$lambda$11(sportCastTransportApiProvider, token, callback);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public boolean isCourseProjectionPaused() {
        SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
        return sportNotifyManagerB != null && sportNotifyManagerB.H2();
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public boolean isSportCastSupported(String expectedDeviceId) {
        return ((Boolean) this.this$0.sportCastSupportedProvider.invoke(expectedDeviceId)).booleanValue();
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void pauseCourseProjectionFromVideo(final String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        final SportCastTransportApiProvider sportCastTransportApiProvider = this.this$0;
        sportCastTransportApiProvider.N(new Function0() { // from class: com.oplus.aiunit.vision.n4k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider$binder$1.pauseCourseProjectionFromVideo$lambda$12(sportCastTransportApiProvider, token);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void registerCourseWatchOverlayCallback(final ICourseWatchOverlayCallback callback) {
        if (callback == null) {
            return;
        }
        final SportCastTransportApiProvider sportCastTransportApiProvider = this.this$0;
        sportCastTransportApiProvider.N(new Function0() { // from class: com.oplus.aiunit.vision.y3k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider$binder$1.registerCourseWatchOverlayCallback$lambda$24(sportCastTransportApiProvider, callback);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void reportForegroundConsentDialogUnavailable(final long sessionId) {
        this.this$0.N(new Function0() { // from class: com.oplus.aiunit.vision.f4k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider$binder$1.reportForegroundConsentDialogUnavailable$lambda$21(sessionId);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void reportForegroundConsentResult(final long sessionId, final int action) {
        this.this$0.N(new Function0() { // from class: com.oplus.aiunit.vision.r4k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider$binder$1.reportForegroundConsentResult$lambda$20(sessionId, action);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void reportMainAppForeground(final boolean foreground) {
        final SportCastTransportApiProvider sportCastTransportApiProvider = this.this$0;
        sportCastTransportApiProvider.N(new Function0() { // from class: com.oplus.aiunit.vision.i4k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider$binder$1.reportMainAppForeground$lambda$3(sportCastTransportApiProvider, foreground);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void reportPhoneSportStatus(final long sessionId, final int sportMode, final int mcuState) {
        if (whe.a.a(sessionId)) {
            final SportCastTransportApiProvider sportCastTransportApiProvider = this.this$0;
            sportCastTransportApiProvider.N(new Function0() { // from class: com.oplus.aiunit.vision.w3k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SportCastTransportApiProvider$binder$1.reportPhoneSportStatus$lambda$2(sportCastTransportApiProvider, sessionId, sportMode, mcuState);
                }
            });
            return;
        }
        this.this$0.phoneSportStatusLog.invoke(Boolean.TRUE, "reportPhoneSportStatus ignored: invalid sessionId=" + sessionId);
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void resumeCourseProjectionFromVideo(final String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        final SportCastTransportApiProvider sportCastTransportApiProvider = this.this$0;
        sportCastTransportApiProvider.N(new Function0() { // from class: com.oplus.aiunit.vision.g4k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider$binder$1.resumeCourseProjectionFromVideo$lambda$13(sportCastTransportApiProvider, token);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void setCoursePageForeground(final boolean foreground) {
        this.this$0.N(new Function0() { // from class: com.oplus.aiunit.vision.c4k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider$binder$1.setCoursePageForeground$lambda$19(foreground);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void setCourseProjectionSurfaceMode(final String requestToken, final int surfaceMode) {
        final SportCastTransportApiProvider sportCastTransportApiProvider = this.this$0;
        sportCastTransportApiProvider.N(new Function0() { // from class: com.oplus.aiunit.vision.h4k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider$binder$1.setCourseProjectionSurfaceMode$lambda$22(requestToken, surfaceMode, sportCastTransportApiProvider);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void setCourseVideoDragBounds(final String token, final int left, final int top, final int right, final int bottom) {
        Intrinsics.checkNotNullParameter(token, "token");
        final SportCastTransportApiProvider sportCastTransportApiProvider = this.this$0;
        sportCastTransportApiProvider.N(new Function0() { // from class: com.oplus.aiunit.vision.s4k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider$binder$1.setCourseVideoDragBounds$lambda$7(sportCastTransportApiProvider, token, left, top, right, bottom);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void showCourseFloatWindow(final String token, final ISportCastOperationCallback callback) {
        Intrinsics.checkNotNullParameter(token, "token");
        final SportCastTransportApiProvider sportCastTransportApiProvider = this.this$0;
        sportCastTransportApiProvider.N(new Function0() { // from class: com.oplus.aiunit.vision.x3k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider$binder$1.showCourseFloatWindow$lambda$4(sportCastTransportApiProvider, token, callback);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void showCourseNotification(final String token, final ISportCastOperationCallback callback) {
        Intrinsics.checkNotNullParameter(token, "token");
        final SportCastTransportApiProvider sportCastTransportApiProvider = this.this$0;
        sportCastTransportApiProvider.N(new Function0() { // from class: com.oplus.aiunit.vision.m4k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider$binder$1.showCourseNotification$lambda$5(sportCastTransportApiProvider, token, callback);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void showCourseNotificationOnly(final String token, final ISportCastOperationCallback callback) {
        Intrinsics.checkNotNullParameter(token, "token");
        final SportCastTransportApiProvider sportCastTransportApiProvider = this.this$0;
        sportCastTransportApiProvider.N(new Function0() { // from class: com.oplus.aiunit.vision.q4k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider$binder$1.showCourseNotificationOnly$lambda$6(sportCastTransportApiProvider, token, callback);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void startReverse(final String requestToken, final String expectedDeviceId, final int endpoint, final int sportMode, final int goalType, final int goalValue, final String courseId, final int sportDurationSeconds, final boolean isCourseFatBurn, final PendingIntent courseReturnIntent, final ISportCastReverseCallback callback) {
        Intrinsics.checkNotNullParameter(requestToken, "requestToken");
        final SportCastTransportApiProvider sportCastTransportApiProvider = this.this$0;
        sportCastTransportApiProvider.N(new Function0() { // from class: com.oplus.aiunit.vision.j4k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider$binder$1.startReverse$lambda$0(sportCastTransportApiProvider, requestToken, expectedDeviceId, endpoint, sportMode, goalType, goalValue, courseId, sportDurationSeconds, isCourseFatBurn, courseReturnIntent, callback);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void stopCourseProjection(final String token, final ISportCastOperationCallback callback) {
        Intrinsics.checkNotNullParameter(token, "token");
        final SportCastTransportApiProvider sportCastTransportApiProvider = this.this$0;
        sportCastTransportApiProvider.N(new Function0() { // from class: com.oplus.aiunit.vision.d4k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider$binder$1.stopCourseProjection$lambda$9(sportCastTransportApiProvider, token, callback);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void unregisterCourseWatchOverlayCallback(final ICourseWatchOverlayCallback callback) {
        if (callback == null) {
            return;
        }
        final SportCastTransportApiProvider sportCastTransportApiProvider = this.this$0;
        sportCastTransportApiProvider.N(new Function0() { // from class: com.oplus.aiunit.vision.l4k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider$binder$1.unregisterCourseWatchOverlayCallback$lambda$25(sportCastTransportApiProvider, callback);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastTransportAidl
    public void upgradeCourseProjectionSurfaceToFloat(final String requestToken) {
        final SportCastTransportApiProvider sportCastTransportApiProvider = this.this$0;
        sportCastTransportApiProvider.N(new Function0() { // from class: com.oplus.aiunit.vision.z3k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastTransportApiProvider$binder$1.upgradeCourseProjectionSurfaceToFloat$lambda$23(requestToken, sportCastTransportApiProvider);
            }
        });
    }
}
