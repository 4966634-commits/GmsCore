package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.video.api.ThumbnailDataSource;
import com.heytap.health.video.timeline.DefaultTimelineSession;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/oplus/aiunit/vision/khn;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/khn$a;", DBTableConstants.BreathRateTable.CONFIG, "Lcom/oplus/aiunit/vision/jhn;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/oplus/aiunit/vision/khn$a;)Lcom/oplus/aiunit/vision/jhn;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class khn {

    @NotNull
    public static final khn a = new khn();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/khn$a;", "", "Lcom/heytap/health/video/api/ThumbnailDataSource;", "thumbnailSource", "<init>", "(Lcom/heytap/health/video/api/ThumbnailDataSource;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/video/api/ThumbnailDataSource;", "()Lcom/heytap/health/video/api/ThumbnailDataSource;", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.khn$a, reason: from toString */
    public static final /* data */ class Config {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @Nullable
        public final ThumbnailDataSource thumbnailSource;

        /* JADX WARN: Multi-variable type inference failed */
        public Config() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final ThumbnailDataSource getThumbnailSource() {
            return this.thumbnailSource;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Config) && Intrinsics.areEqual(this.thumbnailSource, ((Config) other).thumbnailSource);
        }

        public int hashCode() {
            ThumbnailDataSource thumbnailDataSource = this.thumbnailSource;
            if (thumbnailDataSource == null) {
                return 0;
            }
            return thumbnailDataSource.hashCode();
        }

        @NotNull
        public String toString() {
            return "Config(thumbnailSource=" + this.thumbnailSource + ")";
        }

        public Config(@Nullable ThumbnailDataSource thumbnailDataSource) {
            this.thumbnailSource = thumbnailDataSource;
        }

        public /* synthetic */ Config(ThumbnailDataSource thumbnailDataSource, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : thumbnailDataSource);
        }
    }

    @NotNull
    public final jhn a(@NotNull Context context, @NotNull Config config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Context applicationContext = context.getApplicationContext();
        ThumbnailDataSource thumbnailSource = config.getThumbnailSource();
        if (thumbnailSource == null) {
            hcn hcnVar = hcn.a;
            Intrinsics.checkNotNull(applicationContext);
            thumbnailSource = hcnVar.a(applicationContext);
        }
        Intrinsics.checkNotNull(applicationContext);
        return new DefaultTimelineSession(applicationContext, thumbnailSource);
    }
}
