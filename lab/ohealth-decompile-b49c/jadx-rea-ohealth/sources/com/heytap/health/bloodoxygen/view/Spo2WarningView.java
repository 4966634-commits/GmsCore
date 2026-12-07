package com.heytap.health.bloodoxygen.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.databaseengine.model.Spo2Warning;
import com.heytap.health.bloodoxygen.R$id;
import com.heytap.health.bloodoxygen.R$layout;
import com.heytap.health.bloodoxygen.adapter.Spo2WarningAdapter;
import com.heytap.health.healthbase.ability.base.DevicesAbilityEnum;
import com.oplus.aiunit.vision.p76;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u0000 02\u00020\u0001:\u0001\u0013B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ#\u0010\u0011\u001a\u00020\u00102\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\bR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001c\u0010'\u001a\b\u0012\u0004\u0012\u00020\r0$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00061"}, d2 = {"Lcom/heytap/health/bloodoxygen/view/Spo2WarningView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lcom/heytap/databaseengine/model/Spo2Warning;", "data", "type", "", "c", "(Ljava/util/List;I)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/widget/LinearLayout;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/LinearLayout;", "rootView", "Landroid/widget/TextView;", "j", "Landroid/widget/TextView;", "tvNoRecord", "Landroidx/recyclerview/widget/RecyclerView;", "k", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/heytap/health/bloodoxygen/adapter/Spo2WarningAdapter;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/bloodoxygen/adapter/Spo2WarningAdapter;", "adapter", "", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/util/List;", "dataList", "", "n", "Z", "b", "()Z", "setSupportSpo2Warning", "(Z)V", "isSupportSpo2Warning", "o", "blood_oxygen_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class Spo2WarningView extends FrameLayout {

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public LinearLayout rootView;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public TextView tvNoRecord;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public RecyclerView recyclerView;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public Spo2WarningAdapter adapter;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public List<Spo2Warning> dataList;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean isSupportSpo2Warning;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Spo2WarningView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dataList = new ArrayList();
        a(context, null);
    }

    public final void a(final Context context, AttributeSet attrs) {
        this.isSupportSpo2Warning = new p76().o(DevicesAbilityEnum.SPO2_WARNING);
        View.inflate(context, R$layout.health_spo2_warning_view, this);
        this.rootView = (LinearLayout) findViewById(R$id.rootView);
        this.tvNoRecord = (TextView) findViewById(R$id.tv_no_record);
        this.recyclerView = (RecyclerView) findViewById(R$id.recyclerView);
        this.adapter = new Spo2WarningAdapter(context, this.dataList);
        RecyclerView recyclerView = this.recyclerView;
        Intrinsics.checkNotNull(recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.heytap.health.bloodoxygen.view.Spo2WarningView$initView$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        });
        RecyclerView recyclerView2 = this.recyclerView;
        Intrinsics.checkNotNull(recyclerView2);
        recyclerView2.setAdapter(this.adapter);
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsSupportSpo2Warning() {
        return this.isSupportSpo2Warning;
    }

    public final void c(@NotNull List<? extends Spo2Warning> data, int type) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.dataList.clear();
        this.dataList.addAll(data);
        if (this.dataList.isEmpty()) {
            if (!this.isSupportSpo2Warning) {
                setVisibility(8);
                return;
            }
            setVisibility(0);
            TextView textView = this.tvNoRecord;
            Intrinsics.checkNotNull(textView);
            textView.setVisibility(0);
            RecyclerView recyclerView = this.recyclerView;
            Intrinsics.checkNotNull(recyclerView);
            recyclerView.setVisibility(8);
            return;
        }
        setVisibility(0);
        TextView textView2 = this.tvNoRecord;
        Intrinsics.checkNotNull(textView2);
        textView2.setVisibility(8);
        RecyclerView recyclerView2 = this.recyclerView;
        Intrinsics.checkNotNull(recyclerView2);
        recyclerView2.setVisibility(0);
        Spo2WarningAdapter spo2WarningAdapter = this.adapter;
        Intrinsics.checkNotNull(spo2WarningAdapter);
        spo2WarningAdapter.y(type);
        Spo2WarningAdapter spo2WarningAdapter2 = this.adapter;
        Intrinsics.checkNotNull(spo2WarningAdapter2);
        spo2WarningAdapter2.notifyDataSetChanged();
    }

    public final void setSupportSpo2Warning(boolean z) {
        this.isSupportSpo2Warning = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Spo2WarningView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dataList = new ArrayList();
        a(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Spo2WarningView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.dataList = new ArrayList();
        a(context, attributeSet);
    }
}
