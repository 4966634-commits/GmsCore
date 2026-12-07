package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.reddot.COUIHintRedDot;
import com.google.android.libraries.wear.companion.watchfaces.FavoriteWatchFace;
import com.google.android.libraries.wear.companion.watchfaces.WatchFace;
import com.heytap.health.watch.watchface.R$color;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$plurals;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.WidgetsEditActivity;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch.watchface.view.WfPreviewImageView;
import com.heytap.wearable.support.watchface.common.utils.DensityUtil;
import com.oplus.aiunit.vision.c8e;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.l4a;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pkp;
import com.oplus.aiunit.vision.qh1;
import com.oplus.aiunit.vision.rj8;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.ukp;
import com.oplus.aiunit.vision.vkp;
import com.oplus.aiunit.vision.wkp;
import com.oplus.aiunit.vision.xkp;
import com.oplus.aiunit.vision.ykp;
import com.oplus.aiunit.vision.zde;
import com.oplus.aiunit.vision.zkp;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class WatchFaceMyFacesAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public Context i;
    public List<qh1> j;
    public b k;
    public Proto.DeviceInfo l;
    public boolean m;
    public boolean n;
    public boolean o;

    public static class FeatureViewHolder extends RecyclerView.ViewHolder {
        public View i;
        public ImageView j;
        public TextView k;
        public TextView l;
        public COUIHintRedDot m;
        public View n;

        public FeatureViewHolder(View view) {
            super(view);
            this.i = view;
            this.j = (ImageView) view.findViewById(R$id.iv_img);
            this.k = (TextView) view.findViewById(R$id.tv_title);
            this.l = (TextView) view.findViewById(R$id.tv_tips);
            this.m = (COUIHintRedDot) view.findViewById(R$id.red_dot_number);
            this.n = view.findViewById(R$id.divider_line);
        }
    }

    public class HeaderViewHolder extends RecyclerView.ViewHolder {
        public TextView i;
        public WfPreviewImageView j;
        public COUIButton k;

        public HeaderViewHolder(View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_watch_watch_face_name);
            this.j = (WfPreviewImageView) view.findViewById(R$id.iv_watch_face);
            COUIButton cOUIButton = (COUIButton) view.findViewById(R$id.btn_widget_edit);
            this.k = cOUIButton;
            if (cOUIButton.getPaint().measureText(WatchFaceMyFacesAdapter.this.i.getString(R$string.watch_face_widgets_edit_custom)) > oth.a(WatchFaceMyFacesAdapter.this.i, 150.0f)) {
                this.k.setTextSize(2, 12.0f);
            } else {
                this.k.setTextSize(2, 14.0f);
            }
            if (WatchFaceMyFacesAdapter.this.l != null) {
                this.j.setDeviceInfo(WatchFaceMyFacesAdapter.this.l);
            }
        }
    }

    public static class TitleViewHolder extends RecyclerView.ViewHolder {
        public TextView i;
        public TextView j;

        public TitleViewHolder(View view) {
            super(view);
            this.i = (TextView) view.findViewById(R$id.tv_title);
            this.j = (TextView) view.findViewById(R$id.tv_operate_name);
        }
    }

    public static class ToggleViewHolder extends RecyclerView.ViewHolder {
        public COUIButton i;

        public ToggleViewHolder(View view) {
            super(view);
            this.i = (COUIButton) view.findViewById(R$id.btn_watch_face_toggle);
        }
    }

    public static class UpdateViewHolder extends RecyclerView.ViewHolder {
        public View i;
        public TextView j;

        public UpdateViewHolder(View view) {
            super(view);
            this.i = view;
            this.j = (TextView) view.findViewById(R$id.tv_tips);
        }
    }

    public class WatchFaceHolder extends RecyclerView.ViewHolder {
        public WfPreviewImageView i;
        public TextView j;
        public TextView k;

        public WatchFaceHolder(@NonNull View view) {
            super(view);
            this.i = (WfPreviewImageView) view.findViewById(R$id.iv_watch_face);
            this.j = (TextView) view.findViewById(R$id.tv_watch_face_name);
            this.k = (TextView) view.findViewById(R$id.tv_small_tag);
            WatchFaceMyFacesAdapter.this.C(this.i, WatchFaceMyFacesAdapter.this.l);
        }
    }

    public class a implements zde.f {
        public final /* synthetic */ BaseWatchFaceBean a;

        public a(BaseWatchFaceBean baseWatchFaceBean) {
            this.a = baseWatchFaceBean;
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            WidgetsEditActivity.eb(WatchFaceMyFacesAdapter.this.i, this.a.getWfName(), this.a.getWfUnique());
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    public interface b {
        void S2(int i, BaseWatchFaceBean baseWatchFaceBean);

        void a1();

        void g3(qh1 qh1Var);

        void g5(int i, BaseWatchFaceBean baseWatchFaceBean);

        void j9(int i, View view);
    }

    public WatchFaceMyFacesAdapter(Context context, List<qh1> list) {
        this.i = context;
        this.j = list;
        Proto.DeviceInfo deviceInfoH = onp.l().h();
        this.l = deviceInfoH;
        if (deviceInfoH != null) {
            this.n = c8e.a.a(deviceInfoH.getDeviceMac());
        }
    }

    public final void C(WfPreviewImageView wfPreviewImageView, Proto.DeviceInfo deviceInfo) {
        if (deviceInfo != null) {
            wfPreviewImageView.setDeviceInfo(this.l);
        }
    }

    public final void D(FeatureViewHolder featureViewHolder, int i) {
        int iDp2px;
        int iDp2px2;
        int iDp2px3;
        int iDp2px4;
        boolean z;
        View view = featureViewHolder.i;
        int iDp2px5 = DensityUtil.dp2px(this.i, 48.0f);
        if (i != 0) {
            z = true;
            if (i == 1) {
                view.setBackgroundResource(R$drawable.watch_face_my_item_bg_header);
                iDp2px = DensityUtil.dp2px(this.i, 8.0f);
                iDp2px3 = DensityUtil.dp2px(this.i, 50.0f);
                iDp2px4 = 0;
                iDp2px2 = 0;
            } else if (i != 3) {
                view.setBackgroundResource(R$drawable.watch_face_my_item_bg_content);
                iDp2px3 = iDp2px5;
                iDp2px4 = 0;
                iDp2px = 0;
                iDp2px2 = 0;
            } else {
                view.setBackgroundResource(R$drawable.watch_face_my_item_bg_foot);
                int iDp2px6 = DensityUtil.dp2px(this.i, 8.0f);
                int iDp2px7 = DensityUtil.dp2px(this.i, 50.0f);
                iDp2px4 = DensityUtil.dp2px(this.i, 12.0f);
                iDp2px3 = iDp2px7;
                z = false;
                iDp2px2 = iDp2px6;
                iDp2px = 0;
            }
        } else {
            view.setBackgroundResource(R$drawable.watch_face_my_item_bg_single);
            iDp2px = DensityUtil.dp2px(this.i, 8.0f);
            iDp2px2 = DensityUtil.dp2px(this.i, 8.0f);
            iDp2px3 = DensityUtil.dp2px(this.i, 50.0f);
            iDp2px4 = DensityUtil.dp2px(this.i, 12.0f);
            z = false;
        }
        featureViewHolder.n.setVisibility(z ? 0 : 8);
        view.setPadding(view.getPaddingLeft(), iDp2px, view.getPaddingRight(), iDp2px2);
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).height = iDp2px3;
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = iDp2px4;
        view.setLayoutParams(layoutParams);
    }

    public boolean E(int i) {
        return getItemViewType(i) == 3;
    }

    public boolean F(int i) {
        int itemViewType = getItemViewType(i);
        return itemViewType == 4 || itemViewType == 5;
    }

    public final /* synthetic */ void G(vkp vkpVar, View view) {
        b bVar = this.k;
        if (bVar != null) {
            bVar.g3(vkpVar);
        }
    }

    public final /* synthetic */ void H(FavoriteWatchFace favoriteWatchFace, BaseWatchFaceBean baseWatchFaceBean, View view) {
        if (favoriteWatchFace.getSupportsBuiltInEditor()) {
            pkp pkpVarA = tkp.a(this.l.getDeviceMac());
            if (!pkpVarA.isConnected()) {
                hnp.g("WatchFaceMyFacesAdapter", "wf edit failed,and is not Connected");
                iin.e(jf8.a().getString(pkpVarA.b2()));
                return;
            } else if (pkpVarA.V0(this.l.getFirmwareVersion(), baseWatchFaceBean.getWfUnique())) {
                new zde.d((AppCompatActivity) this.i, 6).o(rj8.a).n(new a(baseWatchFaceBean)).t();
            } else {
                WidgetsEditActivity.eb(this.i, baseWatchFaceBean.getWfName(), baseWatchFaceBean.getWfUnique());
            }
        } else if (favoriteWatchFace.getThirdPartyWatchFaceConfigModel().isSupportedByWatchFace()) {
            if (favoriteWatchFace.getThirdPartyWatchFaceConfigModel().isInstalledOnPhone()) {
                favoriteWatchFace.getThirdPartyWatchFaceConfigModel().startConfigActivity();
            } else {
                favoriteWatchFace.getThirdPartyWatchFaceConfigModel().openAppStore();
            }
        }
        HashMap map = new HashMap();
        map.put("moduleid", 1);
        dxg.g(String.valueOf(2002), map);
    }

    public final /* synthetic */ void I(xkp xkpVar, View view) {
        b bVar = this.k;
        if (bVar != null) {
            bVar.j9(xkpVar.e(), view);
        }
    }

    public final /* synthetic */ void J(View view) {
        b bVar = this.k;
        if (bVar != null) {
            bVar.a1();
        }
    }

    public final /* synthetic */ void K(zkp zkpVar, View view) {
        b bVar = this.k;
        if (bVar != null) {
            bVar.g3(zkpVar);
        }
    }

    public final /* synthetic */ void L(ukp ukpVar, int i, View view) {
        b bVar = this.k;
        if (bVar == null || ukpVar == null) {
            return;
        }
        bVar.g5(i, ukpVar.a());
    }

    public final /* synthetic */ boolean M(ukp ukpVar, int i, View view) {
        b bVar = this.k;
        if (bVar == null || ukpVar == null) {
            return true;
        }
        bVar.S2(i, ukpVar.a());
        return true;
    }

    public boolean N(int i) {
        return this.o && E(i);
    }

    public final void O(FeatureViewHolder featureViewHolder, final vkp vkpVar) {
        featureViewHolder.j.setImageResource(vkpVar.f());
        featureViewHolder.j.setColorFilter(ContextCompat.getColor(this.i, R$color.watch_face_home_name_text));
        featureViewHolder.k.setText(vkpVar.k());
        if (vkpVar.l()) {
            int iJ = vkpVar.j();
            if (iJ != 0) {
                featureViewHolder.l.setText(this.i.getResources().getQuantityString(R$plurals.watch_face_my_downloading_count, iJ, Integer.valueOf(iJ)));
            } else {
                featureViewHolder.l.setText(R$string.watch_face_store_empty_downloading);
            }
            featureViewHolder.l.setVisibility(0);
        } else {
            featureViewHolder.l.setText("");
            featureViewHolder.l.setVisibility(8);
        }
        featureViewHolder.m.setVisibility(vkpVar.m() ? 0 : 8);
        D(featureViewHolder, vkpVar.e());
        featureViewHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.gwo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.G(vkpVar, view);
            }
        });
    }

    public final void P(@NonNull HeaderViewHolder headerViewHolder, wkp wkpVar) {
        final BaseWatchFaceBean baseWatchFaceBeanA;
        hnp.a("WatchFaceMyFacesAdapter", "[onBindHeaderItemView] --> bean " + wkpVar);
        if (wkpVar == null || (baseWatchFaceBeanA = wkpVar.a()) == null) {
            return;
        }
        headerViewHolder.i.setText(baseWatchFaceBeanA.getWfName());
        headerViewHolder.j.setBorderWidth(DensityUtil.dp2px(this.i, 2.5f));
        l4a.t(this.i, this.l, headerViewHolder.j, baseWatchFaceBeanA);
        WatchFace companionWatchFace = baseWatchFaceBeanA.getCompanionWatchFace();
        if (!(companionWatchFace instanceof FavoriteWatchFace)) {
            hnp.g("WatchFaceMyFacesAdapter", "companionWatchFace is not FavoriteWatchFace " + companionWatchFace);
            return;
        }
        final FavoriteWatchFace favoriteWatchFace = (FavoriteWatchFace) companionWatchFace;
        if (!baseWatchFaceBeanA.canEdit() || this.n || favoriteWatchFace == null) {
            headerViewHolder.k.setVisibility(8);
        } else {
            headerViewHolder.k.setVisibility(0);
            headerViewHolder.k.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.mwo
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.H(favoriteWatchFace, baseWatchFaceBeanA, view);
                }
            });
        }
        U(baseWatchFaceBeanA.getWfName());
    }

    public final void Q(@NonNull TitleViewHolder titleViewHolder, final xkp xkpVar) {
        titleViewHolder.i.setText(xkpVar.f());
        titleViewHolder.j.setText(xkpVar.d());
        titleViewHolder.j.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.iwo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.I(xkpVar, view);
            }
        });
    }

    public final void R(ToggleViewHolder toggleViewHolder, ykp ykpVar) {
        toggleViewHolder.i.setText(ykpVar.d() ? R$string.watch_face_center_collapse_all : R$string.watch_face_center_expand_all);
        toggleViewHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.hwo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.J(view);
            }
        });
    }

    public final void S(UpdateViewHolder updateViewHolder, final zkp zkpVar) {
        int iE = zkpVar.e();
        updateViewHolder.j.setText(this.i.getResources().getQuantityString(R$plurals.watch_face_my_update_tips_fmt, iE, Integer.valueOf(iE)));
        updateViewHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jwo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.K(zkpVar, view);
            }
        });
    }

    public final void T(@NonNull WatchFaceHolder watchFaceHolder, final int i, final ukp ukpVar) {
        hnp.a("WatchFaceMyFacesAdapter", "[onBindWatchFaceItemView ] contentBean " + ukpVar);
        BaseWatchFaceBean baseWatchFaceBeanA = ukpVar.a();
        if (baseWatchFaceBeanA != null) {
            watchFaceHolder.j.setText(baseWatchFaceBeanA.getWfName());
            l4a.t(this.i, this.l, watchFaceHolder.i, baseWatchFaceBeanA);
            watchFaceHolder.k.setVisibility(baseWatchFaceBeanA.isCurrent() ? 0 : 8);
        }
        watchFaceHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.kwo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.L(ukpVar, i, view);
            }
        });
        watchFaceHolder.i.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.oplus.aiunit.vision.lwo
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return this.i.M(ukpVar, i, view);
            }
        });
    }

    public final void U(String str) {
        if (this.m) {
            return;
        }
        this.m = true;
        HashMap map = new HashMap();
        map.put("moduleid", -1);
        map.put("dial_name", str);
        dxg.g(String.valueOf(2000), map);
    }

    public void V(boolean z) {
        this.o = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount */
    public int getJ() {
        List<qh1> list = this.j;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.j.get(i).b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        List<qh1> list = this.j;
        if (list == null || list.size() == 0) {
            hnp.g("WatchFaceMyFacesAdapter", "[onBindViewHolder] mItemList is empty.");
            return;
        }
        qh1 qh1Var = this.j.get(i);
        if (viewHolder instanceof HeaderViewHolder) {
            P((HeaderViewHolder) viewHolder, (wkp) qh1Var);
            return;
        }
        if (viewHolder instanceof TitleViewHolder) {
            Q((TitleViewHolder) viewHolder, (xkp) qh1Var);
            return;
        }
        if (viewHolder instanceof WatchFaceHolder) {
            T((WatchFaceHolder) viewHolder, i, (ukp) qh1Var);
            return;
        }
        if (viewHolder instanceof UpdateViewHolder) {
            S((UpdateViewHolder) viewHolder, (zkp) qh1Var);
        } else if (viewHolder instanceof FeatureViewHolder) {
            O((FeatureViewHolder) viewHolder, (vkp) qh1Var);
        } else if (viewHolder instanceof ToggleViewHolder) {
            R((ToggleViewHolder) viewHolder, (ykp) qh1Var);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return i != 1 ? i != 2 ? i != 4 ? i != 5 ? i != 6 ? new WatchFaceHolder(LayoutInflater.from(this.i).inflate(R$layout.watch_face_center_my_item_common_faces, viewGroup, false)) : new ToggleViewHolder(LayoutInflater.from(this.i).inflate(R$layout.watch_face_center_my_item_toggle, viewGroup, false)) : new FeatureViewHolder(LayoutInflater.from(this.i).inflate(R$layout.watch_face_my_item_content, viewGroup, false)) : new UpdateViewHolder(LayoutInflater.from(this.i).inflate(R$layout.watch_face_my_item_update_info_tips, viewGroup, false)) : new TitleViewHolder(LayoutInflater.from(this.i).inflate(R$layout.watch_face_center_my_item_title, viewGroup, false)) : new HeaderViewHolder(LayoutInflater.from(this.i).inflate(R$layout.watch_face_center_my_item_head, viewGroup, false));
    }

    public void setOnItemClickListener(b bVar) {
        this.k = bVar;
    }
}
