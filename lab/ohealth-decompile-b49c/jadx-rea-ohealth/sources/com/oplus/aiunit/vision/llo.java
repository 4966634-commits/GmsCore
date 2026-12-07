package com.oplus.aiunit.vision;

import androidx.annotation.StringRes;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/llo;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "()I", "c", "(I)V", "strResid", "b", "d", "visibility", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class llo {

    /* renamed from: a, reason: from kotlin metadata */
    @StringRes
    public int strResid = com.heytap.health.watchpair.R$string.oobe_setting_next;

    /* renamed from: b, reason: from kotlin metadata */
    public int visibility;

    /* renamed from: a, reason: from getter */
    public final int getStrResid() {
        return this.strResid;
    }

    /* renamed from: b, reason: from getter */
    public final int getVisibility() {
        return this.visibility;
    }

    public final void c(int i) {
        this.strResid = i;
    }

    public final void d(int i) {
        this.visibility = i;
    }
}
