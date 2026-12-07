package com.google.android.gms.internal.wear_companion;

import android.os.Bundle;
import androidx.media3.session.MediaController;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes3.dex */
public final class zzeep implements MediaController.Listener {
    final /* synthetic */ MutableSharedFlow zza;

    public zzeep(MutableSharedFlow mutableSharedFlow) {
        this.zza = mutableSharedFlow;
    }

    @Override // androidx.media3.session.MediaController.Listener
    public final void onCustomLayoutChanged(MediaController controller, List layout) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(layout, "layout");
        if (!this.zza.tryEmit(Unit.INSTANCE)) {
            throw new IllegalStateException("tryEmit is guaranteed to succeed.");
        }
    }

    @Override // androidx.media3.session.MediaController.Listener
    public final void onExtrasChanged(MediaController controller, Bundle extras) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(extras, "extras");
        if (!this.zza.tryEmit(Unit.INSTANCE)) {
            throw new IllegalStateException("tryEmit is guaranteed to succeed.");
        }
    }
}
