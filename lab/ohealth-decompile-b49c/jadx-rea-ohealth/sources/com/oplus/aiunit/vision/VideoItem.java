package com.oplus.aiunit.vision;

import android.content.ContentUris;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b!\u0010\u0018R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001b\u0010'\u001a\u00020#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001b\u0010&¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/sho;", "", "", "id", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "width", "", "mimeType", "size", "addTime", "<init>", "(JJJLjava/lang/String;JJ)V", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "J", "getId", "()J", "b", "getHeight", "c", "getWidth", "d", "Ljava/lang/String;", "getMimeType", "e", "getSize", "f", "Landroid/net/Uri;", "g", "Lkotlin/Lazy;", "()Landroid/net/Uri;", "uri", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: com.oplus.aiunit.vision.sho, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class VideoItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long height;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final long width;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String mimeType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final long size;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final long addTime;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Lazy uri;

    public VideoItem(long j, long j2, long j3, @NotNull String mimeType, long j4, long j5) {
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        this.id = j;
        this.height = j2;
        this.width = j3;
        this.mimeType = mimeType;
        this.size = j4;
        this.addTime = j5;
        this.uri = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.rho
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return VideoItem.d(this.i);
            }
        });
    }

    public static final Uri d(VideoItem videoItem) {
        Uri uriWithAppendedId = TextUtils.equals(videoItem.mimeType, "image/gif") ? ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, videoItem.id) : ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, videoItem.id);
        Intrinsics.checkNotNull(uriWithAppendedId);
        return uriWithAppendedId;
    }

    /* renamed from: b, reason: from getter */
    public final long getAddTime() {
        return this.addTime;
    }

    @NotNull
    public final Uri c() {
        return (Uri) this.uri.getValue();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(VideoItem.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.creation.page.video.bean.VideoItem");
        VideoItem videoItem = (VideoItem) other;
        return this.id == videoItem.id && Intrinsics.areEqual(this.mimeType, videoItem.mimeType);
    }

    public int hashCode() {
        return (Long.hashCode(this.id) * 31) + this.mimeType.hashCode();
    }

    @NotNull
    public String toString() {
        return "VideoItem(id=" + this.id + ", height=" + this.height + ", width=" + this.width + ", mimeType=" + this.mimeType + ", size=" + this.size + ", addTime=" + this.addTime + ")";
    }
}
