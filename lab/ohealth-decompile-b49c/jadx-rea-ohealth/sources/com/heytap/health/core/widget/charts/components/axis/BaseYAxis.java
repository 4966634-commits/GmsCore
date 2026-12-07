package com.heytap.health.core.widget.charts.components.axis;

import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.YAxis;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\n"}, d2 = {"Lcom/heytap/health/core/widget/charts/components/axis/BaseYAxis;", "Lcom/github/mikephil/charting/components/YAxis;", "position", "Lcom/github/mikephil/charting/components/YAxis$AxisDependency;", "<init>", "(Lcom/github/mikephil/charting/components/YAxis$AxisDependency;)V", "getLongestLabel", "", "needsOffset", "", "lib_chart_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseYAxis.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseYAxis.kt\ncom/heytap/health/core/widget/charts/components/axis/BaseYAxis\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,53:1\n1869#2:54\n1999#2,14:55\n1870#2:69\n*S KotlinDebug\n*F\n+ 1 BaseYAxis.kt\ncom/heytap/health/core/widget/charts/components/axis/BaseYAxis\n*L\n33#1:54\n34#1:55,14\n33#1:69\n*E\n"})
/* loaded from: classes10.dex */
public final class BaseYAxis extends YAxis {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseYAxis(@NotNull YAxis.AxisDependency position) {
        super(position);
        Intrinsics.checkNotNullParameter(position, "position");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // com.github.mikephil.charting.components.AxisBase
    @NotNull
    public String getLongestLabel() {
        String str;
        int length = this.mEntries.length;
        String str2 = "";
        for (int i = 0; i < length; i++) {
            String formattedLabel = getFormattedLabel(i);
            if (formattedLabel != null && str2.length() < formattedLabel.length()) {
                str2 = formattedLabel;
            }
        }
        List<LimitLine> limitLines = getLimitLines();
        Intrinsics.checkNotNullExpressionValue(limitLines, "getLimitLines(...)");
        Iterator it = limitLines.iterator();
        while (it.hasNext()) {
            String label = ((LimitLine) it.next()).getLabel();
            Intrinsics.checkNotNullExpressionValue(label, "getLabel(...)");
            Iterator it2 = StringsKt.split$default((CharSequence) label, new String[]{"\n"}, false, 0, 6, (Object) null).iterator();
            if (it2.hasNext()) {
                ?? next = it2.next();
                if (it2.hasNext()) {
                    int length2 = ((String) next).length();
                    do {
                        Object next2 = it2.next();
                        int length3 = ((String) next2).length();
                        next = next;
                        if (length2 < length3) {
                            next = next2;
                            length2 = length3;
                        }
                    } while (it2.hasNext());
                }
                str = next;
            } else {
                str = null;
            }
            String str3 = str;
            if (str3 != null && str3.length() != 0 && str3.length() > str2.length()) {
                str2 = str3;
            }
        }
        return str2;
    }

    @Override // com.github.mikephil.charting.components.YAxis
    public boolean needsOffset() {
        if (isEnabled()) {
            return (isDrawLabelsEnabled() && getLabelPosition() == YAxis.YAxisLabelPosition.OUTSIDE_CHART) || getLimitLines().size() > 0;
        }
        return false;
    }
}
