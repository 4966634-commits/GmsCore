package com.heytap.sports.cast.course;

import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import com.heytap.health.sport.services.CourseProjectionSurfaceMode;
import com.heytap.sports.cast.course.SportCastCourseProjectionServiceImpl$startCourseProjection$1$sent$1;
import com.heytap.sports.cast.watch.ipc.ISportCastReverseCallback;
import com.heytap.sports.cast.watch.ipc.a;
import com.oplus.aiunit.vision.l2k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J!\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/heytap/sports/cast/course/SportCastCourseProjectionServiceImpl$startCourseProjection$1$sent$1", "Lcom/heytap/sports/cast/watch/ipc/ISportCastReverseCallback$Stub;", "", "onWaiting", "()V", "onStarted", "", "kind", "", DBWristTemperatureStat.ACTIONS, "onFailed", "(I[I)V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastCourseProjectionServiceImpl$startCourseProjection$1$sent$1 extends ISportCastReverseCallback.Stub {
    final /* synthetic */ l2k $callback;
    final /* synthetic */ String $requestToken;
    final /* synthetic */ SportCastCourseProjectionServiceImpl this$0;

    public SportCastCourseProjectionServiceImpl$startCourseProjection$1$sent$1(SportCastCourseProjectionServiceImpl sportCastCourseProjectionServiceImpl, l2k l2kVar, String str) {
        this.this$0 = sportCastCourseProjectionServiceImpl;
        this.$callback = l2kVar;
        this.$requestToken = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onFailed$lambda$2(SportCastCourseProjectionServiceImpl sportCastCourseProjectionServiceImpl, String str, l2k l2kVar, int i, int[] iArr) {
        sportCastCourseProjectionServiceImpl.sessions.a(str);
        if (Intrinsics.areEqual(sportCastCourseProjectionServiceImpl.courseProjectionToken, str)) {
            sportCastCourseProjectionServiceImpl.courseProjectionToken = null;
        }
        if (l2kVar != null) {
            if (iArr == null) {
                iArr = new int[]{1};
            }
            l2kVar.onFailed(i, iArr);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onStarted$lambda$1(SportCastCourseProjectionServiceImpl sportCastCourseProjectionServiceImpl, String str, l2k l2kVar) {
        if (!sportCastCourseProjectionServiceImpl.sessions.e(str)) {
            return Unit.INSTANCE;
        }
        if (sportCastCourseProjectionServiceImpl.sessions.g(str) == CourseProjectionSurfaceMode.FLOAT) {
            a.B(a.a, str, null, 2, null);
        }
        sportCastCourseProjectionServiceImpl.k4();
        if (l2kVar != null) {
            l2kVar.onStarted();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onWaiting$lambda$0(l2k l2kVar) {
        if (l2kVar != null) {
            l2kVar.onWaiting();
        }
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastReverseCallback
    public void onFailed(final int kind, final int[] actions) {
        final SportCastCourseProjectionServiceImpl sportCastCourseProjectionServiceImpl = this.this$0;
        final String str = this.$requestToken;
        final l2k l2kVar = this.$callback;
        sportCastCourseProjectionServiceImpl.m4(new Function0() { // from class: com.oplus.aiunit.vision.i0k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastCourseProjectionServiceImpl$startCourseProjection$1$sent$1.onFailed$lambda$2(sportCastCourseProjectionServiceImpl, str, l2kVar, kind, actions);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastReverseCallback
    public void onStarted() {
        final SportCastCourseProjectionServiceImpl sportCastCourseProjectionServiceImpl = this.this$0;
        final String str = this.$requestToken;
        final l2k l2kVar = this.$callback;
        sportCastCourseProjectionServiceImpl.m4(new Function0() { // from class: com.oplus.aiunit.vision.k0k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastCourseProjectionServiceImpl$startCourseProjection$1$sent$1.onStarted$lambda$1(sportCastCourseProjectionServiceImpl, str, l2kVar);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastReverseCallback
    public void onWaiting() {
        SportCastCourseProjectionServiceImpl sportCastCourseProjectionServiceImpl = this.this$0;
        final l2k l2kVar = this.$callback;
        sportCastCourseProjectionServiceImpl.m4(new Function0() { // from class: com.oplus.aiunit.vision.j0k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastCourseProjectionServiceImpl$startCourseProjection$1$sent$1.onWaiting$lambda$0(l2kVar);
            }
        });
    }
}
