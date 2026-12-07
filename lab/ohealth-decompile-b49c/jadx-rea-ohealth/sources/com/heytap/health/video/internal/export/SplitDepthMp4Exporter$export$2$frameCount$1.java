package com.heytap.health.video.internal.export;

import com.oplus.aiunit.vision.ExportSession;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* synthetic */ class SplitDepthMp4Exporter$export$2$frameCount$1 extends FunctionReferenceImpl implements Function1<Integer, Long> {
    public SplitDepthMp4Exporter$export$2$frameCount$1(Object obj) {
        super(1, obj, ExportSession.class, "exportPtsUs", "exportPtsUs(I)J", 0);
    }

    public final Long invoke(int i) {
        return Long.valueOf(((ExportSession) this.receiver).a(i));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Long invoke(Integer num) {
        return invoke(num.intValue());
    }
}
