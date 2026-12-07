package com.oplus.aiunit.vision;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff;
import com.heytap.sporthealth.blib.adapter.face.LayoutManagers.FullSpan;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\n2\u0010\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u00102\f\u0010\u0014\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001b\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001d\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b'\u0010%¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/lfl;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "Lcom/heytap/sporthealth/blib/adapter/face/LayoutManagers/FullSpan;", "", DBHealthReviewPlan.TITLE, "", "recent", "showGuide", "<init>", "(Ljava/lang/String;ZZ)V", "", "bindLayout", "()I", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "holder", "position", "", "", "payloads", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "viewClickListener", "", "onBindViewHolder", "(Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;ILjava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;", "oldData", "newData", "areContentsTheSame", "(Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;Lcom/heytap/sporthealth/blib/adapter/face/IRecvDataDiff;)Z", "areItemsTheSame", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "j", "Z", "b", "()Z", "k", "getShowGuide", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStickerTitleItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StickerTitleItem.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerTitleItem\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,55:1\n256#2,2:56\n200#3:58\n200#3:59\n200#3:60\n*S KotlinDebug\n*F\n+ 1 StickerTitleItem.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/sticker/StickerTitleItem\n*L\n35#1:56,2\n47#1:58\n48#1:59\n53#1:60\n*E\n"})
/* loaded from: classes2.dex */
public final class lfl extends JViewBean implements FullSpan {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String title;

    /* renamed from: j, reason: from kotlin metadata */
    public final boolean recent;

    /* renamed from: k, reason: from kotlin metadata */
    public final boolean showGuide;

    public /* synthetic */ lfl(String str, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, (i & 4) != 0 ? false : z2);
    }

    public static final void c(View view) {
        v85 v85Var = v85.a;
        Activity activityJ = xt7.j();
        Intrinsics.checkNotNullExpressionValue(activityJ, "getTopActivity(...)");
        v85Var.b(activityJ, "tips://web/labelParse?label=DTLJ000043");
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean, com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff
    public boolean areContentsTheSame(@Nullable IRecvDataDiff oldData, @Nullable IRecvDataDiff newData) {
        if (!(oldData instanceof lfl)) {
            oldData = null;
        }
        lfl lflVar = (lfl) oldData;
        if (lflVar == null) {
            return false;
        }
        if (!(newData instanceof lfl)) {
            newData = null;
        }
        lfl lflVar2 = (lfl) newData;
        return lflVar2 != null && Intrinsics.areEqual(lflVar.title, lflVar2.title) && lflVar.recent == lflVar2.recent;
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean, com.heytap.sporthealth.blib.adapter.face.IRecvDataDiff
    public boolean areItemsTheSame(@Nullable IRecvDataDiff oldData, @Nullable IRecvDataDiff newData) {
        if (!(oldData instanceof lfl)) {
            oldData = null;
        }
        lfl lflVar = (lfl) oldData;
        String str = lflVar != null ? lflVar.title : null;
        if (!(newData instanceof lfl)) {
            newData = null;
        }
        lfl lflVar2 = (lfl) newData;
        return Intrinsics.areEqual(str, lflVar2 != null ? lflVar2.title : null);
    }

    /* renamed from: b, reason: from getter */
    public final boolean getRecent() {
        return this.recent;
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return com.heytap.health.watch.watchface.R$layout.watch_face_tab_sticker_title_item;
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.IRecvData
    public void onBindViewHolder(@NotNull JViewHolder holder, int position, @Nullable List<? extends Object> payloads, @Nullable OnViewClickListener<?> viewClickListener) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        TextView textView = (TextView) holder.getView(com.heytap.health.watch.watchface.R$id.tv_title);
        TextView textView2 = (TextView) holder.getView(com.heytap.health.watch.watchface.R$id.tv_guide);
        Intrinsics.checkNotNull(textView2);
        textView2.setVisibility(this.showGuide ? 0 : 8);
        if (this.showGuide) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.kfl
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    lfl.c(view);
                }
            });
        } else {
            textView2.setOnClickListener(null);
        }
        textView.setText(this.title);
    }

    public lfl(@NotNull String title, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.title = title;
        this.recent = z;
        this.showGuide = z2;
    }
}
