package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\f\"\u0004\b\u0010\u0010\u000eR\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001d\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\"\u0010$\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010'\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b%\u0010#R\"\u0010)\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001f\u001a\u0004\b(\u0010!\"\u0004\b\u001a\u0010#R\"\u0010+\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u001f\u001a\u0004\b*\u0010!\"\u0004\b\u0013\u0010#¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/vision/eej;", "", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "Lcom/oplus/aiunit/vision/fej;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "b", "()Ljava/util/List;", "setCurStandardList", "(Ljava/util/List;)V", "curStandardList", "setBeforeStandardList", "beforeStandardList", "", "c", "I", "getCurStandardNum", "()I", CmcdData.STREAMING_FORMAT_HLS, "(I)V", "curStandardNum", "d", "getBeforeStandardNum", "e", "beforeStandardNum", "", "Z", "getCurHasMainSleep", "()Z", "g", "(Z)V", "curHasMainSleep", "f", "getCurHasAdvice", "curHasAdvice", "getBeforeHasMainSleep", "beforeHasMainSleep", "getBeforeHasAdvice", "beforeHasAdvice", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.eej, reason: from toString */
/* loaded from: classes11.dex */
public final class SleepStandardBean {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public List<SleepStandardDayBean> curStandardList = new ArrayList();

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public List<SleepStandardDayBean> beforeStandardList = new ArrayList();

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public int curStandardNum;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public int beforeStandardNum;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public boolean curHasMainSleep;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public boolean curHasAdvice;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public boolean beforeHasMainSleep;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public boolean beforeHasAdvice;

    @NotNull
    public final List<SleepStandardDayBean> a() {
        return this.beforeStandardList;
    }

    @NotNull
    public final List<SleepStandardDayBean> b() {
        return this.curStandardList;
    }

    public final void c(boolean z) {
        this.beforeHasAdvice = z;
    }

    public final void d(boolean z) {
        this.beforeHasMainSleep = z;
    }

    public final void e(int i) {
        this.beforeStandardNum = i;
    }

    public final void f(boolean z) {
        this.curHasAdvice = z;
    }

    public final void g(boolean z) {
        this.curHasMainSleep = z;
    }

    public final void h(int i) {
        this.curStandardNum = i;
    }

    @NotNull
    public String toString() {
        return "SleepStandardBean(curStandardList=" + this.curStandardList + ", beforeStandardList=" + this.beforeStandardList + ", curStandardNum=" + this.curStandardNum + ", beforeStandardNum=" + this.beforeStandardNum + ", curHasMainSleep=" + this.curHasMainSleep + ", curHasAdvice=" + this.curHasAdvice + ", beforeHasMainSleep=" + this.beforeHasMainSleep + ", beforeHasAdvice=" + this.beforeHasAdvice + ")";
    }
}
