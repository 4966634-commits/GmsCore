package com.heytap.sports.cast.phone;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.sport.services.PhoneSportCastSurfaceService;
import com.heytap.health.sport.services.PhoneSportFloatWindowResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Route(path = "/sport_cast/PhoneSportCastSurfaceService")
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u0019\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/sports/cast/phone/PhoneSportCastSurfaceServiceImpl;", "Lcom/heytap/health/sport/services/PhoneSportCastSurfaceService;", "<init>", "()V", "", "I2", "", "visible", "i3", "(Z)V", "Lcom/heytap/health/sport/services/PhoneSportFloatWindowResult;", "M2", "()Lcom/heytap/health/sport/services/PhoneSportFloatWindowResult;", "V0", "Landroid/content/Context;", "context", "init", "(Landroid/content/Context;)V", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class PhoneSportCastSurfaceServiceImpl implements PhoneSportCastSurfaceService {
    @Override // com.heytap.health.sport.services.PhoneSportCastSurfaceService
    public void I2() {
        PhoneSportCastManager.a.h0();
    }

    @Override // com.heytap.health.sport.services.PhoneSportCastSurfaceService
    @NotNull
    public PhoneSportFloatWindowResult M2() {
        return PhoneSportCastManager.a.m0();
    }

    @Override // com.heytap.health.sport.services.PhoneSportCastSurfaceService
    public void V0() {
        PhoneSportCastManager.a.J();
    }

    @Override // com.heytap.health.sport.services.PhoneSportCastSurfaceService
    public void i3(boolean visible) {
        PhoneSportCastManager.a.p0(visible);
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(@Nullable Context context) {
    }
}
