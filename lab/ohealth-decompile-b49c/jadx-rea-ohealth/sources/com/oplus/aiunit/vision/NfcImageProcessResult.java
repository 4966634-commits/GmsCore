package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.album.bean.ImageItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u0015R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/oplus/aiunit/vision/qsc;", "", "", "Lcom/heytap/health/watch/watchface/business/album/bean/ImageItem;", "selectImageItems", "", "srcArray", "firstFrameSrcArray", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/util/List;", "()Ljava/util/List;", "b", "getSrcArray", "c", "getFirstFrameSrcArray", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.qsc, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class NfcImageProcessResult {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ImageItem> selectImageItems;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> srcArray;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> firstFrameSrcArray;

    /* JADX WARN: Multi-variable type inference failed */
    public NfcImageProcessResult(@NotNull List<? extends ImageItem> selectImageItems, @NotNull List<String> srcArray, @NotNull List<String> firstFrameSrcArray) {
        Intrinsics.checkNotNullParameter(selectImageItems, "selectImageItems");
        Intrinsics.checkNotNullParameter(srcArray, "srcArray");
        Intrinsics.checkNotNullParameter(firstFrameSrcArray, "firstFrameSrcArray");
        this.selectImageItems = selectImageItems;
        this.srcArray = srcArray;
        this.firstFrameSrcArray = firstFrameSrcArray;
    }

    @NotNull
    public final List<ImageItem> a() {
        return this.selectImageItems;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NfcImageProcessResult)) {
            return false;
        }
        NfcImageProcessResult nfcImageProcessResult = (NfcImageProcessResult) other;
        return Intrinsics.areEqual(this.selectImageItems, nfcImageProcessResult.selectImageItems) && Intrinsics.areEqual(this.srcArray, nfcImageProcessResult.srcArray) && Intrinsics.areEqual(this.firstFrameSrcArray, nfcImageProcessResult.firstFrameSrcArray);
    }

    public int hashCode() {
        return (((this.selectImageItems.hashCode() * 31) + this.srcArray.hashCode()) * 31) + this.firstFrameSrcArray.hashCode();
    }

    @NotNull
    public String toString() {
        return "NfcImageProcessResult(selectImageItems=" + this.selectImageItems + ", srcArray=" + this.srcArray + ", firstFrameSrcArray=" + this.firstFrameSrcArray + ")";
    }
}
