package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.connect.rawapi.IHeytap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\fR\u0017\u0010\u0012\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0017\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/v6a;", "Lcom/oplus/aiunit/vision/s6a;", "<init>", "()V", "Landroid/content/Context;", "context", "", "debug", "", "b", "(Landroid/content/Context;Z)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "isSupportDynamicRegisterAgent", "Lcom/oplus/aiunit/vision/wma;", "Lcom/oplus/aiunit/vision/wma;", "getLCbManager", "()Lcom/oplus/aiunit/vision/wma;", "lCbManager", "Z", "getMDebug", "setMDebug", "(Z)V", "mDebug", "lib_heytapconnect_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class v6a implements s6a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final wma lCbManager = wma.INSTANCE.a();

    /* renamed from: b, reason: from kotlin metadata */
    public boolean mDebug;

    public static final boolean d(IHeytap it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isSupportDynamicRegisterAgent();
    }

    @Override // com.oplus.aiunit.vision.s6a
    public boolean a() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.s6a
    public void b(@NotNull Context context, boolean debug) {
        Intrinsics.checkNotNullParameter(context, "context");
        io2.i.init();
        this.mDebug = debug;
        wma.INSTANCE.a().j(debug);
    }

    @Override // com.oplus.aiunit.vision.s6a
    public boolean isSupportDynamicRegisterAgent() {
        return ((Boolean) this.lCbManager.l("isSupportDynamicRegisterAgent", true, Boolean.FALSE, new Function1() { // from class: com.oplus.aiunit.vision.t6a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(v6a.d((IHeytap) obj));
            }
        })).booleanValue();
    }
}
