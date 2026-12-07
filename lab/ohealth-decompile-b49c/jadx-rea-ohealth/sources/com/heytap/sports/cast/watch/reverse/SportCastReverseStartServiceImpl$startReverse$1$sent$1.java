package com.heytap.sports.cast.watch.reverse;

import android.content.Context;
import com.heytap.databaseengineservice.db.table.wristtemperature.DBWristTemperatureStat;
import com.heytap.sports.cast.watch.ipc.ISportCastReverseCallback;
import com.heytap.sports.cast.watch.reverse.SportCastReverseStartServiceImpl$startReverse$1$sent$1;
import com.oplus.aiunit.vision.l2k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u001a\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\n"}, d2 = {"com/heytap/sports/cast/watch/reverse/SportCastReverseStartServiceImpl$startReverse$1$sent$1", "Lcom/heytap/sports/cast/watch/ipc/ISportCastReverseCallback$Stub;", "onWaiting", "", "onStarted", "onFailed", "kind", "", DBWristTemperatureStat.ACTIONS, "", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastReverseStartServiceImpl$startReverse$1$sent$1 extends ISportCastReverseCallback.Stub {
    final /* synthetic */ l2k $callback;
    final /* synthetic */ Context $context;
    final /* synthetic */ SportCastReverseStartServiceImpl this$0;

    public SportCastReverseStartServiceImpl$startReverse$1$sent$1(SportCastReverseStartServiceImpl sportCastReverseStartServiceImpl, l2k l2kVar, Context context) {
        this.this$0 = sportCastReverseStartServiceImpl;
        this.$callback = l2kVar;
        this.$context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onFailed$lambda$2(l2k l2kVar, int i, int[] iArr) {
        if (l2kVar != null) {
            if (iArr == null) {
                iArr = new int[]{1};
            }
            l2kVar.onFailed(i, iArr);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onStarted$lambda$1(l2k l2kVar, SportCastReverseStartServiceImpl sportCastReverseStartServiceImpl, Context context) {
        if (l2kVar != null) {
            l2kVar.onStarted();
        }
        sportCastReverseStartServiceImpl.e4(context);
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
        SportCastReverseStartServiceImpl sportCastReverseStartServiceImpl = this.this$0;
        final l2k l2kVar = this.$callback;
        sportCastReverseStartServiceImpl.f4(new Function0() { // from class: com.oplus.aiunit.vision.o2k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastReverseStartServiceImpl$startReverse$1$sent$1.onFailed$lambda$2(l2kVar, kind, actions);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastReverseCallback
    public void onStarted() {
        final SportCastReverseStartServiceImpl sportCastReverseStartServiceImpl = this.this$0;
        final l2k l2kVar = this.$callback;
        final Context context = this.$context;
        sportCastReverseStartServiceImpl.f4(new Function0() { // from class: com.oplus.aiunit.vision.p2k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastReverseStartServiceImpl$startReverse$1$sent$1.onStarted$lambda$1(l2kVar, sportCastReverseStartServiceImpl, context);
            }
        });
    }

    @Override // com.heytap.sports.cast.watch.ipc.ISportCastReverseCallback
    public void onWaiting() {
        SportCastReverseStartServiceImpl sportCastReverseStartServiceImpl = this.this$0;
        final l2k l2kVar = this.$callback;
        sportCastReverseStartServiceImpl.f4(new Function0() { // from class: com.oplus.aiunit.vision.n2k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastReverseStartServiceImpl$startReverse$1$sent$1.onWaiting$lambda$0(l2kVar);
            }
        });
    }
}
