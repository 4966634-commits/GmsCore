package com.heytap.sports.cast.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.heytap.sports.cast.manager.SportCastScreenPowerObserver$screenReceiver$1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/heytap/sports/cast/manager/SportCastScreenPowerObserver$screenReceiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastScreenPowerObserver$screenReceiver$1 extends BroadcastReceiver {
    public final /* synthetic */ SportCastScreenPowerObserver a;

    public SportCastScreenPowerObserver$screenReceiver$1(SportCastScreenPowerObserver sportCastScreenPowerObserver) {
        this.a = sportCastScreenPowerObserver;
    }

    public static final Unit b(SportCastScreenPowerObserver sportCastScreenPowerObserver, String str) {
        sportCastScreenPowerObserver.onScreenBroadcast.invoke(str);
        return Unit.INSTANCE;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        final String action = intent.getAction();
        if (action == null) {
            return;
        }
        int iHashCode = action.hashCode();
        if (iHashCode != -2128145023) {
            if (iHashCode != -1454123155) {
                this.a.i(SportCastScreenPowerState.ON, action);
            } else {
                this.a.i(SportCastScreenPowerState.ON, action);
            }
        } else if (action.equals("android.intent.action.SCREEN_OFF")) {
            this.a.i(SportCastScreenPowerState.OFF, "screen_off");
        }
        Function1 function1 = this.a.dispatch;
        final SportCastScreenPowerObserver sportCastScreenPowerObserver = this.a;
        function1.invoke(new Function0() { // from class: com.oplus.aiunit.vision.w2k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SportCastScreenPowerObserver$screenReceiver$1.b(sportCastScreenPowerObserver, action);
            }
        });
    }
}
