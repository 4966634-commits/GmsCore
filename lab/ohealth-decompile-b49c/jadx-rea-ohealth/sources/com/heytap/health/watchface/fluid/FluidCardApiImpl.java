package com.heytap.health.watchface.fluid;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchface.fluid.IFluidCardAidl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0005*\u0001\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/watchface/fluid/FluidCardApiImpl;", "", "<init>", "()V", "Lcom/heytap/health/watchface/fluid/IFluidCardAidl$Stub;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/heytap/health/watchface/fluid/IFluidCardAidl$Stub;", "com/heytap/health/watchface/fluid/FluidCardApiImpl$binder$1", "b", "Lcom/heytap/health/watchface/fluid/FluidCardApiImpl$binder$1;", "binder", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class FluidCardApiImpl {

    @NotNull
    public static final FluidCardApiImpl a = new FluidCardApiImpl();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final FluidCardApiImpl$binder$1 binder = new FluidCardApiImpl$binder$1();
    public static final int c = 8;

    @NotNull
    public final IFluidCardAidl.Stub a() {
        return binder;
    }
}
