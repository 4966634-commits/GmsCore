package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.heytap.sports.cast.realtime.SportRealTimeActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a2\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0019\b\u0002\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0002\b\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a)\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroid/content/Context;", "context", "Lkotlin/Function1;", "Landroid/content/Intent;", "", "Lkotlin/ExtensionFunctionType;", "configure", "b", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)Landroid/content/Intent;", "", "source", "", "requestCode", "Landroid/app/PendingIntent;", "c", "(Landroid/content/Context;Ljava/lang/String;I)Landroid/app/PendingIntent;", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class xik {
    @NotNull
    public static final Intent b(@NotNull Context context, @NotNull Function1<? super Intent, Unit> configure) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intent intent = new Intent(context, (Class<?>) SportRealTimeActivity.class);
        intent.setFlags(268435456);
        configure.invoke(intent);
        return intent;
    }

    @NotNull
    public static final PendingIntent c(@NotNull Context context, @NotNull final String source, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(source, "source");
        PendingIntent activity = PendingIntent.getActivity(context, i, b(context, new Function1() { // from class: com.oplus.aiunit.vision.wik
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return xik.e(source, (Intent) obj);
            }
        }), 201326592);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        return activity;
    }

    public static /* synthetic */ PendingIntent d(Context context, String str, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 551514;
        }
        return c(context, str, i);
    }

    public static final Unit e(String str, Intent createSportRealTimeLaunchIntent) {
        Intrinsics.checkNotNullParameter(createSportRealTimeLaunchIntent, "$this$createSportRealTimeLaunchIntent");
        createSportRealTimeLaunchIntent.putExtra("extra_source", str);
        return Unit.INSTANCE;
    }
}
