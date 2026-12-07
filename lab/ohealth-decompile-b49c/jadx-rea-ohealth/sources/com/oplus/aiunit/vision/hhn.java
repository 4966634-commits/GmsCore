package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.homev4.cards.timeline.NodeType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0011\b'\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R!\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00000&8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R'\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010,8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010(\u001a\u0004\b-\u0010.R\"\u00105\u001a\u00020\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u001b\"\u0004\b3\u00104R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010@\u001a\u0002068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00108\u001a\u0004\b>\u0010:\"\u0004\b?\u0010<R(\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/oplus/aiunit/vision/hhn;", "", "Lcom/heytap/health/homev4/cards/timeline/NodeType;", "type", "", "startTime", "endTime", "<init>", "(Lcom/heytap/health/homev4/cards/timeline/NodeType;JJ)V", "", TtmlNode.TAG_P, "()Z", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Lkotlin/Function0;", "", "clickWrapper", "Landroid/view/View;", CmcdData.STREAMING_FORMAT_SS, "(Landroid/content/Context;Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function0;)Landroid/view/View;", "view", "e", "(Landroid/content/Context;Landroid/view/View;)V", "", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/homev4/cards/timeline/NodeType;", "o", "()Lcom/heytap/health/homev4/cards/timeline/NodeType;", "b", "J", "n", "()J", "c", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", "d", "Lkotlin/Lazy;", CmcdData.STREAM_TYPE_LIVE, "()Ljava/util/List;", "nextNodes", "", "getExtraData", "()Ljava/util/Map;", "extraData", "f", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "t", "(Ljava/lang/String;)V", "descStr", "", "g", "I", "k", "()I", "v", "(I)V", "iconRes", "j", "u", "iconBgRes", "Lkotlin/jvm/functions/Function0;", CmcdData.OBJECT_TYPE_MANIFEST, "()Lkotlin/jvm/functions/Function0;", "w", "(Lkotlin/jvm/functions/Function0;)V", "onClick", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class hhn {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final NodeType type;

    /* renamed from: b, reason: from kotlin metadata */
    public final long startTime;

    /* renamed from: c, reason: from kotlin metadata */
    public final long endTime;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Lazy nextNodes;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy extraData;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public String descStr;

    /* renamed from: g, reason: from kotlin metadata */
    public int iconRes;

    /* renamed from: h, reason: from kotlin metadata */
    public int iconBgRes;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> onClick;

    public hhn(@NotNull NodeType type, long j, long j2) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.startTime = j;
        this.endTime = j2;
        this.nextNodes = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.dhn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return hhn.q();
            }
        });
        this.extraData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ehn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return hhn.g();
            }
        });
        this.descStr = "";
        this.iconRes = -1;
        this.iconBgRes = -1;
        this.onClick = new Function0() { // from class: com.oplus.aiunit.vision.fhn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return hhn.r();
            }
        };
    }

    public static final void f(hhn hhnVar, View view) {
        hhnVar.onClick.invoke();
    }

    public static final Map g() {
        return new LinkedHashMap();
    }

    public static final List q() {
        return new ArrayList();
    }

    public static final Unit r() {
        return Unit.INSTANCE;
    }

    public final void e(@NotNull Context context, @NotNull View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(com.heytap.health.home.impl.R$id.ll_timeline_interval_container);
        for (final hhn hhnVar : CollectionsKt.asReversedMutable(l())) {
            View viewInflate = layoutInflaterFrom.inflate(com.heytap.health.home.impl.R$layout.home_card_timeline_interval_item, (ViewGroup) linearLayout, false);
            ((TextView) viewInflate.findViewById(com.heytap.health.home.impl.R$id.tv_timeline_interval_item_desc)).setText(hhnVar.descStr);
            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ghn
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    hhn.f(this.i, view2);
                }
            });
            linearLayout.addView(viewInflate);
        }
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getDescStr() {
        return this.descStr;
    }

    /* renamed from: i, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    /* renamed from: j, reason: from getter */
    public final int getIconBgRes() {
        return this.iconBgRes;
    }

    /* renamed from: k, reason: from getter */
    public final int getIconRes() {
        return this.iconRes;
    }

    @NotNull
    public final List<hhn> l() {
        return (List) this.nextNodes.getValue();
    }

    @NotNull
    public final Function0<Unit> m() {
        return this.onClick;
    }

    /* renamed from: n, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final NodeType getType() {
        return this.type;
    }

    public final boolean p() {
        return !l().isEmpty();
    }

    @NotNull
    public abstract View s(@NotNull Context context, @NotNull ViewGroup container, @NotNull Function0<Unit> clickWrapper);

    public final void t(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.descStr = str;
    }

    @NotNull
    public String toString() {
        return "TimelineNode{startTime:" + this.startTime + ", endTime:" + this.endTime + ", descStr:" + this.descStr + "}";
    }

    public final void u(int i) {
        this.iconBgRes = i;
    }

    public final void v(int i) {
        this.iconRes = i;
    }

    public final void w(@NotNull Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.onClick = function0;
    }
}
