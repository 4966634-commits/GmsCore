package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b3\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0006R\"\u0010\u0015\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0019\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\"\u0010\u001c\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0010\u001a\u0004\b\u001a\u0010\u0012\"\u0004\b\u001b\u0010\u0014R\"\u0010\u001f\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\"\u0010\"\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0010\u001a\u0004\b \u0010\u0012\"\u0004\b!\u0010\u0014R\"\u0010$\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u0010\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b#\u0010\u0014R\"\u0010'\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0010\u001a\u0004\b\u000f\u0010\u0012\"\u0004\b&\u0010\u0014R\"\u0010*\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0010\u001a\u0004\b(\u0010\u0012\"\u0004\b)\u0010\u0014R\"\u0010-\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0010\u001a\u0004\b%\u0010\u0012\"\u0004\b,\u0010\u0014R\"\u00100\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010\u0010\u001a\u0004\b.\u0010\u0012\"\u0004\b/\u0010\u0014R\"\u00103\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0010\u001a\u0004\b+\u0010\u0012\"\u0004\b2\u0010\u0014R\"\u00106\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010\u0010\u001a\u0004\b4\u0010\u0012\"\u0004\b5\u0010\u0014R\"\u00109\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010\u0010\u001a\u0004\b1\u0010\u0012\"\u0004\b8\u0010\u0014¨\u0006:"}, d2 = {"Lcom/oplus/aiunit/vision/j8j;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/r3j;", "sleepFrgBean", "(Lcom/oplus/aiunit/vision/r3j;)V", "", "initialScale", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(F)F", "Lcom/oplus/aiunit/vision/r3j;", "getSleepFrgBean", "()Lcom/oplus/aiunit/vision/r3j;", "setSleepFrgBean", "b", UserInfo.SEX_FEMALE, "getTotalTime", "()F", "setTotalTime", "(F)V", "totalTime", "c", "d", "setDrawDeepSleepScale", "drawDeepSleepScale", "e", "setDrawLightlySleepScale", "drawLightlySleepScale", "f", "setDrawRemSleepScale", "drawRemSleepScale", "g", "setDrawWakeSleepScale", "drawWakeSleepScale", "setDeepRangeMin", "deepRangeMin", CmcdData.STREAMING_FORMAT_HLS, "setDeepRangeMax", "deepRangeMax", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "setLightlyRangeMin", "lightlyRangeMin", "j", "setLightlyRangeMax", "lightlyRangeMax", "k", "setRemRangeMin", "remRangeMin", CmcdData.STREAM_TYPE_LIVE, "setRemRangeMax", "remRangeMax", CmcdData.OBJECT_TYPE_MANIFEST, "setWakeRangeMin", "wakeRangeMin", "n", "setWakeRangeMax", "wakeRangeMax", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class j8j {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public r3j sleepFrgBean;

    /* renamed from: b, reason: from kotlin metadata */
    public float totalTime;

    /* renamed from: c, reason: from kotlin metadata */
    public float drawDeepSleepScale;

    /* renamed from: d, reason: from kotlin metadata */
    public float drawLightlySleepScale;

    /* renamed from: e, reason: from kotlin metadata */
    public float drawRemSleepScale;

    /* renamed from: f, reason: from kotlin metadata */
    public float drawWakeSleepScale;

    /* renamed from: g, reason: from kotlin metadata */
    public float deepRangeMin;

    /* renamed from: h, reason: from kotlin metadata */
    public float deepRangeMax;

    /* renamed from: i, reason: from kotlin metadata */
    public float lightlyRangeMin;

    /* renamed from: j, reason: from kotlin metadata */
    public float lightlyRangeMax;

    /* renamed from: k, reason: from kotlin metadata */
    public float remRangeMin;

    /* renamed from: l, reason: from kotlin metadata */
    public float remRangeMax;

    /* renamed from: m, reason: from kotlin metadata */
    public float wakeRangeMin;

    /* renamed from: n, reason: from kotlin metadata */
    public float wakeRangeMax;

    public j8j() {
    }

    public final float a(float initialScale) {
        Intrinsics.checkNotNull(this.sleepFrgBean);
        return (((r0.n() * initialScale) / 100.0f) / this.totalTime) * 100.0f;
    }

    /* renamed from: b, reason: from getter */
    public final float getDeepRangeMax() {
        return this.deepRangeMax;
    }

    /* renamed from: c, reason: from getter */
    public final float getDeepRangeMin() {
        return this.deepRangeMin;
    }

    /* renamed from: d, reason: from getter */
    public final float getDrawDeepSleepScale() {
        return this.drawDeepSleepScale;
    }

    /* renamed from: e, reason: from getter */
    public final float getDrawLightlySleepScale() {
        return this.drawLightlySleepScale;
    }

    /* renamed from: f, reason: from getter */
    public final float getDrawRemSleepScale() {
        return this.drawRemSleepScale;
    }

    /* renamed from: g, reason: from getter */
    public final float getDrawWakeSleepScale() {
        return this.drawWakeSleepScale;
    }

    /* renamed from: h, reason: from getter */
    public final float getLightlyRangeMax() {
        return this.lightlyRangeMax;
    }

    /* renamed from: i, reason: from getter */
    public final float getLightlyRangeMin() {
        return this.lightlyRangeMin;
    }

    /* renamed from: j, reason: from getter */
    public final float getRemRangeMax() {
        return this.remRangeMax;
    }

    /* renamed from: k, reason: from getter */
    public final float getRemRangeMin() {
        return this.remRangeMin;
    }

    /* renamed from: l, reason: from getter */
    public final float getWakeRangeMax() {
        return this.wakeRangeMax;
    }

    /* renamed from: m, reason: from getter */
    public final float getWakeRangeMin() {
        return this.wakeRangeMin;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j8j(@NotNull r3j sleepFrgBean) {
        this();
        Intrinsics.checkNotNullParameter(sleepFrgBean, "sleepFrgBean");
        this.sleepFrgBean = sleepFrgBean;
        float fK = sleepFrgBean.k() + sleepFrgBean.l() + sleepFrgBean.m() + sleepFrgBean.o();
        this.totalTime = fK;
        if (fK <= 0.0f) {
            return;
        }
        this.drawDeepSleepScale = a(sleepFrgBean.b());
        this.drawLightlySleepScale = a(sleepFrgBean.e());
        float fA = a(sleepFrgBean.f());
        this.drawRemSleepScale = fA;
        float f = 100;
        this.drawWakeSleepScale = ((f - this.drawDeepSleepScale) - this.drawLightlySleepScale) - fA;
        this.deepRangeMin = a(20.0f);
        this.deepRangeMax = sleepFrgBean.b() >= 25 ? a(sleepFrgBean.b() + 5.0f) : a(25.0f);
        if (sleepFrgBean.m() > 0) {
            this.lightlyRangeMax = a(60.0f);
            this.lightlyRangeMin = sleepFrgBean.e() > 50 ? a(50.0f) : a(sleepFrgBean.e() - 5.0f);
        } else {
            this.lightlyRangeMax = a(80.0f);
            this.lightlyRangeMin = sleepFrgBean.e() > 70 ? a(70.0f) : a(sleepFrgBean.e() - 5.0f);
        }
        this.remRangeMin = a(10.0f);
        this.remRangeMax = a(30.0f);
        this.wakeRangeMin = 0.0f;
        this.wakeRangeMax = (20 / this.totalTime) * f;
    }
}
