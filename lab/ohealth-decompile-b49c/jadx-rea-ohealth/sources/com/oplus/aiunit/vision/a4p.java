package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.libraries.wear.companion.watch.Watch;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/a4p;", "", "Lcom/google/android/libraries/wear/companion/watch/Watch;", "watch", "", "model", "<init>", "(Lcom/google/android/libraries/wear/companion/watch/Watch;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/google/android/libraries/wear/companion/watch/Watch;", "b", "()Lcom/google/android/libraries/wear/companion/watch/Watch;", "Ljava/lang/String;", "()Ljava/lang/String;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class a4p {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Watch watch;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String model;

    public a4p(@NotNull Watch watch, @NotNull String model) {
        Intrinsics.checkNotNullParameter(watch, "watch");
        Intrinsics.checkNotNullParameter(model, "model");
        this.watch = watch;
        this.model = model;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Watch getWatch() {
        return this.watch;
    }
}
