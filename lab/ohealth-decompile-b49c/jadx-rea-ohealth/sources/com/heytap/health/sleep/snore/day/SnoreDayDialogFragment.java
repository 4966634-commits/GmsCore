package com.heytap.health.sleep.snore.day;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.heytap.health.health_base.R$style;
import com.heytap.health.sleep.R$id;
import com.heytap.health.sleep.R$layout;
import com.oplus.aiunit.vision.quj;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/heytap/health/sleep/snore/day/SnoreDayDialogFragment;", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "<init>", "()V", "initView", "", "panelView", "Landroid/view/View;", "sleep_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSnoreDayDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnoreDayDialogFragment.kt\ncom/heytap/health/sleep/snore/day/SnoreDayDialogFragment\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,44:1\n106#2:45\n78#2,22:46\n106#2:68\n78#2,22:69\n106#2:91\n78#2,22:92\n106#2:114\n78#2,22:115\n*S KotlinDebug\n*F\n+ 1 SnoreDayDialogFragment.kt\ncom/heytap/health/sleep/snore/day/SnoreDayDialogFragment\n*L\n26#1:45\n26#1:46,22\n30#1:68\n30#1:69,22\n34#1:91\n34#1:92,22\n38#1:114\n38#1:115,22\n*E\n"})
/* loaded from: classes11.dex */
public final class SnoreDayDialogFragment extends COUIPanelFragment {
    public static final int $stable = 8;

    @Override // com.coui.appcompat.panel.COUIPanelFragment
    public void initView(@Nullable View panelView) {
        super.initView(panelView);
        if (panelView != null) {
            View viewInflate = LayoutInflater.from(panelView.getContext()).inflate(R$layout.health_sleep_snore_risk_bubble_tips_dialog2, (ViewGroup) null, false);
            TextView textView = (TextView) viewInflate.findViewById(R$id.tv_risk_level1);
            TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_risk_level2);
            TextView textView3 = (TextView) viewInflate.findViewById(R$id.tv_risk_level3);
            TextView textView4 = (TextView) viewInflate.findViewById(R$id.tv_risk_level4);
            quj qujVar = quj.a;
            String string = textView.getText().toString();
            int length = string.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare((int) string.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            textView.setText(qujVar.a(string.subSequence(i, length + 1).toString(), "：", 14, R$style.health_font_bold_style));
            quj qujVar2 = quj.a;
            String string2 = textView2.getText().toString();
            int length2 = string2.length() - 1;
            int i2 = 0;
            boolean z3 = false;
            while (i2 <= length2) {
                boolean z4 = Intrinsics.compare((int) string2.charAt(!z3 ? i2 : length2), 32) <= 0;
                if (z3) {
                    if (!z4) {
                        break;
                    } else {
                        length2--;
                    }
                } else if (z4) {
                    i2++;
                } else {
                    z3 = true;
                }
            }
            textView2.setText(qujVar2.a(string2.subSequence(i2, length2 + 1).toString(), "：", 14, R$style.health_font_bold_style));
            quj qujVar3 = quj.a;
            String string3 = textView3.getText().toString();
            int length3 = string3.length() - 1;
            int i3 = 0;
            boolean z5 = false;
            while (i3 <= length3) {
                boolean z6 = Intrinsics.compare((int) string3.charAt(!z5 ? i3 : length3), 32) <= 0;
                if (z5) {
                    if (!z6) {
                        break;
                    } else {
                        length3--;
                    }
                } else if (z6) {
                    i3++;
                } else {
                    z5 = true;
                }
            }
            textView3.setText(qujVar3.a(string3.subSequence(i3, length3 + 1).toString(), "：", 14, R$style.health_font_bold_style));
            quj qujVar4 = quj.a;
            String string4 = textView4.getText().toString();
            int length4 = string4.length() - 1;
            int i4 = 0;
            boolean z7 = false;
            while (i4 <= length4) {
                boolean z8 = Intrinsics.compare((int) string4.charAt(!z7 ? i4 : length4), 32) <= 0;
                if (z7) {
                    if (!z8) {
                        break;
                    } else {
                        length4--;
                    }
                } else if (z8) {
                    i4++;
                } else {
                    z7 = true;
                }
            }
            textView4.setText(qujVar4.a(string4.subSequence(i4, length4 + 1).toString(), "：", 14, R$style.health_font_bold_style));
            View contentView = getContentView();
            ViewGroup viewGroup = contentView instanceof ViewGroup ? (ViewGroup) contentView : null;
            if (viewGroup != null) {
                viewGroup.addView(viewInflate);
            }
        }
    }
}
