package com.heytap.sporthealth.blib.helper;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.ViewModel;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.oplus.aiunit.vision.cue;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/heytap/sporthealth/blib/helper/PreViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "o", "()I", "r", "(I)V", DBHealthReviewPlan.TITLE, "Lcom/oplus/aiunit/vision/cue;", "j", "Lcom/oplus/aiunit/vision/cue;", "n", "()Lcom/oplus/aiunit/vision/cue;", TtmlNode.TAG_P, "(Lcom/oplus/aiunit/vision/cue;)V", "prefScreen", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class PreViewModel extends ViewModel {

    /* renamed from: i, reason: from kotlin metadata */
    public int title;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public cue prefScreen = new cue(CollectionsKt.emptyList());

    @NotNull
    /* renamed from: n, reason: from getter */
    public final cue getPrefScreen() {
        return this.prefScreen;
    }

    /* renamed from: o, reason: from getter */
    public final int getTitle() {
        return this.title;
    }

    public final void p(@NotNull cue cueVar) {
        Intrinsics.checkNotNullParameter(cueVar, "<set-?>");
        this.prefScreen = cueVar;
    }

    public final void r(int i) {
        this.title = i;
    }
}
