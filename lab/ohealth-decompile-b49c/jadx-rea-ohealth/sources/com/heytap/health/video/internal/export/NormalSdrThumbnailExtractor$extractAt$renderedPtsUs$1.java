package com.heytap.health.video.internal.export;

import android.media.MediaFormat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* synthetic */ class NormalSdrThumbnailExtractor$extractAt$renderedPtsUs$1 extends FunctionReferenceImpl implements Function1<MediaFormat, Unit> {
    public NormalSdrThumbnailExtractor$extractAt$renderedPtsUs$1(Object obj) {
        super(1, obj, NormalSdrThumbnailExtractor.class, "applyOutputFormat", "applyOutputFormat(Landroid/media/MediaFormat;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(MediaFormat mediaFormat) {
        invoke2(mediaFormat);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(MediaFormat p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((NormalSdrThumbnailExtractor) this.receiver).C(p0);
    }
}
