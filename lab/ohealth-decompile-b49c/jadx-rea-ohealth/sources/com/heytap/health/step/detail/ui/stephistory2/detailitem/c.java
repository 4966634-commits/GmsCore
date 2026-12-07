package com.heytap.health.step.detail.ui.stephistory2.detailitem;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.step.R$id;
import com.heytap.health.step.R$layout;
import com.heytap.health.step.R$string;
import com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.u1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u0000 ,2\u00020\u0001:\u0002-.B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R$\u0010\u001d\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010#\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000b\"\u0004\b!\u0010\"R\"\u0010'\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010\u000b\"\u0004\b&\u0010\"R\"\u0010+\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001f\u001a\u0004\b)\u0010\u000b\"\u0004\b*\u0010\"¨\u0006/"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/c;", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView;", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;", "mode", "<init>", "(Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/BaseItemView$CARD_MODE;)V", "", TtmlNode.TAG_P, "()I", "", "d", "()Ljava/lang/String;", "", "k", "()Z", "j", "Landroid/view/View;", "rootView", "Landroid/widget/FrameLayout;", "subViewRoot", "", "g", "(Landroid/view/View;Landroid/widget/FrameLayout;)V", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/c$b;", "Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/c$b;", "getOnClickListener", "()Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/c$b;", "setOnClickListener", "(Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/c$b;)V", "onClickListener", CmcdData.STREAM_TYPE_LIVE, "Ljava/lang/String;", "getTitle", "u", "(Ljava/lang/String;)V", DBHealthReviewPlan.TITLE, CmcdData.OBJECT_TYPE_MANIFEST, "getKnowMore", "t", "knowMore", "n", "getContent", CmcdData.STREAMING_FORMAT_SS, DataCollection.CONTENT, "o", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class c extends BaseItemView {

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public b onClickListener;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public String title;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public String knowMore;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public String content;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/heytap/health/step/detail/ui/stephistory2/detailitem/c$b;", "", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "step_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        boolean a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull BaseItemView.CARD_MODE mode) {
        super(mode);
        Intrinsics.checkNotNullParameter(mode, "mode");
        String string = jf8.a().getString(R$string.step_steps_explain);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.title = string;
        String string2 = jf8.a().getString(R$string.step_know_more);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.knowMore = string2;
        String string3 = jf8.a().getString(R$string.step_step_detail_step_instruction);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.content = string3;
    }

    public static final void q(View view) {
        f2b.o("StepDetailExplainView", "has clickCancelBtn");
    }

    public static final void r(c cVar, View view) {
        b bVar = cVar.onClickListener;
        if (bVar != null) {
            bVar.a();
        } else {
            u1.c().a("/step/StepDataInstructionActivity").navigation();
        }
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    @NotNull
    /* renamed from: d, reason: from getter */
    public String getTitle() {
        return this.title;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    public void g(@NotNull View rootView, @NotNull FrameLayout subViewRoot) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(subViewRoot, "subViewRoot");
        ((ImageView) rootView.findViewById(R$id.cancel_button)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.kcl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.step.detail.ui.stephistory2.detailitem.c.q(view);
            }
        });
        View viewInflate = LayoutInflater.from(getContext()).inflate(p(), (ViewGroup) subViewRoot, false);
        TextView textView = (TextView) viewInflate.findViewById(R$id.know_more);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lcl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.heytap.health.step.detail.ui.stephistory2.detailitem.c.r(this.i, view);
            }
        });
        textView.setText(this.knowMore);
        ((TextView) viewInflate.findViewById(R$id.step_instruction)).setText(this.content);
        subViewRoot.removeAllViews();
        subViewRoot.addView(viewInflate);
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    public boolean j() {
        return false;
    }

    @Override // com.heytap.health.step.detail.ui.stephistory2.detailitem.BaseItemView
    public boolean k() {
        return false;
    }

    public final int p() {
        return R$layout.step_explain;
    }

    public final void s(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }

    public final void setOnClickListener(@Nullable b bVar) {
        this.onClickListener = bVar;
    }

    public final void t(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.knowMore = str;
    }

    public final void u(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }
}
