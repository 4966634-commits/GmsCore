package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B!\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/xse;", "", "", DBHealthReviewPlan.TITLE, "", "Lcom/heytap/sporthealth/blib/helper/a;", "widgets", "<init>", "(Ljava/lang/Integer;Ljava/util/List;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "b", "Ljava/util/List;", "()Ljava/util/List;", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class xse {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public final Integer title;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<com.heytap.sporthealth.blib.helper.a> widgets;

    /* JADX WARN: Multi-variable type inference failed */
    public xse(@Nullable Integer num, @NotNull List<? extends com.heytap.sporthealth.blib.helper.a> widgets) {
        Intrinsics.checkNotNullParameter(widgets, "widgets");
        this.title = num;
        this.widgets = widgets;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final Integer getTitle() {
        return this.title;
    }

    @NotNull
    public final List<com.heytap.sporthealth.blib.helper.a> b() {
        return this.widgets;
    }

    public /* synthetic */ xse(Integer num, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, list);
    }
}
