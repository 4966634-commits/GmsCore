package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/cd0;", "Lcom/oplus/aiunit/vision/a71;", "", DBHealthReviewPlan.TITLE, "summary", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V", "", "", CmcdData.STREAMING_FORMAT_HLS, "Ljava/util/List;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/util/List;", "animResources", "", "animAssets", "coui-support-card_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class cd0 extends a71 {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> animResources;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<String> animAssets;

    /* JADX WARN: Multi-variable type inference failed */
    public cd0() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    public final List<String> h() {
        return this.animAssets;
    }

    @NotNull
    public final List<Integer> i() {
        return this.animResources;
    }

    public /* synthetic */ cd0(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd0(@NotNull CharSequence title, @NotNull CharSequence summary) {
        super(title, summary);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(summary, "summary");
        this.animResources = new ArrayList();
        this.animAssets = new ArrayList();
    }
}
