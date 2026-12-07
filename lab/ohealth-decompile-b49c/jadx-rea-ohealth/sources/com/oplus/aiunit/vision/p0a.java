package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/p0a;", "Lcom/oplus/aiunit/vision/a71;", "", "", "imageResources", "", DBHealthReviewPlan.TITLE, "summary", "<init>", "([Ljava/lang/Integer;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", CmcdData.STREAMING_FORMAT_HLS, "[Ljava/lang/Integer;", "()[Ljava/lang/Integer;", "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class p0a extends a71 {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Integer[] imageResources;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0a(@NotNull Integer[] imageResources, @NotNull CharSequence title, @NotNull CharSequence summary) {
        super(title, summary);
        Intrinsics.checkNotNullParameter(imageResources, "imageResources");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(summary, "summary");
        this.imageResources = imageResources;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final Integer[] getImageResources() {
        return this.imageResources;
    }
}
