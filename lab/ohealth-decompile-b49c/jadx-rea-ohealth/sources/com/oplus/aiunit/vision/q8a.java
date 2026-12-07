package com.oplus.aiunit.vision;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.homev4.HomeCardAdapter;
import com.heytap.health.homev4.HomeCardVH;
import com.heytap.health.homev4.cards.insight.InsightViewHolder;
import com.heytap.health.homev4.cards.insight.InsightViewModel;
import com.platform.account.webview.constant.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R$\u0010\u001e\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/q8a;", "Lcom/oplus/aiunit/vision/af9;", "Lcom/heytap/health/homev4/cards/insight/InsightViewModel;", "", "priority", "Lcom/heytap/health/homev4/HomeCardAdapter;", "adapter", "<init>", "(ILcom/heytap/health/homev4/HomeCardAdapter;)V", "f", "()Lcom/heytap/health/homev4/cards/insight/InsightViewModel;", "Landroid/view/ViewGroup;", "parent", "Lcom/heytap/health/homev4/HomeCardVH;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/ViewGroup;)Lcom/heytap/health/homev4/HomeCardVH;", "", "onRefresh", "()V", Constants.JS_ACTION_ON_RESUME, "e", "Lcom/heytap/health/homev4/HomeCardAdapter;", "getAdapter", "()Lcom/heytap/health/homev4/HomeCardAdapter;", "Lcom/heytap/health/homev4/cards/insight/InsightViewHolder;", "Lcom/heytap/health/homev4/cards/insight/InsightViewHolder;", "getMViewHolder", "()Lcom/heytap/health/homev4/cards/insight/InsightViewHolder;", "setMViewHolder", "(Lcom/heytap/health/homev4/cards/insight/InsightViewHolder;)V", "mViewHolder", "g", "Lcom/heytap/health/homev4/cards/insight/InsightViewModel;", "insightViewModel", CmcdData.STREAMING_FORMAT_HLS, "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInsightCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InsightCard.kt\ncom/heytap/health/homev4/cards/insight/InsightCard\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,66:1\n1#2:67\n*E\n"})
/* loaded from: classes10.dex */
public final class q8a extends af9<InsightViewModel> {
    public static final int i = 8;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final HomeCardAdapter adapter;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public InsightViewHolder mViewHolder;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InsightViewModel insightViewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q8a(int i2, @NotNull HomeCardAdapter adapter) {
        super(i2);
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.adapter = adapter;
        this.insightViewModel = InsightViewModel.a;
    }

    @Override // com.oplus.aiunit.vision.xx2
    @NotNull
    public HomeCardVH<InsightViewModel> a(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.mViewHolder == null) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(com.heytap.health.home.impl.R$layout.home_card_insight, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            this.mViewHolder = new InsightViewHolder(viewInflate, this.insightViewModel, this);
        }
        InsightViewHolder insightViewHolder = this.mViewHolder;
        Intrinsics.checkNotNull(insightViewHolder);
        ViewGroup viewGroup = (ViewGroup) insightViewHolder.itemView.getParent();
        if (viewGroup != null) {
            InsightViewHolder insightViewHolder2 = this.mViewHolder;
            Intrinsics.checkNotNull(insightViewHolder2);
            viewGroup.removeView(insightViewHolder2.itemView);
        }
        InsightViewHolder insightViewHolder3 = this.mViewHolder;
        Intrinsics.checkNotNull(insightViewHolder3);
        return insightViewHolder3;
    }

    @Override // com.oplus.aiunit.vision.xx2
    @NotNull
    /* renamed from: f, reason: from getter and merged with bridge method [inline-methods] */
    public InsightViewModel getVm() {
        return this.insightViewModel;
    }

    @Override // com.oplus.aiunit.vision.af9, com.oplus.aiunit.vision.gw2
    public void onRefresh() {
        f2b.o("InsightCard", "onRefresh");
        Integer value = this.insightViewModel.l().getValue();
        this.insightViewModel.l().setValue(Integer.valueOf(value != null ? value.intValue() + 1 : 0));
    }

    @Override // com.oplus.aiunit.vision.af9, com.oplus.aiunit.vision.gw2
    public void onResume() {
        f2b.o("InsightCard", Constants.JS_ACTION_ON_RESUME);
        if (this.insightViewModel.m()) {
            this.insightViewModel.r();
        }
    }
}
