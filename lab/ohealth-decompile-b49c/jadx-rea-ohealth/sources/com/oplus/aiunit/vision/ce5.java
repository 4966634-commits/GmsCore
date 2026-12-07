package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.view.ViewCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.homev4.cards.timeline.NodeType;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/oplus/aiunit/vision/ce5;", "Lcom/oplus/aiunit/vision/hhn;", "Lcom/heytap/health/homev4/cards/timeline/NodeType;", "type", "", "startTime", "endTime", "<init>", "(Lcom/heytap/health/homev4/cards/timeline/NodeType;JJ)V", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Lkotlin/Function0;", "", "clickWrapper", "Landroid/view/View;", CmcdData.STREAMING_FORMAT_SS, "(Landroid/content/Context;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function0;)Landroid/view/View;", "iconBg", "", "iconBgRes", "z", "(Landroid/view/View;I)V", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class ce5 extends hhn {
    public /* synthetic */ ce5(NodeType nodeType, long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(nodeType, j, (i & 4) != 0 ? 0L : j2);
    }

    public static final void y(Function0 function0, View view) {
        function0.invoke();
    }

    @Override // com.oplus.aiunit.vision.hhn
    @NotNull
    public View s(@NotNull Context context, @NotNull ViewGroup container, @NotNull final Function0<Unit> clickWrapper) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(clickWrapper, "clickWrapper");
        View viewInflate = LayoutInflater.from(context).inflate(com.heytap.health.home.impl.R$layout.home_card_timeline_item, container, false);
        ImageView imageView = (ImageView) viewInflate.findViewById(com.heytap.health.home.impl.R$id.img_timeline_icon);
        FrameLayout frameLayout = (FrameLayout) viewInflate.findViewById(com.heytap.health.home.impl.R$id.timeline_icon_bg);
        TextView textView = (TextView) viewInflate.findViewById(com.heytap.health.home.impl.R$id.tv_timeline_node_time);
        TextView textView2 = (TextView) viewInflate.findViewById(com.heytap.health.home.impl.R$id.tv_timeline_node_desc);
        if (getIconRes() > 0) {
            imageView.setImageResource(getIconRes());
            if (getType() == NodeType.SPORT) {
                Resources resources = context.getResources();
                TypedValue typedValue = new TypedValue();
                resources.getValue(getIconRes(), typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence != null && StringsKt.endsWith$default(charSequence, (CharSequence) ".xml", false, 2, (Object) null)) {
                    imageView.setColorFilter(ViewCompat.MEASURED_STATE_MASK, PorterDuff.Mode.SRC_IN);
                }
            }
        }
        if (getIconBgRes() > 0) {
            Intrinsics.checkNotNull(frameLayout);
            z(frameLayout, getIconBgRes());
        }
        String strB = yfn.b(getStartTime(), "HH:mm");
        if (getEndTime() > 0) {
            long jD = w45.a.d(System.currentTimeMillis());
            String strB2 = yfn.b(getEndTime(), "HH:mm");
            if (getStartTime() >= jD) {
                strB = strB + "-" + yfn.b(getEndTime(), "HH:mm");
            } else if (getEndTime() >= jD) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                strB = String.format(w0h.j(com.heytap.health.home.impl.R$string.home_tl_node_time_range), Arrays.copyOf(new Object[]{strB, strB2}, 2));
                Intrinsics.checkNotNullExpressionValue(strB, "format(...)");
            } else {
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
                strB = String.format(w0h.j(com.heytap.health.home.impl.R$string.home_tl_node_time_range_yesterday), Arrays.copyOf(new Object[]{strB, strB2}, 2));
                Intrinsics.checkNotNullExpressionValue(strB, "format(...)");
            }
        }
        textView.setText(strB);
        textView2.setText(getDescStr());
        if (p()) {
            Intrinsics.checkNotNull(viewInflate);
            e(context, viewInflate);
        }
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.be5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ce5.y(clickWrapper, view);
            }
        });
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    public final void z(View iconBg, int iconBgRes) {
        int iB = w0h.b(40 + (RangesKt.coerceAtMost((float) Math.floor((getEndTime() - getStartTime()) / 3600000.0f), 24.0f) * 4));
        ViewGroup.LayoutParams layoutParams = iconBg.getLayoutParams();
        layoutParams.height = iB;
        iconBg.setLayoutParams(layoutParams);
        iconBg.setBackgroundResource(iconBgRes);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce5(@NotNull NodeType type, long j, long j2) {
        super(type, j, j2);
        Intrinsics.checkNotNullParameter(type, "type");
    }
}
