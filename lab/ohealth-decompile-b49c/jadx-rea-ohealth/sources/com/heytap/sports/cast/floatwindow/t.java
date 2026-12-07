package com.heytap.sports.cast.floatwindow;

import android.view.WindowManager;
import androidx.compose.ui.platform.ComposeView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.FloatWindowDragClampRanges;
import com.oplus.aiunit.vision.FloatWindowExpandPosAnchor;
import com.oplus.aiunit.vision.qz7;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\u001a%\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\u0007\u001a\u00020\u0001*\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a3\u0010\u000e\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;", "", "stage", DBAssessmentRecord.EXTRA, "", "c", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;Ljava/lang/String;Ljava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;Ljava/lang/String;)Ljava/lang/String;", "", "layoutY", "screenY", "dataTop", "strategy", "b", "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;IIILjava/lang/String;)V", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class t {
    @NotNull
    public static final String a(@NotNull SportFloatWindowHelper sportFloatWindowHelper, @NotNull String extra) {
        ComposeView composeView;
        char c;
        int i;
        String string;
        String str;
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Intrinsics.checkNotNullParameter(extra, "extra");
        WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
        ComposeView composeView2 = sportFloatWindowHelper.getComposeView();
        boolean z = composeView2 != null && composeView2.isAttachedToWindow();
        int[] iArr = new int[2];
        if (z && composeView2 != null) {
            composeView2.getLocationOnScreen(iArr);
        }
        Pair<Integer, Integer> pairJ0 = sportFloatWindowHelper.j0();
        if (pairJ0 == null) {
            pairJ0 = TuplesKt.to(0, 0);
        }
        int iIntValue = pairJ0.component1().intValue();
        int iIntValue2 = pairJ0.component2().intValue();
        float f = sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics().density;
        float fM = sportFloatWindowHelper.M();
        Pair<Integer, Integer> pairD = n.d(sportFloatWindowHelper);
        int top = iIntValue2 > 0 ? n.m(sportFloatWindowHelper, iIntValue2, f).getTop() : -1;
        FloatWindowPositionMode floatWindowPositionModeF = n.f(sportFloatWindowHelper);
        Pair<Float, Float> pairI = n.I(sportFloatWindowHelper, floatWindowPositionModeF);
        FloatWindowExpandPosAnchor posTraceExpandAnchor = sportFloatWindowHelper.getPosTraceExpandAnchor();
        if (posTraceExpandAnchor == null || layoutParams == null) {
            composeView = composeView2;
            c = 0;
            i = 1;
            string = "deltaToExpand=n/a";
        } else {
            c = 0;
            int layoutY = layoutParams.y - posTraceExpandAnchor.getLayoutY();
            int screenY = (z ? iArr[1] : -1) - posTraceExpandAnchor.getScreenY();
            i = 1;
            StringBuilder sb = new StringBuilder();
            composeView = composeView2;
            sb.append("deltaToExpandLayoutY=");
            sb.append(layoutY);
            sb.append(",deltaToExpandScreenY=");
            sb.append(screenY);
            string = sb.toString();
        }
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.add("showing=" + sportFloatWindowHelper.Z0());
        listCreateListBuilder.add("desired=" + sportFloatWindowHelper.getDesiredVisible());
        listCreateListBuilder.add("attached=" + z);
        listCreateListBuilder.add("expanded=" + sportFloatWindowHelper.W0().getValue());
        FloatWindowExpandStrategy lastExpandStrategy = sportFloatWindowHelper.getLastExpandStrategy();
        String lastExpandReason = sportFloatWindowHelper.getLastExpandReason();
        StringBuilder sb2 = new StringBuilder();
        boolean z2 = z;
        sb2.append("strategy=");
        sb2.append(lastExpandStrategy);
        sb2.append("/");
        sb2.append(lastExpandReason);
        listCreateListBuilder.add(sb2.toString());
        listCreateListBuilder.add("layout=(" + (layoutParams != null ? Integer.valueOf(layoutParams.x) : null) + Consistents.CONTACT_DOS + (layoutParams != null ? Integer.valueOf(layoutParams.y) : null) + ")");
        listCreateListBuilder.add("screen=(" + (z2 ? iArr[c] : -1) + Consistents.CONTACT_DOS + (z2 ? iArr[i] : -1) + ")");
        int iT = n.T(sportFloatWindowHelper);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("wmScreenTop=");
        sb3.append(iT);
        listCreateListBuilder.add(sb3.toString());
        listCreateListBuilder.add("dataTop=" + n.p(sportFloatWindowHelper, null, i, null));
        listCreateListBuilder.add("offsetY=" + pairD.getSecond());
        listCreateListBuilder.add("forcedTop=" + sportFloatWindowHelper.t0().getValue());
        listCreateListBuilder.add("expandedTopDp=" + sportFloatWindowHelper.s0().getValue());
        listCreateListBuilder.add("ty=" + (composeView != null ? Float.valueOf(composeView.getTranslationY()) : null));
        listCreateListBuilder.add("cachedDelta=" + sportFloatWindowHelper.getCachedLayoutToScreenDeltaPx());
        listCreateListBuilder.add("safeTop=" + top);
        listCreateListBuilder.add("display=" + iIntValue + "x" + iIntValue2);
        StringBuilder sb4 = new StringBuilder();
        sb4.append("scale=");
        sb4.append(fM);
        listCreateListBuilder.add(sb4.toString());
        listCreateListBuilder.add("clamp=" + n.l(sportFloatWindowHelper));
        listCreateListBuilder.add("mode=" + floatWindowPositionModeF);
        listCreateListBuilder.add("ratio=" + pairI);
        if (posTraceExpandAnchor == null) {
            str = AbstractJsonLexerKt.NULL;
        } else {
            str = "layoutY=" + posTraceExpandAnchor.getLayoutY() + ",screenY=" + posTraceExpandAnchor.getScreenY() + ",dataTop=" + posTraceExpandAnchor.getDataTop() + ",ratioY=" + posTraceExpandAnchor.getRatioY() + ",layoutMinus=" + posTraceExpandAnchor.getLayoutMinus() + ",windowY=[" + posTraceExpandAnchor.getMinWindowY() + Consistents.CONTACT_DOS + posTraceExpandAnchor.getMaxWindowY() + "],strategy=" + posTraceExpandAnchor.getStrategy();
        }
        listCreateListBuilder.add("expandAnchor=" + str);
        listCreateListBuilder.add(string);
        listCreateListBuilder.add("expandFields=startLayoutY=" + sportFloatWindowHelper.getExpandStartLayoutY() + ",endLayoutY=" + sportFloatWindowHelper.getExpandEndLayoutY() + ",startWmScreen=" + sportFloatWindowHelper.getExpandStartWmScreenTopPx() + ",anchorDataTop=" + sportFloatWindowHelper.getExpandAnchorDataTopPx());
        if (extra.length() > 0) {
            listCreateListBuilder.add(extra);
        }
        return CollectionsKt.joinToString$default(CollectionsKt.build(listCreateListBuilder), Consistents.SPLIT_DOS, null, null, 0, null, null, 62, null);
    }

    public static final void b(@NotNull SportFloatWindowHelper sportFloatWindowHelper, int i, int i2, int i3, @NotNull String strategy) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Pair<Integer, Integer> pairJ0 = sportFloatWindowHelper.j0();
        if (pairJ0 == null) {
            pairJ0 = TuplesKt.to(0, 0);
        }
        int iIntValue = pairJ0.component1().intValue();
        int iIntValue2 = pairJ0.component2().intValue();
        float f = sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics().density;
        float fM = sportFloatWindowHelper.M();
        Pair<Integer, Integer> pairD = n.d(sportFloatWindowHelper);
        FloatWindowDragClampRanges floatWindowDragClampRangesP1 = (iIntValue <= 0 || iIntValue2 <= 0) ? null : SportFloatWindowHelper.p1(sportFloatWindowHelper, iIntValue, iIntValue2, f, fM, pairD.getSecond().intValue(), n.n(sportFloatWindowHelper, fM, f, pairD.getSecond().intValue()), false, false, null, null, 960, null);
        Pair<Float, Float> pairI = n.I(sportFloatWindowHelper, n.f(sportFloatWindowHelper));
        sportFloatWindowHelper.a2(new FloatWindowExpandPosAnchor(i, i2, i3, pairI != null ? pairI.getSecond() : null, sportFloatWindowHelper.getCachedLayoutToScreenDeltaPx(), floatWindowDragClampRangesP1 != null ? Integer.valueOf(floatWindowDragClampRangesP1.getMinWindowY()) : null, floatWindowDragClampRangesP1 != null ? Integer.valueOf(floatWindowDragClampRangesP1.getMaxWindowY()) : null, strategy));
    }

    public static final void c(@NotNull SportFloatWindowHelper sportFloatWindowHelper, @NotNull String stage, @NotNull String extra) {
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(extra, "extra");
        qz7.a.h(stage, a(sportFloatWindowHelper, extra));
    }

    public static /* synthetic */ void d(SportFloatWindowHelper sportFloatWindowHelper, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        c(sportFloatWindowHelper, str, str2);
    }
}
