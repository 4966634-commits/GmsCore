package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.homev4.HomeCardAdapter;
import com.heytap.health.homev4.HomeCardVH;
import com.heytap.health.homev4.cards.health_setting.HealthSettingCardVH;
import com.heytap.health.homev4.cards.health_setting.HealthSettingCardVM;
import com.platform.account.webview.constant.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001a\u00102\u001a\u00020-8\u0006X\u0086D¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00063"}, d2 = {"Lcom/oplus/aiunit/vision/wz8;", "Lcom/oplus/aiunit/vision/af9;", "Lcom/heytap/health/homev4/cards/health_setting/HealthSettingCardVM;", "", "priority", "Lcom/heytap/health/base/base/BaseFragment;", "fragment", "Lcom/heytap/health/homev4/HomeCardAdapter;", "adapter", "<init>", "(ILcom/heytap/health/base/base/BaseFragment;Lcom/heytap/health/homev4/HomeCardAdapter;)V", "f", "()Lcom/heytap/health/homev4/cards/health_setting/HealthSettingCardVM;", "Landroid/view/ViewGroup;", "parent", "Lcom/heytap/health/homev4/HomeCardVH;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/view/ViewGroup;)Lcom/heytap/health/homev4/HomeCardVH;", "", Constants.JS_ACTION_ON_RESUME, "()V", "onRefresh", "onDestroy", "e", "Lcom/heytap/health/base/base/BaseFragment;", "getFragment", "()Lcom/heytap/health/base/base/BaseFragment;", "Lcom/heytap/health/homev4/HomeCardAdapter;", "getAdapter", "()Lcom/heytap/health/homev4/HomeCardAdapter;", "g", "Lcom/heytap/health/homev4/cards/health_setting/HealthSettingCardVM;", "healthSettingCardVM", "Lcom/heytap/health/homev4/cards/health_setting/HealthSettingCardVH;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/health/homev4/cards/health_setting/HealthSettingCardVH;", "healthSettingCardVH", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Z", "getInits", "()Z", "setInits", "(Z)V", "inits", "", "j", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class wz8 extends af9<HealthSettingCardVM> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final BaseFragment fragment;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final HomeCardAdapter adapter;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public HealthSettingCardVM healthSettingCardVM;

    /* renamed from: h, reason: from kotlin metadata */
    public HealthSettingCardVH healthSettingCardVH;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean inits;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz8(int i, @NotNull BaseFragment fragment, @NotNull HomeCardAdapter adapter) {
        super(i);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.fragment = fragment;
        this.adapter = adapter;
        this.healthSettingCardVM = new HealthSettingCardVM();
        this.TAG = "HealthSettingCard";
    }

    @Override // com.oplus.aiunit.vision.xx2
    @NotNull
    public HomeCardVH<HealthSettingCardVM> a(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.healthSettingCardVH == null) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(com.heytap.health.home.impl.R$layout.home_card_health_setting, parent, false);
            Intrinsics.checkNotNull(viewInflate);
            this.healthSettingCardVH = new HealthSettingCardVH(viewInflate, this.fragment, this.adapter, this);
            this.inits = true;
        }
        HealthSettingCardVH healthSettingCardVH = this.healthSettingCardVH;
        if (healthSettingCardVH == null) {
            Intrinsics.throwUninitializedPropertyAccessException("healthSettingCardVH");
            healthSettingCardVH = null;
        }
        ViewGroup viewGroup = (ViewGroup) healthSettingCardVH.itemView.getParent();
        if (viewGroup != null) {
            HealthSettingCardVH healthSettingCardVH2 = this.healthSettingCardVH;
            if (healthSettingCardVH2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("healthSettingCardVH");
                healthSettingCardVH2 = null;
            }
            viewGroup.removeView(healthSettingCardVH2.itemView);
        }
        HealthSettingCardVH healthSettingCardVH3 = this.healthSettingCardVH;
        if (healthSettingCardVH3 != null) {
            return healthSettingCardVH3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("healthSettingCardVH");
        return null;
    }

    @Override // com.oplus.aiunit.vision.xx2
    @NotNull
    /* renamed from: f, reason: from getter and merged with bridge method [inline-methods] */
    public HealthSettingCardVM getVm() {
        return this.healthSettingCardVM;
    }

    @Override // com.oplus.aiunit.vision.af9, com.oplus.aiunit.vision.gw2
    public void onDestroy() {
        HealthSettingCardVH healthSettingCardVH = this.healthSettingCardVH;
        if (healthSettingCardVH != null) {
            if (healthSettingCardVH == null) {
                Intrinsics.throwUninitializedPropertyAccessException("healthSettingCardVH");
                healthSettingCardVH = null;
            }
            healthSettingCardVH.U();
        }
        super.onDestroy();
    }

    @Override // com.oplus.aiunit.vision.af9, com.oplus.aiunit.vision.gw2
    public void onRefresh() {
        super.onRefresh();
        HealthSettingCardVH healthSettingCardVH = this.healthSettingCardVH;
        if (healthSettingCardVH != null) {
            if (healthSettingCardVH == null) {
                Intrinsics.throwUninitializedPropertyAccessException("healthSettingCardVH");
                healthSettingCardVH = null;
            }
            healthSettingCardVH.W();
        }
    }

    @Override // com.oplus.aiunit.vision.af9, com.oplus.aiunit.vision.gw2
    @SuppressLint({"NotifyDataSetChanged"})
    public void onResume() {
        super.onResume();
        HealthSettingCardVH healthSettingCardVH = this.healthSettingCardVH;
        if (healthSettingCardVH != null) {
            if (healthSettingCardVH == null) {
                Intrinsics.throwUninitializedPropertyAccessException("healthSettingCardVH");
                healthSettingCardVH = null;
            }
            healthSettingCardVH.V();
        }
    }
}
