package com.heytap.health.sunshine.ui.compose;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.tooling.preview.PreviewParameterProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.VitaminAnalyzeData;
import kotlin.Metadata;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/sunshine/ui/compose/VitaminAnalyzeDataPreviewParameter;", "Landroidx/compose/ui/tooling/preview/PreviewParameterProvider;", "Lcom/oplus/aiunit/vision/nmo;", "<init>", "()V", "Lkotlin/sequences/Sequence;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/sequences/Sequence;", "getValues", "()Lkotlin/sequences/Sequence;", "values", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class VitaminAnalyzeDataPreviewParameter implements PreviewParameterProvider<VitaminAnalyzeData> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Sequence<VitaminAnalyzeData> values = SequencesKt.sequenceOf(new VitaminAnalyzeData(400, 90, 1, null, 8, null));

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    public int getCount() {
        return super.getCount();
    }

    @Override // androidx.compose.ui.tooling.preview.PreviewParameterProvider
    @NotNull
    public Sequence<VitaminAnalyzeData> getValues() {
        return this.values;
    }
}
