package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.business.mine.sharecode.model.ShareCodeStatus;
import com.heytap.health.watchface.network.bean.ShareCodeDto;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/aci;", "", "<init>", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "Lcom/oplus/aiunit/vision/aci$a;", "Lcom/oplus/aiunit/vision/aci$b;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public abstract class aci {

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/aci$a;", "Lcom/oplus/aiunit/vision/aci;", "", "dateText", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.aci$a, reason: from toString */
    public static final /* data */ class DateHeader extends aci {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String dateText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DateHeader(@NotNull String dateText) {
            super(null);
            Intrinsics.checkNotNullParameter(dateText, "dateText");
            this.dateText = dateText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDateText() {
            return this.dateText;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DateHeader) && Intrinsics.areEqual(this.dateText, ((DateHeader) other).dateText);
        }

        public int hashCode() {
            return this.dateText.hashCode();
        }

        @NotNull
        public String toString() {
            return "DateHeader(dateText=" + this.dateText + ")";
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/oplus/aiunit/vision/aci$b;", "Lcom/oplus/aiunit/vision/aci;", "Lcom/heytap/health/watchface/network/bean/ShareCodeDto;", "data", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/model/ShareCodeStatus;", "status", "", "progressStartAt", "<init>", "(Lcom/heytap/health/watchface/network/bean/ShareCodeDto;Lcom/heytap/health/watch/watchface/business/mine/sharecode/model/ShareCodeStatus;Ljava/lang/Long;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/network/bean/ShareCodeDto;", "()Lcom/heytap/health/watchface/network/bean/ShareCodeDto;", "b", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/model/ShareCodeStatus;", "c", "()Lcom/heytap/health/watch/watchface/business/mine/sharecode/model/ShareCodeStatus;", "Ljava/lang/Long;", "()Ljava/lang/Long;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.aci$b, reason: from toString */
    public static final /* data */ class ShareCard extends aci {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShareCodeDto data;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShareCodeStatus status;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @Nullable
        public final Long progressStartAt;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShareCard(@NotNull ShareCodeDto data, @NotNull ShareCodeStatus status, @Nullable Long l) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(status, "status");
            this.data = data;
            this.status = status;
            this.progressStartAt = l;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShareCodeDto getData() {
            return this.data;
        }

        @Nullable
        /* renamed from: b, reason: from getter */
        public final Long getProgressStartAt() {
            return this.progressStartAt;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ShareCodeStatus getStatus() {
            return this.status;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShareCard)) {
                return false;
            }
            ShareCard shareCard = (ShareCard) other;
            return Intrinsics.areEqual(this.data, shareCard.data) && this.status == shareCard.status && Intrinsics.areEqual(this.progressStartAt, shareCard.progressStartAt);
        }

        public int hashCode() {
            int iHashCode = ((this.data.hashCode() * 31) + this.status.hashCode()) * 31;
            Long l = this.progressStartAt;
            return iHashCode + (l == null ? 0 : l.hashCode());
        }

        @NotNull
        public String toString() {
            return "ShareCard(data=" + this.data + ", status=" + this.status + ", progressStartAt=" + this.progressStartAt + ")";
        }
    }

    public /* synthetic */ aci(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public aci() {
    }
}
