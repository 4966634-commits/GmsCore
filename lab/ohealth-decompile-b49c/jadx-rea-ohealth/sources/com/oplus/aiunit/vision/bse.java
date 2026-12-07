package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/bse;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", IDeviceEvent.FLAG_MAC, "", "b", "(Landroid/content/Context;Ljava/lang/String;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class bse {

    @NotNull
    public static final bse a = new bse();

    public static final hkb c(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.o7();
    }

    public final void b(@NotNull Context context, @Nullable String mac) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (TextUtils.isEmpty(mac)) {
            return;
        }
        if (Intrinsics.areEqual(ur5.d(mac).a(new Function1() { // from class: com.oplus.aiunit.vision.ase
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return bse.c((uv5) obj);
            }
        }), j3b.a)) {
            iin.e(context.getString(com.heytap.health.watch.watchface.R$string.watch_face_store_long_lift_core_cannot_install_wf_tips));
        } else {
            iin.e(context.getString(com.heytap.health.watch.watchface.R$string.watch_face_store_sub_core_cannot_install_wf_tips));
        }
    }
}
