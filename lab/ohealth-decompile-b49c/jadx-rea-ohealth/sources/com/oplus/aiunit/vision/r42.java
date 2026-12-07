package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.helper.DisconnectException;
import com.heytap.sporthealth.blib.helper.SilentUIStateException;
import com.heytap.sporthealth.blib.helper.UIStateException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u0002*\u00060\u0000j\u0002`\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ljava/lang/Exception;", "Lkotlin/Exception;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/Exception;)V", "lib_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class r42 {
    public static final void a(@NotNull Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "<this>");
        iha.i(exc);
        if (exc instanceof SilentUIStateException) {
            return;
        }
        if (!(exc instanceof UIStateException)) {
            xt7.l(com.heytap.health.base.R$string.lib_base_retry_later);
            return;
        }
        if (exc instanceof DisconnectException) {
            xt7.l(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later);
            return;
        }
        UIStateException uIStateException = (UIStateException) exc;
        if (t8n.b(uIStateException.getMessage())) {
            return;
        }
        xt7.m(uIStateException.getMessage());
    }
}
