package com.heytap.health.sleep.day.card;

import android.content.Context;
import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.sleep.bean.SleepDayBean;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ss8;
import com.oplus.aiunit.vision.wv8;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\b\b'\u0018\u0000 \u001f2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\f\u001a\u00020\u000b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u000eR\"\u0010\u001a\u001a\u00020\u000b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016\"\u0004\b\u0019\u0010\u000eR\"\u0010\u001d\u001a\u00020\u000b8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u000eR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\u0012R\"\u0010(\u001a\u00020\"8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006*"}, d2 = {"Lcom/heytap/health/sleep/day/card/b;", "Lcom/oplus/aiunit/vision/ss8;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "", "curDayTime", "q", "(J)V", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "curSleepDayBean", "w", "(Lcom/heytap/health/sleep/bean/SleepDayBean;)V", TtmlNode.TAG_P, "J", "t", "()J", "setCurDayTime", CmcdData.STREAMING_FORMAT_SS, "setCurDayStartTime", "curDayStartTime", "r", "setCurDayEndTime", "curDayEndTime", "Lcom/heytap/health/sleep/bean/SleepDayBean;", "u", "()Lcom/heytap/health/sleep/bean/SleepDayBean;", "setCurSleepDayBean", "", "Z", "v", "()Z", "x", "(Z)V", "isInit", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepBaseCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepBaseCard.kt\ncom/heytap/health/sleep/day/card/SleepBaseCard\n+ 2 CommonUtil.kt\ncom/heytap/health/healthbase/util/CommonUtilKt\n*L\n1#1,58:1\n15#2,4:59\n*S KotlinDebug\n*F\n+ 1 SleepBaseCard.kt\ncom/heytap/health/sleep/day/card/SleepBaseCard\n*L\n39#1:59,4\n*E\n"})
/* loaded from: classes11.dex */
public abstract class b extends ss8 {
    public static final int v = 8;

    /* renamed from: p, reason: from kotlin metadata */
    public long curDayTime;

    /* renamed from: q, reason: from kotlin metadata */
    public long curDayStartTime;

    /* renamed from: r, reason: from kotlin metadata */
    public long curDayEndTime;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public SleepDayBean curSleepDayBean;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean isInit;

    @Override // com.oplus.aiunit.vision.ss8, com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        f2b.c("SleepBaseCard", "renderView: " + getClass().getSimpleName());
        if (ArraysKt.filterNotNull(new Object[]{context, cardView}).size() == 2) {
            Intrinsics.checkNotNull(context);
            p(context);
            Intrinsics.checkNotNull(cardView);
            o(context, cardView);
            this.isInit = true;
            SleepDayBean sleepDayBean = this.curSleepDayBean;
            if (sleepDayBean != null) {
                w(sleepDayBean);
            }
        }
    }

    public void q(long curDayTime) {
        this.curDayTime = curDayTime;
        wv8 wv8Var = wv8.a;
        this.curDayStartTime = wv8Var.o(curDayTime);
        this.curDayEndTime = wv8Var.n(curDayTime);
    }

    /* renamed from: r, reason: from getter */
    public final long getCurDayEndTime() {
        return this.curDayEndTime;
    }

    /* renamed from: s, reason: from getter */
    public final long getCurDayStartTime() {
        return this.curDayStartTime;
    }

    /* renamed from: t, reason: from getter */
    public final long getCurDayTime() {
        return this.curDayTime;
    }

    @Nullable
    /* renamed from: u, reason: from getter */
    public final SleepDayBean getCurSleepDayBean() {
        return this.curSleepDayBean;
    }

    /* renamed from: v, reason: from getter */
    public final boolean getIsInit() {
        return this.isInit;
    }

    public void w(@NotNull SleepDayBean curSleepDayBean) {
        Intrinsics.checkNotNullParameter(curSleepDayBean, "curSleepDayBean");
        this.curSleepDayBean = curSleepDayBean;
    }

    public final void x(boolean z) {
        this.isInit = z;
    }
}
