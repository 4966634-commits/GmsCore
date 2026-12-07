package com.oplus.aiunit.vision;

import androidx.camera.video.AudioStats;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000b\u0018\u0000 \u000e2\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\n\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u000b\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\tR\u0016\u0010\r\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/v9o;", "", "<init>", "()V", "", "time_second", "b", "(D)D", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "D", "mStartTime", "mPauseStartTime", "c", "mAllPauseTime", "d", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class v9o {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static boolean e;

    /* renamed from: a, reason: from kotlin metadata */
    public double mStartTime = -1.0d;

    /* renamed from: b, reason: from kotlin metadata */
    public double mPauseStartTime = -1.0d;

    /* renamed from: c, reason: from kotlin metadata */
    public double mAllPauseTime;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/v9o$a;", "", "<init>", "()V", "", "debugLog", "Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "setDebugLog", "(Z)V", "", "TAG", "Ljava/lang/String;", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.v9o$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean a() {
            return v9o.e;
        }

        public Companion() {
        }
    }

    public final double b(double time_second) {
        if (this.mStartTime < AudioStats.AUDIO_AMPLITUDE_NONE) {
            this.mStartTime = time_second;
            this.mPauseStartTime = time_second;
            this.mAllPauseTime = AudioStats.AUDIO_AMPLITUDE_NONE;
        }
        double d = this.mPauseStartTime;
        if (time_second - d > 0.5d) {
            this.mAllPauseTime += time_second - d;
        }
        this.mPauseStartTime = time_second;
        return (time_second - this.mStartTime) - this.mAllPauseTime;
    }
}
