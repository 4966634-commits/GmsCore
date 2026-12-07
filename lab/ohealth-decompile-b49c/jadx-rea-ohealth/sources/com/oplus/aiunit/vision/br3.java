package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\bJ\u001d\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/br3;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;)Z", "", IDeviceEvent.FLAG_MAC, "c", "(Landroid/content/Context;Ljava/lang/String;)Z", "d", "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class br3 {

    @NotNull
    public static final br3 a = new br3();

    public final boolean a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!wrc.f(context)) {
            hnp.g("ConditionCheckUtil", "[oneKeyUpdate] --> loadResources failed, network not enable");
            iin.e(context.getString(com.heytap.health.watch.watchface.R$string.watch_face_store_no_network_tips));
            return false;
        }
        ip4 ip4Var = lo4.managerApi;
        pkp pkpVarA = tkp.a(ip4Var.getCurrentConnectId());
        int iF = pkpVarA.f();
        boolean zIsConnected = pkpVarA.isConnected();
        if (iF == 1 || !zIsConnected) {
            hnp.g("ConditionCheckUtil", "[oneKeyUpdate] --> watch is not connected or watch is not v2");
            iin.e(context.getString(pkpVarA.b2()));
            return false;
        }
        if (iF != 2) {
            return true;
        }
        hnp.g("ConditionCheckUtil", "[oneKeyUpdate] --> watch is not main module");
        bse.a.b(context, ip4Var.getCurrentConnectId());
        return false;
    }

    public final boolean b(@NotNull Context context, @NotNull String mac) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mac, "mac");
        return d(context) && c(context, mac);
    }

    public final boolean c(@NotNull Context context, @NotNull String mac) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mac, "mac");
        if (tkp.a(mac).f() != 1) {
            return true;
        }
        hnp.g("ConditionCheckUtil", "[onSetCurrent] --> watch is not connected or watch is not v2");
        iin.e(context.getString(com.heytap.health.watch.watchface.R$string.watch_face_store_no_connect_tips));
        return false;
    }

    public final boolean d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (wrc.e()) {
            return true;
        }
        hnp.g("ConditionCheckUtil", "[onSetCurrent] --> loadResources failed, network not enable");
        iin.e(context.getString(com.heytap.health.watch.watchface.R$string.watch_face_store_no_network_tips));
        return false;
    }
}
