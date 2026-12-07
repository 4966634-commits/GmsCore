package com.heytap.sports.cast.floatwindow;

import android.view.WindowManager;
import androidx.compose.ui.platform.ComposeView;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBAssessmentRecord;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.qz7;
import com.oplus.aiunit.vision.w08;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;", "", "stage", DBAssessmentRecord.EXTRA, "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/sports/cast/floatwindow/SportFloatWindowHelper;Ljava/lang/String;Ljava/lang/String;)V", "sport_cast_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class k {
    public static final void a(@NotNull SportFloatWindowHelper sportFloatWindowHelper, @NotNull String stage, @NotNull String extra) {
        String str;
        ComposeView composeView;
        Intrinsics.checkNotNullParameter(sportFloatWindowHelper, "<this>");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(extra, "extra");
        float f = sportFloatWindowHelper.getWindowContext().getResources().getDisplayMetrics().density;
        float fM = sportFloatWindowHelper.M();
        FloatWindowMode floatWindowModeF = w08.a.f(sportFloatWindowHelper.V0().getValue().booleanValue(), sportFloatWindowHelper.T0().getValue().booleanValue());
        int i = n.i(sportFloatWindowHelper, fM, f);
        int iP = n.p(sportFloatWindowHelper, null, 1, null);
        int[] iArr = new int[2];
        ComposeView composeView2 = sportFloatWindowHelper.getComposeView();
        boolean z = false;
        if (composeView2 != null && composeView2.isAttachedToWindow()) {
            z = true;
        }
        if (z && (composeView = sportFloatWindowHelper.getComposeView()) != null) {
            composeView.getLocationOnScreen(iArr);
        }
        if (extra.length() == 0) {
            str = "";
        } else {
            str = " " + extra;
        }
        qz7 qz7Var = qz7.a;
        Boolean value = sportFloatWindowHelper.W0().getValue();
        FloatWindowExpandStrategy lastExpandStrategy = sportFloatWindowHelper.getLastExpandStrategy();
        String lastExpandReason = sportFloatWindowHelper.getLastExpandReason();
        Integer value2 = sportFloatWindowHelper.L0().getValue();
        WindowManager.LayoutParams layoutParams = sportFloatWindowHelper.getLayoutParams();
        Integer numValueOf = layoutParams != null ? Integer.valueOf(layoutParams.height) : null;
        WindowManager.LayoutParams layoutParams2 = sportFloatWindowHelper.getLayoutParams();
        Integer numValueOf2 = layoutParams2 != null ? Integer.valueOf(layoutParams2.x) : null;
        WindowManager.LayoutParams layoutParams3 = sportFloatWindowHelper.getLayoutParams();
        Integer numValueOf3 = layoutParams3 != null ? Integer.valueOf(layoutParams3.y) : null;
        int iT = n.T(sportFloatWindowHelper);
        int i2 = z ? iArr[1] : -1;
        ComposeView composeView3 = sportFloatWindowHelper.getComposeView();
        Float fValueOf = composeView3 != null ? Float.valueOf(composeView3.getTranslationY()) : null;
        String str2 = str;
        qz7Var.a("snap " + stage + " mode=" + floatWindowModeF + " expanded=" + value + " strategy=" + lastExpandStrategy + "/" + lastExpandReason + " wmDp=" + value2 + " lpH=" + numValueOf + " lp=(" + numValueOf2 + Consistents.CONTACT_DOS + numValueOf3 + ") wmTop=" + iT + " locY=" + i2 + " ty=" + fValueOf + " forcedTop=" + sportFloatWindowHelper.t0().getValue() + " expandedTop=" + sportFloatWindowHelper.s0().getValue() + " dataTop=" + iP + " dataBot=" + (iP + i) + " dataH=" + i + " video=" + sportFloatWindowHelper.getCourseVideoDragBoundsPx() + str2);
    }

    public static /* synthetic */ void b(SportFloatWindowHelper sportFloatWindowHelper, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        a(sportFloatWindowHelper, str, str2);
    }
}
