package com.heytap.health.homev4.cards.health_setting;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.resposiveui.config.NearUIConfig;
import com.heytap.health.base.resposiveui.config.a;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.home.impl.R$id;
import com.heytap.health.homev4.HomeCardAdapter;
import com.heytap.health.homev4.HomeCardVH;
import com.heytap.health.homev4.cards.health_setting.HealthSettingCardVH;
import com.oplus.aiunit.vision.e09;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.sga;
import com.oplus.aiunit.vision.tx5;
import com.oplus.aiunit.vision.vz8;
import com.oplus.aiunit.vision.wz8;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 I2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001JB'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0010J\r\u0010\u0017\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0010J\u001f\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ%\u0010 \u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J%\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\"\u0010!J\r\u0010#\u001a\u00020\u000e¢\u0006\u0004\b#\u0010\u0010J\u001d\u0010&\u001a\u00020\u000e2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00180$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000eH\u0002¢\u0006\u0004\b(\u0010\u0010J\u000f\u0010)\u001a\u00020\u000eH\u0002¢\u0006\u0004\b)\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010\u0011\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u001c\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00180$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006K"}, d2 = {"Lcom/heytap/health/homev4/cards/health_setting/HealthSettingCardVH;", "Lcom/heytap/health/homev4/HomeCardVH;", "Lcom/heytap/health/homev4/cards/health_setting/HealthSettingCardVM;", "Lcom/oplus/aiunit/vision/sga;", "Landroid/view/View;", "itemView", "Lcom/heytap/health/base/base/BaseFragment;", "fragment", "Lcom/heytap/health/homev4/HomeCardAdapter;", "adapter", "Lcom/oplus/aiunit/vision/wz8;", "healthSettingCard", "<init>", "(Landroid/view/View;Lcom/heytap/health/base/base/BaseFragment;Lcom/heytap/health/homev4/HomeCardAdapter;Lcom/oplus/aiunit/vision/wz8;)V", "", "P", "()V", "viewModel", "", "position", "Q", "(Lcom/heytap/health/homev4/cards/health_setting/HealthSettingCardVM;I)V", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, ExifInterface.LONGITUDE_WEST, "Lcom/oplus/aiunit/vision/vz8;", "bean", "B", "(ILcom/oplus/aiunit/vision/vz8;)V", CmcdData.STREAMING_FORMAT_HLS, "healthSettingBean", "", "isShowButton", "Z", "(ILcom/oplus/aiunit/vision/vz8;Z)V", "X", "U", "", "cardData", "a0", "(Ljava/util/List;)V", "Y", "b0", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/base/base/BaseFragment;", UserInfo.SEX_OTHER, "()Lcom/heytap/health/base/base/BaseFragment;", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/homev4/HomeCardAdapter;", "getAdapter", "()Lcom/heytap/health/homev4/HomeCardAdapter;", "n", "Lcom/oplus/aiunit/vision/wz8;", "Landroidx/recyclerview/widget/RecyclerView;", "o", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", TtmlNode.TAG_P, "Lcom/heytap/health/homev4/cards/health_setting/HealthSettingCardVM;", "Lcom/heytap/health/homev4/cards/health_setting/SettingCardItemAdapter;", "q", "Lcom/heytap/health/homev4/cards/health_setting/SettingCardItemAdapter;", "settingCardItemAdapter", "r", "Ljava/util/List;", "allCardData", "", CmcdData.STREAMING_FORMAT_SS, "J", "refreshTime", "Lcom/oplus/aiunit/vision/tx5;", "t", "Lcom/oplus/aiunit/vision/tx5;", "mDeviceInfoListener", "u", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class HealthSettingCardVH extends HomeCardVH<HealthSettingCardVM> implements sga {
    public static final int v = 8;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final BaseFragment fragment;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final HomeCardAdapter adapter;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final wz8 healthSettingCard;

    /* renamed from: o, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* renamed from: p, reason: from kotlin metadata */
    public HealthSettingCardVM viewModel;

    /* renamed from: q, reason: from kotlin metadata */
    public SettingCardItemAdapter settingCardItemAdapter;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public List<vz8> allCardData;

    /* renamed from: s, reason: from kotlin metadata */
    public long refreshTime;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final tx5 mDeviceInfoListener;

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/heytap/health/homev4/cards/health_setting/HealthSettingCardVH$b", "Lcom/oplus/aiunit/vision/tx5;", "", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "list", "", "q", "(Ljava/util/List;)V", "home_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements tx5 {
        public b() {
        }

        public static final void b(HealthSettingCardVH healthSettingCardVH) {
            healthSettingCardVH.W();
        }

        @Override // com.oplus.aiunit.vision.tx5
        public void q(List<? extends UserDeviceInfo> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            f2b.o("HealthSettingCardVH", "Device info update");
            final HealthSettingCardVH healthSettingCardVH = HealthSettingCardVH.this;
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.a09
                @Override // java.lang.Runnable
                public final void run() {
                    HealthSettingCardVH.b.b(healthSettingCardVH);
                }
            });
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public c(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HealthSettingCardVH(@NotNull View itemView, @NotNull BaseFragment fragment, @NotNull HomeCardAdapter adapter, @NotNull wz8 healthSettingCard) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(healthSettingCard, "healthSettingCard");
        this.fragment = fragment;
        this.adapter = adapter;
        this.healthSettingCard = healthSettingCard;
        this.allCardData = new ArrayList();
        this.mDeviceInfoListener = new b();
    }

    private final void P() {
        if (this.fragment.getActivity() != null) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.fragment), Dispatchers.getIO(), null, new HealthSettingCardVH$initData$1(this, null), 2, null);
        }
    }

    public static final Unit R(HealthSettingCardVH$onBindViewHolder$layoutManager$1 healthSettingCardVH$onBindViewHolder$layoutManager$1, NearUIConfig.Status status) {
        Intrinsics.checkNotNullParameter(status, "status");
        f2b.o("HealthSettingCardVH", "status = " + status);
        if (NearUIConfig.Status.UNFOLD == status) {
            healthSettingCardVH$onBindViewHolder$layoutManager$1.setSpanCount(2);
        } else {
            healthSettingCardVH$onBindViewHolder$layoutManager$1.setSpanCount(1);
        }
        return Unit.INSTANCE;
    }

    public static final Unit S(HealthSettingCardVH healthSettingCardVH, List list) {
        f2b.o("HealthSettingCardVH", "Data size is " + list.size());
        Intrinsics.checkNotNull(list);
        healthSettingCardVH.a0(list);
        return Unit.INSTANCE;
    }

    public static final void T(HealthSettingCardVH healthSettingCardVH) {
        lo4.managerApi.e(healthSettingCardVH.mDeviceInfoListener);
    }

    @Override // com.oplus.aiunit.vision.sga
    public void B(int position, @NotNull vz8 bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        hnh.m("HOME_SP_NAME_SETTING").D(bean.h(), true);
        X(position, this.allCardData.get(position), false);
        this.allCardData.remove(position);
        SettingCardItemAdapter settingCardItemAdapter = this.settingCardItemAdapter;
        if (settingCardItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingCardItemAdapter");
            settingCardItemAdapter = null;
        }
        settingCardItemAdapter.A(this.allCardData);
        b0();
    }

    @NotNull
    /* renamed from: O, reason: from getter */
    public final BaseFragment getFragment() {
        return this.fragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.recyclerview.widget.RecyclerView$LayoutManager, com.heytap.health.homev4.cards.health_setting.HealthSettingCardVH$onBindViewHolder$layoutManager$1] */
    @Override // com.heytap.health.homev4.HomeCardVH
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public void H(@NotNull HealthSettingCardVM viewModel, int position) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        super.H(viewModel, position);
        this.viewModel = viewModel;
        View viewFindViewById = this.itemView.findViewById(R$id.recycler_setting);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewFindViewById;
        final Context context = this.itemView.getContext();
        final ?? r02 = new GridLayoutManager(context) { // from class: com.heytap.health.homev4.cards.health_setting.HealthSettingCardVH$onBindViewHolder$layoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        LiveData<NearUIConfig.Status> liveDataP = a.m(this.itemView.getContext()).p();
        Object context2 = this.itemView.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        liveDataP.observe((LifecycleOwner) context2, new c(new Function1() { // from class: com.oplus.aiunit.vision.xz8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HealthSettingCardVH.R(r02, (NearUIConfig.Status) obj);
            }
        }));
        RecyclerView recyclerView = this.recyclerView;
        SettingCardItemAdapter settingCardItemAdapter = null;
        RecyclerView recyclerView2 = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = 0;
        }
        recyclerView2.setLayoutManager(r02);
        SettingCardItemAdapter settingCardItemAdapter2 = new SettingCardItemAdapter();
        this.settingCardItemAdapter = settingCardItemAdapter2;
        settingCardItemAdapter2.A(this.allCardData);
        SettingCardItemAdapter settingCardItemAdapter3 = this.settingCardItemAdapter;
        if (settingCardItemAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingCardItemAdapter");
            settingCardItemAdapter3 = null;
        }
        settingCardItemAdapter3.C(this);
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        SettingCardItemAdapter settingCardItemAdapter4 = this.settingCardItemAdapter;
        if (settingCardItemAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingCardItemAdapter");
        } else {
            settingCardItemAdapter = settingCardItemAdapter4;
        }
        recyclerView3.setAdapter(settingCardItemAdapter);
        f2b.o("HealthSettingCardVH", "onBindViewHolder");
        MutableLiveData<List<vz8>> mutableLiveDataI = viewModel.i();
        Object context3 = this.itemView.getContext();
        Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        mutableLiveDataI.removeObservers((LifecycleOwner) context3);
        MutableLiveData<List<vz8>> mutableLiveDataI2 = viewModel.i();
        Object context4 = this.itemView.getContext();
        Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        mutableLiveDataI2.observe((LifecycleOwner) context4, new c(new Function1() { // from class: com.oplus.aiunit.vision.yz8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HealthSettingCardVH.S(this.i, (List) obj);
            }
        }));
        P();
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.zz8
            @Override // java.lang.Runnable
            public final void run() {
                HealthSettingCardVH.T(this.i);
            }
        });
    }

    public final void U() {
        lo4.managerApi.t(this.mDeviceInfoListener);
    }

    public final void V() {
        e09.INSTANCE.a().e();
        W();
    }

    public final void W() {
        f2b.o("HealthSettingCardVH", Constants.JsbConstants.METHOD_REFRESH);
        if (System.currentTimeMillis() - this.refreshTime > 1000) {
            this.refreshTime = System.currentTimeMillis();
            P();
        }
    }

    public final void X(int position, @NotNull vz8 healthSettingBean, boolean isShowButton) {
        Intrinsics.checkNotNullParameter(healthSettingBean, "healthSettingBean");
        pqc.a().a("moduleid", Integer.valueOf(G())).a("position1", Integer.valueOf(position + 1)).a("position2", Integer.valueOf(isShowButton ? 2 : 1)).a("element", healthSettingBean.i()).a("home_card_name", "完善健康设置").b();
    }

    public final void Y() {
        int size = this.allCardData.size();
        for (int i = 0; i < size && i < 2; i++) {
            Z(i, this.allCardData.get(i), true);
            Z(i, this.allCardData.get(i), false);
        }
    }

    public final void Z(int position, @NotNull vz8 healthSettingBean, boolean isShowButton) {
        Intrinsics.checkNotNullParameter(healthSettingBean, "healthSettingBean");
        pqc.d().a("moduleid", Integer.valueOf(G())).a("position1", Integer.valueOf(position + 1)).a("position2", Integer.valueOf(isShowButton ? 2 : 1)).a("element", healthSettingBean.i()).a("home_card_name", "完善健康设置").b();
    }

    public final void a0(List<vz8> cardData) {
        this.allCardData.clear();
        this.allCardData.addAll(cardData);
        SettingCardItemAdapter settingCardItemAdapter = this.settingCardItemAdapter;
        if (settingCardItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingCardItemAdapter");
            settingCardItemAdapter = null;
        }
        settingCardItemAdapter.A(this.allCardData);
        b0();
        Y();
    }

    public final void b0() {
        f2b.o("HealthSettingCardVH", "showOrHideCard");
        if (this.allCardData.size() < 1) {
            f2b.o("HealthSettingCardVH", "showOrHideCard size is 0");
            ((TextView) this.itemView.findViewById(R$id.title)).setVisibility(8);
            this.adapter.I(this.healthSettingCard);
        } else {
            f2b.o("HealthSettingCardVH", "showOrHideCard count quantity greater than 0");
            if (!this.adapter.getDataList().contains(this.healthSettingCard)) {
                this.adapter.z(this.healthSettingCard);
            }
            ((TextView) this.itemView.findViewById(R$id.title)).setVisibility(0);
        }
    }

    @Override // com.oplus.aiunit.vision.sga
    public void h(int position, @NotNull vz8 bean) {
        SettingCardItemAdapter settingCardItemAdapter;
        HealthSettingCardVM healthSettingCardVM;
        Intrinsics.checkNotNullParameter(bean, "bean");
        X(position, this.allCardData.get(position), true);
        FragmentActivity activity = this.fragment.getActivity();
        if (activity == null || activity.isDestroyed()) {
            return;
        }
        e09 e09VarA = e09.INSTANCE.a();
        SettingCardItemAdapter settingCardItemAdapter2 = this.settingCardItemAdapter;
        RecyclerView recyclerView = null;
        if (settingCardItemAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingCardItemAdapter");
            settingCardItemAdapter = null;
        } else {
            settingCardItemAdapter = settingCardItemAdapter2;
        }
        HealthSettingCardVM healthSettingCardVM2 = this.viewModel;
        if (healthSettingCardVM2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            healthSettingCardVM = null;
        } else {
            healthSettingCardVM = healthSettingCardVM2;
        }
        BaseActivity baseActivity = (BaseActivity) activity;
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        } else {
            recyclerView = recyclerView2;
        }
        RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
        Intrinsics.checkNotNull(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        e09VarA.g(bean, settingCardItemAdapter, healthSettingCardVM, baseActivity, (SimpleItemAnimator) itemAnimator);
    }
}
