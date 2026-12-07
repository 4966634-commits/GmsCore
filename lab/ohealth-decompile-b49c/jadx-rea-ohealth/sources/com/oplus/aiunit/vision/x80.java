package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.base.BaseViewSizeControl;
import com.heytap.sports.record.stat.card.AllSportModeStatChartCardKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001+B'\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J#\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/vision/x80;", "Lcom/heytap/health/base/view/recyclercard/a;", "Lcom/heytap/health/base/base/BaseViewSizeControl;", "viewSizeControl", "Lcom/oplus/aiunit/vision/v80;", "data", "Landroidx/compose/runtime/MutableState;", "", "defaultGroupByIndex", "<init>", "(Lcom/heytap/health/base/base/BaseViewSizeControl;Lcom/oplus/aiunit/vision/v80;Landroidx/compose/runtime/MutableState;)V", "e", "()I", "b", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()V", "g", "Landroid/content/Context;", "context", "Landroid/view/View;", "cardView", "k", "(Landroid/content/Context;Landroid/view/View;)V", "o", "Lcom/heytap/health/base/base/BaseViewSizeControl;", "getViewSizeControl", "()Lcom/heytap/health/base/base/BaseViewSizeControl;", "setViewSizeControl", "(Lcom/heytap/health/base/base/BaseViewSizeControl;)V", TtmlNode.TAG_P, "Lcom/oplus/aiunit/vision/v80;", "getData", "()Lcom/oplus/aiunit/vision/v80;", "q", "Landroidx/compose/runtime/MutableState;", "getDefaultGroupByIndex", "()Landroidx/compose/runtime/MutableState;", "Landroidx/compose/ui/platform/ComposeView;", "r", "Landroidx/compose/ui/platform/ComposeView;", "composeView", CmcdData.STREAMING_FORMAT_SS, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class x80 extends com.heytap.health.base.view.recyclercard.a {
    public static final int t = 8;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public BaseViewSizeControl viewSizeControl;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final AllSportModeChatBean data;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableState<Integer> defaultGroupByIndex;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public ComposeView composeView;

    public x80(@Nullable BaseViewSizeControl baseViewSizeControl, @NotNull AllSportModeChatBean data, @NotNull MutableState<Integer> defaultGroupByIndex) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(defaultGroupByIndex, "defaultGroupByIndex");
        this.viewSizeControl = baseViewSizeControl;
        this.data = data;
        this.defaultGroupByIndex = defaultGroupByIndex;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit o(x80 x80Var, Composer composer, int i) throws Resources.NotFoundException {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(700257906, i, -1, "com.heytap.sports.record.stat.card.AllSportModeStatChartCard.renderView.<anonymous>.<anonymous> (AllSportModeStatChartCard.kt:126)");
            }
            AllSportModeStatChartCardKt.w(x80Var.data, x80Var.defaultGroupByIndex, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int b() {
        return 1;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public int e() {
        return com.heytap.sports.R$layout.sports_activity_record_details_compose_common_root;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void g() {
        super.g();
        this.composeView = null;
        this.viewSizeControl = null;
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void i() {
        super.i();
        f2b.c("AllSportModeStatChartCard", "onShow()");
        ComposeView composeView = this.composeView;
        if (composeView == null || this.viewSizeControl == null) {
            return;
        }
        Intrinsics.checkNotNull(composeView);
        ViewParent parent = composeView.getParent();
        ComposeView composeView2 = this.composeView;
        Intrinsics.checkNotNull(composeView2);
        f2b.c("AllSportModeStatChartCard", "parent = " + parent + ";  layoutParam = " + composeView2.getLayoutParams());
        ComposeView composeView3 = this.composeView;
        Intrinsics.checkNotNull(composeView3);
        ViewParent parent2 = composeView3.getParent();
        ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup != null) {
            f2b.c("AllSportModeStatChartCard", "parent.parent = " + viewGroup.getParent() + "; layoutParam = " + viewGroup.getLayoutParams());
            viewGroup.setBackgroundResource(com.heytap.health.base.R$color.lib_base_card_white_bg);
            rlo.e(this.viewSizeControl, viewGroup);
        }
    }

    @Override // com.heytap.health.base.view.recyclercard.a
    public void k(@Nullable Context context, @Nullable View cardView) {
        ComposeView composeView;
        super.k(context, cardView);
        if (cardView == null || (composeView = (ComposeView) cardView.findViewById(com.heytap.sports.R$id.compose_view)) == null) {
            return;
        }
        this.composeView = composeView;
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(700257906, true, new Function2() { // from class: com.oplus.aiunit.vision.w80
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return x80.o(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }
}
