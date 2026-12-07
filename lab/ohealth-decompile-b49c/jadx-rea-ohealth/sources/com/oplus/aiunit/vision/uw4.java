package com.oplus.aiunit.vision;

import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ?\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00042\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001bR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R%\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/oplus/aiunit/vision/uw4;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "", "selected", "", "name", "", "Lcom/heytap/health/core/widget/charts/data/TimeStampedData;", "data", "Lkotlin/Function1;", "", "", "nameUnit", "<init>", "(ZILjava/util/List;Lkotlin/jvm/functions/Function1;)V", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "holder", "position", "", "", "payloads", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "viewClickListener", "", "onBindViewHolder", "(Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;ILjava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "bindLayout", "()I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "e", "()Z", "g", "(Z)V", "j", "I", "c", "k", "Ljava/util/List;", "b", "()Ljava/util/List;", CmcdData.STREAM_TYPE_LIVE, "Lkotlin/jvm/functions/Function1;", "d", "()Lkotlin/jvm/functions/Function1;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStyleConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StyleConfig.kt\ncom/heytap/sports/track/data/DataCurve\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,283:1\n200#2:284\n*S KotlinDebug\n*F\n+ 1 StyleConfig.kt\ncom/heytap/sports/track/data/DataCurve\n*L\n73#1:284\n*E\n"})
/* loaded from: classes7.dex */
public final class uw4 extends JViewBean {

    /* renamed from: i, reason: from kotlin metadata */
    public boolean selected;

    /* renamed from: j, reason: from kotlin metadata */
    public final int name;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final List<TimeStampedData> data;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public final Function1<Float, String> nameUnit;

    public uw4() {
        this(false, 0, null, null, 15, null);
    }

    public static final void f(uw4 uw4Var, OnViewClickListener onViewClickListener, View view) {
        uw4Var.selected = !uw4Var.selected;
        if (onViewClickListener != null) {
            onViewClickListener.onItemClicked(view, uw4Var);
        }
    }

    @NotNull
    public final List<TimeStampedData> b() {
        return this.data;
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return com.heytap.sports.R$layout.track_custom_style_data;
    }

    /* renamed from: c, reason: from getter */
    public final int getName() {
        return this.name;
    }

    @Nullable
    public final Function1<Float, String> d() {
        return this.nameUnit;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    public final void g(boolean z) {
        this.selected = z;
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.IRecvData
    public void onBindViewHolder(@NotNull JViewHolder holder, int position, @Nullable List<Object> payloads, @Nullable final OnViewClickListener<Object> viewClickListener) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.itemView.setSelected(this.selected);
        View view = holder.itemView;
        if (!(view instanceof TextView)) {
            view = null;
        }
        TextView textView = (TextView) view;
        if (textView != null) {
            textView.setText(this.name);
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.tw4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    uw4.f(this.i, viewClickListener, view2);
                }
            });
        }
    }

    public /* synthetic */ uw4(boolean z, int i, List list, Function1 function1, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list, (i2 & 8) != 0 ? null : function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public uw4(boolean z, int i, @NotNull List<? extends TimeStampedData> data, @Nullable Function1<? super Float, String> function1) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.selected = z;
        this.name = i;
        this.data = data;
        this.nameUnit = function1;
    }
}
