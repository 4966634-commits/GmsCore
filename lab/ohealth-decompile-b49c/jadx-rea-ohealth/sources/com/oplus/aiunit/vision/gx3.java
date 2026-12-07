package com.oplus.aiunit.vision;

import android.view.View;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.tips.def.COUIDefaultTopTips;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.weiget.CardItem;
import com.heytap.sporthealth.blib.weiget.CardViewBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J?\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00022\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010 R(\u0010'\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/oplus/aiunit/vision/gx3;", "Lcom/heytap/sporthealth/blib/weiget/CardViewBean;", "", "btStatus", "", IDeviceEvent.FLAG_MAC, "<init>", "(ILjava/lang/String;)V", "Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;", "holder", "position", "", "", "payloads", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "viewClickListener", "", "onBindViewHolder", "(Lcom/heytap/sporthealth/blib/adapter/holder/JViewHolder;ILjava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "bindLayout", "()I", "j", "k", "", "connecting", CmcdData.STREAMING_FORMAT_HLS, "(Z)I", CmcdData.STREAM_TYPE_LIVE, "I", "getBtStatus", CmcdData.OBJECT_TYPE_MANIFEST, "(I)V", "Ljava/lang/String;", "Lcom/heytap/sporthealth/blib/weiget/CardItem;", "value", "c", "()Lcom/heytap/sporthealth/blib/weiget/CardItem;", "e", "(Lcom/heytap/sporthealth/blib/weiget/CardItem;)V", "clickedItem", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class gx3 extends CardViewBean {

    /* renamed from: l, reason: from kotlin metadata */
    public int btStatus;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public final String mac;

    public gx3(int i, @Nullable String str) {
        super(new ArrayList());
        this.btStatus = i;
        this.mac = str;
    }

    public static final int i(boolean z, uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return (!applyInfo.G7() || applyInfo.j8()) ? z ? com.heytap.health.settings.R$string.settings_watch_more_settings_bt_connecting : com.heytap.health.settings.R$string.settings_watch_more_settings_bt_disconnected : z ? com.heytap.health.band.R$string.band_settings_watch_more_settings_bt_connecting : com.heytap.health.band.R$string.band_settings_watch_more_settings_bt_disconnected;
    }

    public static final void l(OnViewClickListener onViewClickListener, gx3 gx3Var, View view) {
        dxg.f("630108");
        if (onViewClickListener != null) {
            onViewClickListener.onItemClicked(view, gx3Var);
        }
    }

    @Override // com.heytap.sporthealth.blib.weiget.CardViewBean, com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return com.heytap.health.settings.R$layout.settings_watch_more_settings_item_bt_tips;
    }

    @Override // com.heytap.sporthealth.blib.weiget.CardViewBean
    @Nullable
    /* renamed from: c */
    public CardItem getClickedItem() {
        return new w26(0, 0, null, null, 12, null);
    }

    @Override // com.heytap.sporthealth.blib.weiget.CardViewBean
    public void e(@Nullable CardItem cardItem) {
    }

    public final int h(final boolean connecting) {
        return ((Number) ur5.d(this.mac).a(new Function1() { // from class: com.oplus.aiunit.vision.fx3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(gx3.i(connecting, (uv5) obj));
            }
        })).intValue();
    }

    public final int j() {
        return h(true);
    }

    public final int k() {
        return h(false);
    }

    public final void m(int i) {
        this.btStatus = i;
    }

    @Override // com.heytap.sporthealth.blib.weiget.CardViewBean, com.heytap.sporthealth.blib.adapter.face.IRecvData
    public void onBindViewHolder(@NotNull JViewHolder holder, int position, @Nullable List<Object> payloads, @Nullable final OnViewClickListener<Object> viewClickListener) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        COUIDefaultTopTips cOUIDefaultTopTips = (COUIDefaultTopTips) holder.getView(com.heytap.health.settings.R$id.top_tips_bt_status);
        cOUIDefaultTopTips.setBackground(ContextCompat.getDrawable(cOUIDefaultTopTips.getContext(), com.heytap.health.settings.R$drawable.settings_device_bg_radius));
        cOUIDefaultTopTips.setStartIcon(ContextCompat.getDrawable(cOUIDefaultTopTips.getContext(), com.heytap.health.settings.R$drawable.settings_watch_more_settings_bt_disconnect));
        cOUIDefaultTopTips.setCloseDrawable(ContextCompat.getDrawable(cOUIDefaultTopTips.getContext(), com.heytap.health.settings.R$drawable.settings_toptips_next));
        cOUIDefaultTopTips.setPositiveButton(null);
        cOUIDefaultTopTips.setNegativeButton(null);
        if (UserDeviceInfo.isConnecteding(this.btStatus)) {
            cOUIDefaultTopTips.setTipsText(xt7.f(j()));
            cOUIDefaultTopTips.setOnClickListener(null);
            cOUIDefaultTopTips.setCloseBtnListener(null);
            return;
        }
        cOUIDefaultTopTips.setTipsText(xt7.f(k()));
        dxg.f("630107");
        if (!UserDeviceInfo.isDisconnectedByOppo(this.btStatus)) {
            cOUIDefaultTopTips.setOnClickListener(null);
            cOUIDefaultTopTips.setCloseBtnListener(null);
        } else {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ex3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    gx3.l(viewClickListener, this, view);
                }
            };
            cOUIDefaultTopTips.setOnClickListener(onClickListener);
            cOUIDefaultTopTips.setCloseBtnListener(onClickListener);
        }
    }
}
