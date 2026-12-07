package com.oplus.aiunit.vision;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.sports.cast.manager.SportCastControlReceiver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a)\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a9\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0018\u0010\u0017\u001a\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"", "canDrawOverlays", "hasCourseReturnIntent", CmcdData.STREAM_TYPE_LIVE, "(ZZ)Z", "isKeyguardLocked", "k", "(ZZZ)Z", "Landroid/content/Context;", "context", "Landroid/app/PendingIntent;", "courseReturnPendingIntent", "", "entryMode", "recordId", "g", "(Landroid/content/Context;Landroid/app/PendingIntent;Ljava/lang/String;Ljava/lang/String;)Landroid/app/PendingIntent;", Constants.EXTRA_INTENT_ACTION, "", "sessionId", "j", "(Landroid/content/Context;Ljava/lang/String;J)Landroid/app/PendingIntent;", "e", "(Landroid/content/Context;J)Landroid/app/PendingIntent;", "d", "Landroid/net/Uri;", "n", "(J)Landroid/net/Uri;", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportNotificationHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportNotificationHelper.kt\ncom/heytap/sports/cast/notification/SportNotificationHelperKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,940:1\n1#2:941\n*E\n"})
/* loaded from: classes7.dex */
public final class pfk {
    @NotNull
    public static final PendingIntent d(@NotNull Context context, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        return j(context, "com.heytap.sports.ACTION_SWITCH_TO_FLOAT", j);
    }

    @NotNull
    public static final PendingIntent e(@NotNull Context context, final long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        PendingIntent activity = PendingIntent.getActivity(context, 551513, xik.b(context, new Function1() { // from class: com.oplus.aiunit.vision.mfk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return pfk.f(j, (Intent) obj);
            }
        }), 201326592);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        return activity;
    }

    public static final Unit f(long j, Intent createSportRealTimeLaunchIntent) {
        Intrinsics.checkNotNullParameter(createSportRealTimeLaunchIntent, "$this$createSportRealTimeLaunchIntent");
        createSportRealTimeLaunchIntent.setData(n(j));
        createSportRealTimeLaunchIntent.putExtra("extra_source", "notification");
        createSportRealTimeLaunchIntent.putExtra("extra_switch_to_float", true);
        createSportRealTimeLaunchIntent.putExtra("extra_session_id", j);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final PendingIntent g(@NotNull Context context, @Nullable PendingIntent pendingIntent, @Nullable final String str, @Nullable final String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (y84.a.a(pendingIntent != null, str, str2)) {
            Intrinsics.checkNotNull(pendingIntent);
            return pendingIntent;
        }
        if (str == null && str2 == null) {
            PendingIntent activity = PendingIntent.getActivity(context, 551512, xik.b(context, new Function1() { // from class: com.oplus.aiunit.vision.nfk
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return pfk.h((Intent) obj);
                }
            }), 201326592);
            Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
            return activity;
        }
        PendingIntent activity2 = PendingIntent.getActivity(context, Intrinsics.areEqual(str, "end_waiting") ? 551504 : Intrinsics.areEqual(str, "end_record_ready") ? 551505 : 551499, xik.b(context, new Function1() { // from class: com.oplus.aiunit.vision.ofk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return pfk.i(str, str2, (Intent) obj);
            }
        }), 201326592, ActivityOptions.makeBasic().toBundle());
        Intrinsics.checkNotNullExpressionValue(activity2, "getActivity(...)");
        return activity2;
    }

    public static final Unit h(Intent createSportRealTimeLaunchIntent) {
        Intrinsics.checkNotNullParameter(createSportRealTimeLaunchIntent, "$this$createSportRealTimeLaunchIntent");
        createSportRealTimeLaunchIntent.putExtra("extra_source", "notification");
        return Unit.INSTANCE;
    }

    public static final Unit i(String str, String str2, Intent createSportRealTimeLaunchIntent) {
        Intrinsics.checkNotNullParameter(createSportRealTimeLaunchIntent, "$this$createSportRealTimeLaunchIntent");
        createSportRealTimeLaunchIntent.putExtra("extra_source", "notification");
        if (str != null) {
            createSportRealTimeLaunchIntent.putExtra("extra_entry_mode", str);
        }
        if (str2 != null) {
            createSportRealTimeLaunchIntent.putExtra("extra_record_id", str2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    @NotNull
    public static final PendingIntent j(@NotNull Context context, @NotNull String action, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        Uri uriN = n(j);
        switch (action.hashCode()) {
            case -2108614506:
                if (action.equals("com.heytap.sports.ACTION_STOP")) {
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, 551502, new Intent(context, (Class<?>) SportCastControlReceiver.class).setAction(action).setData(uriN).putExtra("extra_session_id", j), 201326592);
                    Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
                    return broadcast;
                }
                break;
            case -1461325041:
                if (action.equals("com.heytap.sports.ACTION_SWITCH_TO_FLOAT")) {
                    PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 551513, new Intent(context, (Class<?>) SportCastControlReceiver.class).setAction(action).setData(uriN).putExtra("extra_source", "notification").putExtra("extra_session_id", j), 201326592);
                    Intrinsics.checkNotNullExpressionValue(broadcast2, "getBroadcast(...)");
                    return broadcast2;
                }
                break;
            case 1085043145:
                if (action.equals("com.heytap.sports.ACTION_NOTIFICATION_DISMISSED")) {
                    PendingIntent broadcast3 = PendingIntent.getBroadcast(context, 551503, new Intent(context, (Class<?>) SportCastControlReceiver.class).setAction(action).setData(uriN).putExtra("extra_session_id", j), 201326592);
                    Intrinsics.checkNotNullExpressionValue(broadcast3, "getBroadcast(...)");
                    return broadcast3;
                }
                break;
            case 1867232074:
                if (action.equals("com.heytap.sports.ACTION_PAUSE_RESUME")) {
                    PendingIntent broadcast4 = PendingIntent.getBroadcast(context, 551507, new Intent(context, (Class<?>) SportCastControlReceiver.class).setData(uriN).setAction("com.heytap.sports.ACTION_PAUSE_RESUME").putExtra("extra_source", "notification").putExtra("extra_session_id", j), 201326592);
                    Intrinsics.checkNotNullExpressionValue(broadcast4, "getBroadcast(...)");
                    return broadcast4;
                }
                break;
        }
        throw new IllegalArgumentException("Unknown session-bound action: " + action);
    }

    public static final boolean k(boolean z, boolean z2, boolean z3) {
        if (z3) {
            return true;
        }
        return !z && m(z2, false, 2, null);
    }

    public static final boolean l(boolean z, boolean z2) {
        return z || z2;
    }

    public static /* synthetic */ boolean m(boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        return l(z, z2);
    }

    public static final Uri n(long j) {
        if (0 <= j && j < 4294967296L) {
            Uri uriBuild = new Uri.Builder().scheme("sport-cast").authority("session-control").appendPath(String.valueOf(j)).build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            return uriBuild;
        }
        throw new IllegalArgumentException(("sessionId must be an unsigned uint32: " + j).toString());
    }
}
