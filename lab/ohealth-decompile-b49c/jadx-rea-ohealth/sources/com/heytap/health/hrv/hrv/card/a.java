package com.heytap.health.hrv.hrv.card;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.aiunit.vision.ss8;
import com.oplus.aiunit.vision.wv8;
import kotlin.Metadata;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u0005\u001a\u00020\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\bR\"\u0010\u0010\u001a\u00020\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u000e\u0010\f\"\u0004\b\u000f\u0010\bR\"\u0010\u0014\u001a\u00020\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\f\"\u0004\b\u0013\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/hrv/hrv/card/a;", "Lcom/oplus/aiunit/vision/ss8;", "<init>", "()V", "", "curDayTime", "", "q", "(J)V", TtmlNode.TAG_P, "J", "getCurDayTime", "()J", "setCurDayTime", "getCurDayStartTime", "setCurDayStartTime", "curDayStartTime", "r", "getCurDayEndTime", "setCurDayEndTime", "curDayEndTime", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class a extends ss8 {

    /* renamed from: p, reason: from kotlin metadata */
    public long curDayTime;

    /* renamed from: q, reason: from kotlin metadata */
    public long curDayStartTime;

    /* renamed from: r, reason: from kotlin metadata */
    public long curDayEndTime;

    public final void q(long curDayTime) {
        this.curDayTime = curDayTime;
        wv8 wv8Var = wv8.a;
        this.curDayStartTime = wv8Var.o(curDayTime);
        this.curDayEndTime = wv8Var.n(curDayTime);
    }
}
