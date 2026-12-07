package com.heytap.health.watch.watchface.business.flexible.bean;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.utils.DeepCloneUtils;
import com.oplus.aiunit.vision.hnp;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001#B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumInfoExtraData;", "", "Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumPhotoBean;", "albumPhotoBean", "Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumTimeBean;", "albumTimeBean", "", "Lcom/heytap/health/watch/watchface/business/flexible/bean/ComplicationSummaryBean;", "complicationSummaryBean", "<init>", "(Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumPhotoBean;Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumTimeBean;Ljava/util/List;)V", "data", "", "copyFrom", "(Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumInfoExtraData;)V", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumPhotoBean;", "getAlbumPhotoBean", "()Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumPhotoBean;", "Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumTimeBean;", "getAlbumTimeBean", "()Lcom/heytap/health/watch/watchface/business/flexible/bean/AlbumTimeBean;", "Ljava/util/List;", "getComplicationSummaryBean", "()Ljava/util/List;", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlbumInfoExtraData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumInfoExtraData.kt\ncom/heytap/health/watch/watchface/business/flexible/bean/AlbumInfoExtraData\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n1869#2,2:67\n*S KotlinDebug\n*F\n+ 1 AlbumInfoExtraData.kt\ncom/heytap/health/watch/watchface/business/flexible/bean/AlbumInfoExtraData\n*L\n21#1:67,2\n*E\n"})
/* loaded from: classes2.dex */
public final class AlbumInfoExtraData {

    @NotNull
    public static final String TAG = "AlbumInfoExtraData";

    @NotNull
    private final AlbumPhotoBean albumPhotoBean;

    @NotNull
    private final AlbumTimeBean albumTimeBean;

    @NotNull
    private final List<ComplicationSummaryBean> complicationSummaryBean;
    public static final int $stable = 8;

    public AlbumInfoExtraData() {
        this(null, null, null, 7, null);
    }

    public final void copyFrom(@NotNull AlbumInfoExtraData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.albumPhotoBean.copyFrom(data.albumPhotoBean);
        this.albumTimeBean.copyFrom(data.albumTimeBean);
        this.complicationSummaryBean.clear();
        Iterator<T> it = data.complicationSummaryBean.iterator();
        while (it.hasNext()) {
            this.complicationSummaryBean.add(new ComplicationSummaryBean((ComplicationSummaryBean) it.next()));
        }
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(AlbumInfoExtraData.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.watch.watchface.business.flexible.bean.AlbumInfoExtraData");
        AlbumInfoExtraData albumInfoExtraData = (AlbumInfoExtraData) other;
        if (!Intrinsics.areEqual(this.albumPhotoBean, albumInfoExtraData.albumPhotoBean)) {
            hnp.a(TAG, "--> this.albumPhotoBean " + this.albumPhotoBean);
            hnp.a(TAG, "--> other.albumPhotoBean " + albumInfoExtraData.albumPhotoBean);
            return false;
        }
        if (!Intrinsics.areEqual(this.albumTimeBean, albumInfoExtraData.albumTimeBean)) {
            hnp.a(TAG, "--> this.albumTimeBean " + this.albumTimeBean);
            hnp.a(TAG, "--> other.albumTimeBean " + albumInfoExtraData.albumTimeBean);
            return false;
        }
        if (Intrinsics.areEqual(this.complicationSummaryBean, albumInfoExtraData.complicationSummaryBean)) {
            return true;
        }
        hnp.a(TAG, "--> this.complicationSummaryBean " + this.complicationSummaryBean);
        hnp.a(TAG, "--> other.complicationSummaryBean " + albumInfoExtraData.complicationSummaryBean);
        return false;
    }

    @NotNull
    public final AlbumPhotoBean getAlbumPhotoBean() {
        return this.albumPhotoBean;
    }

    @NotNull
    public final AlbumTimeBean getAlbumTimeBean() {
        return this.albumTimeBean;
    }

    @NotNull
    public final List<ComplicationSummaryBean> getComplicationSummaryBean() {
        return this.complicationSummaryBean;
    }

    public int hashCode() {
        return (((this.albumPhotoBean.hashCode() * 31) + this.albumTimeBean.hashCode()) * 31) + this.complicationSummaryBean.hashCode();
    }

    @NotNull
    public String toString() {
        return "AlbumInfoExtraData(albumPhotoBean=" + this.albumPhotoBean + ", albumTimeBean=" + this.albumTimeBean + ", complicationSummaryBean=" + this.complicationSummaryBean + ")";
    }

    public AlbumInfoExtraData(@NotNull AlbumPhotoBean albumPhotoBean, @NotNull AlbumTimeBean albumTimeBean, @NotNull List<ComplicationSummaryBean> complicationSummaryBean) {
        Intrinsics.checkNotNullParameter(albumPhotoBean, "albumPhotoBean");
        Intrinsics.checkNotNullParameter(albumTimeBean, "albumTimeBean");
        Intrinsics.checkNotNullParameter(complicationSummaryBean, "complicationSummaryBean");
        this.albumPhotoBean = albumPhotoBean;
        this.albumTimeBean = albumTimeBean;
        this.complicationSummaryBean = complicationSummaryBean;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AlbumInfoExtraData(AlbumPhotoBean albumPhotoBean, AlbumTimeBean albumTimeBean, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        albumPhotoBean = (i & 1) != 0 ? new AlbumPhotoBean() : albumPhotoBean;
        albumTimeBean = (i & 2) != 0 ? new AlbumTimeBean() : albumTimeBean;
        if ((i & 4) != 0) {
            list = DeepCloneUtils.b(a.INSTANCE.a(), ComplicationSummaryBean.class);
            Intrinsics.checkNotNullExpressionValue(list, "deepCopyList(...)");
        }
        this(albumPhotoBean, albumTimeBean, list);
    }
}
