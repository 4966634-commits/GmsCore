package com.heytap.sports.cast.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.sports.cast.watch.lifecycle.SportSwitchManager;
import com.oplus.aiunit.vision.e0k;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.t2k;
import com.oplus.aiunit.vision.x8k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ7\u0010\u0014\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J9\u0010\u0018\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/heytap/sports/cast/manager/SportCastControlReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "", "isFloatSwitch", "", Constants.EXTRA_INTENT_ACTION, "", "sessionId", "sessionBound", "Landroid/os/Bundle;", "extras", "c", "(ZLjava/lang/String;JZLandroid/os/Bundle;)V", "outcome", "detail", "b", "(ZLjava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportCastControlReceiver extends BroadcastReceiver {
    public static final int b = 8;

    public final void b(boolean isFloatSwitch, String action, long sessionId, String outcome, String detail) {
        String str;
        if (isFloatSwitch) {
            if (detail.length() == 0) {
                str = "";
            } else {
                str = " " + detail;
            }
            String str2 = "action=" + action + " outcome=" + outcome + " sessionId=" + sessionId + str;
            if (StringsKt.startsWith$default(outcome, "drop", false, 2, (Object) null) || Intrinsics.areEqual(outcome, "recover_timeout")) {
                x8k.a.d("receiver", str2);
            } else {
                x8k.a.c("receiver", str2);
            }
        }
    }

    public final void c(boolean isFloatSwitch, String action, long sessionId, boolean sessionBound, Bundle extras) {
        BroadcastReceiver.PendingResult pendingResultGoAsync = goAsync();
        new SportSwitchManager().r();
        t2k t2kVar = new t2k(null, 1, null);
        BuildersKt__Builders_commonKt.launch$default(t2kVar, null, null, new SportCastControlReceiver$recoverOwnerThenDispatch$1(action, this, isFloatSwitch, sessionId, pendingResultGoAsync, t2kVar, sessionBound, extras, null), 3, null);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@Nullable Context context, @Nullable Intent intent) {
        String action;
        String str;
        SportCastControlReceiver sportCastControlReceiver;
        String str2;
        String str3;
        if (context == null || intent == null || (action = intent.getAction()) == null) {
            return;
        }
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = Bundle.EMPTY;
        }
        Bundle bundle = extras;
        boolean zAreEqual = Intrinsics.areEqual(action, "com.heytap.sports.ACTION_SWITCH_TO_FLOAT");
        boolean zA = e0k.a(action);
        long longExtra = intent.getLongExtra("extra_session_id", 0L);
        String str4 = "sessionBound=" + zA;
        if (!zA || CastSessionToken.INSTANCE.b(longExtra)) {
            SportNotifyManager sportNotifyManagerB = SportSwitchManager.b.a.b();
            if (sportNotifyManagerB != null) {
                if (zA) {
                    Intrinsics.checkNotNull(bundle);
                    sportNotifyManagerB.y2(longExtra, action, bundle);
                } else {
                    Intrinsics.checkNotNull(bundle);
                    sportNotifyManagerB.o2(action, bundle);
                }
                sportCastControlReceiver = this;
                str2 = "forward_manager";
                str3 = str4;
                sportCastControlReceiver.b(zAreEqual, action, longExtra, str2, str3);
            }
            if (zA) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                if (!new r(applicationContext).g(longExtra)) {
                    f2b.v("SportCastControlReceiver", "drop cold control with stale persisted sessionId=" + longExtra + ": " + action);
                    str = "drop_stale_persisted";
                }
            }
            f2b.o("SportCastControlReceiver", "recover transport owner for control: " + action);
            Intrinsics.checkNotNull(bundle);
            c(zAreEqual, action, longExtra, zA, bundle);
            return;
        }
        f2b.v("SportCastControlReceiver", "drop session-bound control with invalid sessionId=" + longExtra + ": " + action);
        str = "drop_invalid";
        str2 = str;
        str3 = "";
        sportCastControlReceiver = this;
        sportCastControlReceiver.b(zAreEqual, action, longExtra, str2, str3);
    }
}
