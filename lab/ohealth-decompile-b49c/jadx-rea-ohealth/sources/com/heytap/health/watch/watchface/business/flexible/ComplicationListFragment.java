package com.heytap.health.watch.watchface.business.flexible;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.flexible.ComplicationListFragment;
import com.heytap.health.watch.watchface.business.flexible.adapter.ComplicationListAdapter;
import com.heytap.health.watch.watchface.business.flexible.bean.ComplicationSummaryBean;
import com.oplus.aiunit.vision.WidgetConfigItem;
import com.oplus.aiunit.vision.WidgetSupportConfig;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.jl3;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.tbd;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.wqa;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0002$%B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006&"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/ComplicationListFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "Lcom/heytap/health/watch/watchface/business/flexible/adapter/ComplicationListAdapter$b;", "<init>", "()V", "", "h0", "()I", "Landroid/view/View;", "view", "", "initView", "(Landroid/view/View;)V", "initData", "providerId", ExifInterface.GPS_DIRECTION_TRUE, "(I)V", "Lcom/heytap/health/watch/watchface/business/flexible/ComplicationListFragment$b;", "listener", "setListener", "(Lcom/heytap/health/watch/watchface/business/flexible/ComplicationListFragment$b;)V", "", "n", "Lkotlin/Lazy;", "p0", "()Ljava/lang/String;", "mMacAddress", "Lcom/heytap/health/watch/watchface/business/flexible/bean/ComplicationSummaryBean;", "o", "q0", "()Lcom/heytap/health/watch/watchface/business/flexible/bean/ComplicationSummaryBean;", "mSummaryBean", TtmlNode.TAG_P, "Lcom/heytap/health/watch/watchface/business/flexible/ComplicationListFragment$b;", "mListener", "q", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "b", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nComplicationListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComplicationListFragment.kt\ncom/heytap/health/watch/watchface/business/flexible/ComplicationListFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,117:1\n1869#2:118\n1869#2,2:119\n1870#2:121\n*S KotlinDebug\n*F\n+ 1 ComplicationListFragment.kt\ncom/heytap/health/watch/watchface/business/flexible/ComplicationListFragment\n*L\n73#1:118\n78#1:119,2\n73#1:121\n*E\n"})
/* loaded from: classes2.dex */
public final class ComplicationListFragment extends BaseFragment implements ComplicationListAdapter.b {

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int r = 8;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final Lazy mMacAddress = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ml3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ComplicationListFragment.t0(this.i);
        }
    });

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy mSummaryBean = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.nl3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ComplicationListFragment.u0(this.i);
        }
    });

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public b mListener;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/ComplicationListFragment$a;", "", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "Lcom/heytap/health/watch/watchface/business/flexible/bean/ComplicationSummaryBean;", "bean", "Lcom/heytap/health/watch/watchface/business/flexible/ComplicationListFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Lcom/heytap/health/watch/watchface/business/flexible/bean/ComplicationSummaryBean;)Lcom/heytap/health/watch/watchface/business/flexible/ComplicationListFragment;", "TAG", "Ljava/lang/String;", "TAG_MAC_ADDRESS", "TAG_SUMMARY_BEAN", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.watchface.business.flexible.ComplicationListFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ComplicationListFragment a(@NotNull String mac, @NotNull ComplicationSummaryBean bean) {
            Intrinsics.checkNotNullParameter(mac, "mac");
            Intrinsics.checkNotNullParameter(bean, "bean");
            ComplicationListFragment complicationListFragment = new ComplicationListFragment();
            Bundle bundle = new Bundle();
            bundle.putString("tag_mac_address", mac);
            bundle.putSerializable("tag_summary_bean", bean);
            complicationListFragment.setArguments(bundle);
            return complicationListFragment;
        }

        public Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/watch/watchface/business/flexible/ComplicationListFragment$b;", "", "", "slotId", "", "b", "(I)V", "providerId", "", "widgetName", "c", "(IILjava/lang/String;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(II)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        void a(int slotId, int providerId);

        void b(int slotId);

        void c(int slotId, int providerId, @NotNull String widgetName);
    }

    public static final void r0(ComplicationListFragment complicationListFragment, View view) {
        b bVar = complicationListFragment.mListener;
        if (bVar != null) {
            bVar.b(complicationListFragment.q0().getSlotId());
        }
    }

    public static final void s0(RecyclerView recyclerView, ComplicationListFragment complicationListFragment, View view) {
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.heytap.health.watch.watchface.business.flexible.adapter.ComplicationListAdapter");
        jl3 jl3VarT = ((ComplicationListAdapter) adapter).t();
        b bVar = complicationListFragment.mListener;
        if (bVar != null) {
            bVar.c(complicationListFragment.q0().getSlotId(), jl3VarT.getProviderId(), jl3VarT.getWidgetName());
        }
    }

    public static final String t0(ComplicationListFragment complicationListFragment) {
        return complicationListFragment.requireArguments().getString("tag_mac_address", "");
    }

    public static final ComplicationSummaryBean u0(ComplicationListFragment complicationListFragment) {
        Serializable serializable = complicationListFragment.requireArguments().getSerializable("tag_summary_bean");
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.heytap.health.watch.watchface.business.flexible.bean.ComplicationSummaryBean");
        return (ComplicationSummaryBean) serializable;
    }

    @Override // com.heytap.health.watch.watchface.business.flexible.adapter.ComplicationListAdapter.b
    public void T(int providerId) {
        b bVar = this.mListener;
        if (bVar != null) {
            bVar.a(q0().getSlotId(), providerId);
        }
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.watch_face_flexible_fragment_complication_list;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewFindViewById = view.findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = view.findViewById(R$id.tv_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = view.findViewById(R$id.tv_confirm);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        View viewFindViewById4 = view.findViewById(R$id.rv_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        final RecyclerView recyclerView = (RecyclerView) viewFindViewById4;
        ((TextView) viewFindViewById).setText(q0().getSlotName());
        ((TextView) viewFindViewById2).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.kl3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ComplicationListFragment.r0(this.i, view2);
            }
        });
        ((TextView) viewFindViewById3).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ll3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ComplicationListFragment.s0(recyclerView, this, view2);
            }
        });
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        ArrayList arrayList = new ArrayList();
        u51 u51VarK = onp.l().k(p0());
        if (u51VarK == null) {
            hnp.g("ComplicationListFragment", "dataManager == null");
            return;
        }
        for (WidgetSupportConfig widgetSupportConfig : ((tbd) u51VarK).M()) {
            String strA = wqa.a.a(widgetSupportConfig.getTitle());
            if (strA.length() > 0) {
                arrayList.add(new jl3(0, "", strA, true));
            }
            for (WidgetConfigItem widgetConfigItem : widgetSupportConfig.a()) {
                arrayList.add(new jl3(widgetConfigItem.getProviderId(), wqa.a.a(widgetConfigItem.getName()), "", false));
            }
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        recyclerView.setAdapter(new ComplicationListAdapter(contextRequireContext, this, arrayList, q0().getProviderId()));
    }

    public final String p0() {
        Object value = this.mMacAddress.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (String) value;
    }

    public final ComplicationSummaryBean q0() {
        return (ComplicationSummaryBean) this.mSummaryBean.getValue();
    }

    public final void setListener(@NotNull b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mListener = listener;
    }
}
