package com.heytap.sporthealth.blib.weiget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.sporthealth.blib.adapter.JVBrecvAdapter;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J7\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/RecycleCardView;", "Landroidx/recyclerview/widget/COUIRecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "Lcom/heytap/sporthealth/blib/weiget/CardViewBean;", "listData", "", TypedValues.CycleType.S_WAVE_OFFSET, "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "viewClickListener", "Lcom/heytap/sporthealth/blib/adapter/JVBrecvAdapter;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/util/List;ILcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)Lcom/heytap/sporthealth/blib/adapter/JVBrecvAdapter;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/sporthealth/blib/adapter/JVBrecvAdapter;", "getVadapter", "()Lcom/heytap/sporthealth/blib/adapter/JVBrecvAdapter;", "setVadapter", "(Lcom/heytap/sporthealth/blib/adapter/JVBrecvAdapter;)V", "vadapter", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecycleCardView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecycleCardView.kt\ncom/heytap/sporthealth/blib/weiget/RecycleCardView\n+ 2 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,79:1\n200#2:80\n*S KotlinDebug\n*F\n+ 1 RecycleCardView.kt\ncom/heytap/sporthealth/blib/weiget/RecycleCardView\n*L\n40#1:80\n*E\n"})
/* loaded from: classes10.dex */
public final class RecycleCardView extends COUIRecyclerView {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public JVBrecvAdapter<CardViewBean> vadapter;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public RecycleCardView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @NotNull
    public final JVBrecvAdapter<CardViewBean> getVadapter() {
        return this.vadapter;
    }

    @NotNull
    public final JVBrecvAdapter<CardViewBean> h(@NotNull List<? extends CardViewBean> listData, int offset, @NotNull OnViewClickListener<CardViewBean> viewClickListener) {
        Intrinsics.checkNotNullParameter(listData, "listData");
        Intrinsics.checkNotNullParameter(viewClickListener, "viewClickListener");
        RecyclerView.ItemDecoration itemDecorationAt = getItemDecorationAt(0);
        if (!(itemDecorationAt instanceof VerticalItemDecoration)) {
            itemDecorationAt = null;
        }
        VerticalItemDecoration verticalItemDecoration = (VerticalItemDecoration) itemDecorationAt;
        if (verticalItemDecoration != null) {
            verticalItemDecoration.a(offset);
        }
        this.vadapter.setmOnViewClickListener(viewClickListener);
        this.vadapter.refreshAllData(listData);
        return this.vadapter;
    }

    public final void setVadapter(@NotNull JVBrecvAdapter<CardViewBean> jVBrecvAdapter) {
        Intrinsics.checkNotNullParameter(jVBrecvAdapter, "<set-?>");
        this.vadapter = jVBrecvAdapter;
    }

    public /* synthetic */ RecycleCardView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RecycleCardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        JVBrecvAdapter<CardViewBean> jVBrecvAdapter = new JVBrecvAdapter<>(new ArrayList());
        this.vadapter = jVBrecvAdapter;
        setAdapter(jVBrecvAdapter);
        setLayoutManager(new LinearLayoutManager(context));
        addItemDecoration(new VerticalItemDecoration(0));
    }
}
