package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.cervicalspine.DetectType;
import com.heytap.health.cervical_vertebra.datamodel.Procedure;
import com.heytap.health.cervical_vertebra.view.CSMobilityResultProgressBar;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/oplus/aiunit/vision/wbc;", "Lcom/heytap/health/base/view/recyclercard/a;", "<init>", "()V", "", "e", "()I", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "", "k", "(Landroid/content/Context;Landroid/view/View;)V", "", "Lcom/heytap/databaseengine/model/cervicalspine/DetectType;", "dataList", "n", "(Ljava/util/List;)V", "", "o", "Ljava/lang/String;", "TAG", TtmlNode.TAG_P, "Landroid/content/Context;", "Landroid/widget/LinearLayout;", "q", "Landroid/widget/LinearLayout;", TtmlNode.TAG_LAYOUT, "", "Lcom/heytap/health/cervical_vertebra/datamodel/Procedure;", "r", "Ljava/util/List;", "getProcedures", "()Ljava/util/List;", "procedures", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobilityResultAnglesCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobilityResultAnglesCard.kt\ncom/heytap/health/cervical_vertebra/card/MobilityResultAnglesCard\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,90:1\n1869#2,2:91\n1869#2,2:93\n*S KotlinDebug\n*F\n+ 1 MobilityResultAnglesCard.kt\ncom/heytap/health/cervical_vertebra/card/MobilityResultAnglesCard\n*L\n57#1:91,2\n61#1:93,2\n*E\n"})
/* loaded from: classes8.dex */
public final class wbc extends com.heytap.health.base.view.recyclercard.a {

    /* renamed from: p, reason: from kotlin metadata */
    public Context context;

    /* renamed from: q, reason: from kotlin metadata */
    public LinearLayout layout;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "MobilityResultAnglesCard";

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final List<Procedure> procedures = CollectionsKt.mutableListOf(Procedure.ROTATE_LEFT, Procedure.ROTATE_RIGHT, Procedure.FORWARD, Procedure.BACKWARD, Procedure.LEFT_FLEXION, Procedure.RIGHT_FLEXION);

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.health.cervical_vertebra.R$layout.health_cervical_vertebra_card_result_angles;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @NotNull View cardView) {
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        super.k(context, cardView);
        if (context == null) {
            context = cardView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        }
        this.context = context;
        View viewA = a(cardView, com.heytap.health.cervical_vertebra.R$id.ll_mobility_result_angles);
        Intrinsics.checkNotNull(viewA, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.layout = (LinearLayout) viewA;
    }

    public final void n(@NotNull List<DetectType> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        if (dataList.size() != 6) {
            f2b.v(this.TAG, "角度数据个数少于6！dataList.size=" + dataList.size());
        }
        LinearLayout linearLayout = this.layout;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException(TtmlNode.TAG_LAYOUT);
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        ecc eccVar = new ecc();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (DetectType detectType : dataList) {
            Procedure procedureA = ize.a(detectType.getType());
            if (procedureA != null) {
                linkedHashMap.put(procedureA, detectType);
            }
        }
        for (Procedure procedure : this.procedures) {
            DetectType detectType2 = (DetectType) linkedHashMap.get(procedure);
            Context context = this.context;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            int i = com.heytap.health.cervical_vertebra.R$layout.health_cervical_vertebra_item_result_angle;
            LinearLayout linearLayout2 = this.layout;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(TtmlNode.TAG_LAYOUT);
                linearLayout2 = null;
            }
            View viewInflate = layoutInflaterFrom.inflate(i, (ViewGroup) linearLayout2, false);
            TextView textView = (TextView) viewInflate.findViewById(com.heytap.health.cervical_vertebra.R$id.tv_mobility_result_angle_title);
            CSMobilityResultProgressBar cSMobilityResultProgressBar = (CSMobilityResultProgressBar) viewInflate.findViewById(com.heytap.health.cervical_vertebra.R$id.progress_bar_mobility_result);
            Context context2 = this.context;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            cSMobilityResultProgressBar.l(ContextCompat.getColor(context2, com.heytap.health.base.R$color.lib_base_colorBlack), false);
            Context context3 = this.context;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context3 = null;
            }
            cSMobilityResultProgressBar.j(ContextCompat.getColor(context3, com.heytap.health.ui.R$color.black_55alpha), false);
            Context context4 = this.context;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context4 = null;
            }
            cSMobilityResultProgressBar.n(ContextCompat.getColor(context4, com.heytap.health.ui.R$color.black_85alpha), false);
            Context context5 = this.context;
            if (context5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context5 = null;
            }
            Integer numValueOf = Integer.valueOf(ContextCompat.getColor(context5, com.heytap.health.cervical_vertebra.R$color.health_cs_weight_light));
            Context context6 = this.context;
            if (context6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context6 = null;
            }
            cSMobilityResultProgressBar.k(CollectionsKt.listOf((Object[]) new Integer[]{numValueOf, Integer.valueOf(ContextCompat.getColor(context6, com.heytap.health.cervical_vertebra.R$color.health_cs_weight_good)), Integer.valueOf(Color.parseColor("#3399FF"))}), false);
            cSMobilityResultProgressBar.o(CollectionsKt.listOf((Object[]) new Integer[]{0, Integer.valueOf(eccVar.f(procedure)), Integer.valueOf(eccVar.e(procedure)), 90}), false);
            if (detectType2 != null) {
                sbc sbcVar = sbc.a;
                Context context7 = this.context;
                if (context7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context7 = null;
                }
                textView.setText(sbcVar.b(procedure, context7) + "  " + detectType2.getAngle() + "°");
                cSMobilityResultProgressBar.m((float) detectType2.getAngle(), detectType2.getAngle() + "°", true);
            } else {
                Context context8 = this.context;
                if (context8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context8 = null;
                }
                String string = context8.getString(com.heytap.health.cervical_vertebra.R$string.health_cervical_vertebra_mobility_no_data);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                sbc sbcVar2 = sbc.a;
                Context context9 = this.context;
                if (context9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context9 = null;
                }
                textView.setText(sbcVar2.b(procedure, context9) + "  " + string);
            }
            LinearLayout linearLayout3 = this.layout;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(TtmlNode.TAG_LAYOUT);
                linearLayout3 = null;
            }
            linearLayout3.addView(viewInflate);
        }
    }
}
