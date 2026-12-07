package com.heytap.sports.cast.course;

import com.heytap.sports.cast.course.SportCastCourseProjectionServiceImpl$operationCallback$1;
import com.heytap.sports.cast.watch.ipc.ISportCastOperationCallback;
import com.oplus.aiunit.vision.u1k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/heytap/sports/cast/course/SportCastCourseProjectionServiceImpl$operationCallback$1", "Lcom/heytap/sports/cast/watch/ipc/ISportCastOperationCallback$Stub;", "", "requestToken", "", "success", "", "reason", "", "onResult", "(Ljava/lang/String;ZI)V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastCourseProjectionServiceImpl$operationCallback$1 extends ISportCastOperationCallback.Stub {
    final /* synthetic */ u1k $callback;
    final /* synthetic */ String $token;
    final /* synthetic */ SportCastCourseProjectionServiceImpl this$0;

    public SportCastCourseProjectionServiceImpl$operationCallback$1(String str, SportCastCourseProjectionServiceImpl sportCastCourseProjectionServiceImpl, u1k u1kVar) {
        this.$token = str;
        this.this$0 = sportCastCourseProjectionServiceImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onResult$lambda$0(u1k u1kVar, boolean z, int i) {
        if (u1kVar != null) {
            u1kVar.a(z, i);
        }
        return Unit.INSTANCE;
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastOperationCallback
    public void onResult(String requestToken, final boolean success, final int reason) {
        if (Intrinsics.areEqual(requestToken, this.$token)) {
            final u1k u1kVar = null;
            this.this$0.m4(new Function0(u1kVar, success, reason) { // from class: com.oplus.aiunit.vision.h0k
                public final /* synthetic */ boolean i;
                public final /* synthetic */ int j;

                {
                    this.i = success;
                    this.j = reason;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SportCastCourseProjectionServiceImpl$operationCallback$1.onResult$lambda$0(null, this.i, this.j);
                }
            });
        }
    }
}
