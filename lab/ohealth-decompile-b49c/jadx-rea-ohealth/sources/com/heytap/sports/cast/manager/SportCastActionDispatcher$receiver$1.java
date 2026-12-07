package com.heytap.sports.cast.manager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/heytap/sports/cast/manager/SportCastActionDispatcher$receiver$1", "Landroid/content/BroadcastReceiver;", "onReceive", "", HttpHeaders.CTX, "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportCastActionDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportCastActionDispatcher.kt\ncom/heytap/sports/cast/manager/SportCastActionDispatcher$receiver$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,208:1\n1#2:209\n*E\n"})
/* loaded from: classes7.dex */
public final class SportCastActionDispatcher$receiver$1 extends BroadcastReceiver {
    public final /* synthetic */ SportCastActionDispatcher a;

    public SportCastActionDispatcher$receiver$1(SportCastActionDispatcher sportCastActionDispatcher) {
        this.a = sportCastActionDispatcher;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007e  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onReceive(Context ctx, Intent intent) {
        Long lValueOf;
        String action = intent != null ? intent.getAction() : null;
        String stringExtra = intent != null ? intent.getStringExtra("extra_source") : null;
        Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra("refresh_type", 0)) : null;
        String stringExtra2 = intent != null ? intent.getStringExtra("extra_end_calibration_type") : null;
        Integer numValueOf2 = (intent == null || !intent.hasExtra("extra_end_calibration_value")) ? null : Integer.valueOf(intent.getIntExtra("extra_end_calibration_value", 0));
        Long lValueOf2 = (intent == null || !intent.hasExtra("extra_realtime_action_token")) ? null : Long.valueOf(intent.getLongExtra("extra_realtime_action_token", 0L));
        String stringExtra3 = intent != null ? intent.getStringExtra("extra_ctrl_action") : null;
        if (intent == null || !intent.hasExtra("extra_session_id")) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(intent.getLongExtra("extra_session_id", 0L));
            if (lValueOf.longValue() == 0) {
            }
        }
        g gVarA = f.a(action, stringExtra, numValueOf, stringExtra2, numValueOf2, lValueOf2, stringExtra3, lValueOf, intent != null ? intent.getStringExtra("extra_record_id") : null);
        if (gVarA == null) {
            return;
        }
        this.a.callback.invoke(gVarA);
    }
}
