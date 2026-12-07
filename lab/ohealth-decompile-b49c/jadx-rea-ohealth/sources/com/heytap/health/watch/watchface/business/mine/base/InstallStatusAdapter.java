package com.heytap.health.watch.watchface.business.mine.base;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import com.coui.appcompat.progressbar.COUIInstallLoadProgress;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.mine.base.BaseInstallItemAdapter;
import com.heytap.health.watch.watchface.business.view.WfPreviewImageView;
import com.heytap.health.watch.watchface.proto.Proto;
import com.oplus.aiunit.vision.f7l;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.k22;
import com.oplus.aiunit.vision.l4a;

/* loaded from: classes2.dex */
public class InstallStatusAdapter extends BaseInstallItemAdapter<f7l> {
    public final Proto.DeviceInfo A;
    public final Boolean B;
    public int C;

    public class ContentViewHolder extends RecyclerView.ViewHolder {
        public View i;
        public View j;
        public WfPreviewImageView k;
        public COUIInstallLoadProgress l;
        public TextView m;
        public TextView n;
        public TextView o;
        public COUIHorizontalProgressBar p;
        public TextView q;
        public View r;

        public ContentViewHolder(@NonNull View view) {
            super(view);
            this.i = view.findViewById(R$id.cl_root);
            this.j = view.findViewById(R$id.watch_face_layout);
            this.k = (WfPreviewImageView) view.findViewById(R$id.iv_watch_face);
            this.n = (TextView) view.findViewById(R$id.tv_watch_face_name);
            this.o = (TextView) view.findViewById(R$id.tv_small_tag);
            this.r = view.findViewById(R$id.cl_not_support);
            this.l = (COUIInstallLoadProgress) view.findViewById(R$id.nip_progress);
            this.m = (TextView) view.findViewById(R$id.tv_process);
            this.p = (COUIHorizontalProgressBar) view.findViewById(R$id.pb_progress_bar);
            this.q = (TextView) view.findViewById(R$id.tv_status_btn);
        }

        public final void G(WfPreviewImageView wfPreviewImageView, Proto.DeviceInfo deviceInfo) {
            if (deviceInfo != null) {
                wfPreviewImageView.setDeviceInfo(deviceInfo);
            }
        }

        public void H(Proto.DeviceInfo deviceInfo) {
            G(this.k, deviceInfo);
        }
    }

    public InstallStatusAdapter(Context context, Proto.DeviceInfo deviceInfo, boolean z) {
        super(context, null);
        this.C = -1;
        this.A = deviceInfo;
        this.B = Boolean.valueOf(z);
    }

    private void m0(int i, f7l f7lVar) {
        BaseInstallItemAdapter.a aVar = this.z;
        if (aVar != null) {
            aVar.N1(i, f7lVar);
        }
    }

    public final void f0(ContentViewHolder contentViewHolder, f7l f7lVar) {
        Proto.DeviceInfo deviceInfoBuild;
        if (this.B.booleanValue()) {
            Proto.DeviceInfo.Builder builderNewBuilder = Proto.DeviceInfo.newBuilder();
            builderNewBuilder.setScreenHeight(f7lVar.j()).setScreenWidth(f7lVar.m()).setScreenRadius(f7lVar.k()).setScreenType(f7lVar.l() == 2 ? Proto.ScreenType.SCREEN_TYPE_SQUARE : Proto.ScreenType.SCREEN_TYPE_OVAL);
            deviceInfoBuild = builderNewBuilder.build();
        } else {
            deviceInfoBuild = this.A;
        }
        contentViewHolder.H(deviceInfoBuild);
        String strI = f7lVar.i();
        if (TextUtils.isEmpty(strI)) {
            contentViewHolder.k.setImageResource(R$drawable.watch_face_default_bg);
        } else {
            l4a.x(contentViewHolder.k, strI, R$drawable.watch_face_default_bg, deviceInfoBuild);
        }
    }

    @Override // com.heytap.health.watch.watchface.business.mine.base.BaseInstallItemAdapter, com.heytap.health.watch.watchface.business.main.adapter.BaseAdapter
    /* renamed from: g0, reason: merged with bridge method [inline-methods] */
    public int M(int i, f7l f7lVar) {
        return J().get(i).a();
    }

    public final /* synthetic */ void h0(int i, f7l f7lVar, View view) {
        BaseInstallItemAdapter.a aVar = this.z;
        if (aVar != null) {
            aVar.i4(this.C, i, f7lVar);
        }
    }

    public final /* synthetic */ void i0(int i, f7l f7lVar, View view) {
        BaseInstallItemAdapter.a aVar = this.z;
        if (aVar != null) {
            aVar.i4(this.C, i, f7lVar);
        }
    }

    public final /* synthetic */ void j0(int i, f7l f7lVar, View view) {
        m0(i, f7lVar);
    }

    public final /* synthetic */ void k0(int i, f7l f7lVar, View view) {
        m0(i, f7lVar);
    }

    public final void l0(ContentViewHolder contentViewHolder, final int i) {
        final f7l f7lVar = J().get(i);
        contentViewHolder.n.setText(f7lVar.r());
        contentViewHolder.o.setText(f7lVar.o());
        hnp.a("InstallStatusAdapter", "onBindContentViewHolder position " + i + " bean " + f7lVar);
        contentViewHolder.r.setVisibility(8);
        f0(contentViewHolder, f7lVar);
        k22 k22VarB = f7lVar.b();
        hnp.a("InstallStatusAdapter", "onBindContentViewHolder btnStatusBean" + k22VarB);
        if (k22VarB == null) {
            contentViewHolder.m.setVisibility(8);
            contentViewHolder.p.setVisibility(8);
            contentViewHolder.q.setVisibility(8);
            contentViewHolder.l.setVisibility(0);
        } else if (k22VarB.c() == 2 || k22VarB.c() == 5) {
            contentViewHolder.m.setVisibility(0);
            contentViewHolder.p.setVisibility(0);
            contentViewHolder.q.setVisibility(0);
            contentViewHolder.l.setVisibility(8);
            int iB = k22VarB.b();
            contentViewHolder.m.setText(iB + "%");
            contentViewHolder.p.setProgress(iB);
            contentViewHolder.q.setText(R$string.watch_face_my_cancle_task);
            contentViewHolder.q.setEnabled(true);
            contentViewHolder.q.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.jca
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.h0(i, f7lVar, view);
                }
            });
        } else {
            contentViewHolder.m.setVisibility(8);
            contentViewHolder.p.setVisibility(8);
            contentViewHolder.q.setVisibility(8);
            contentViewHolder.l.setVisibility(0);
            if (contentViewHolder.l.getState() == 0) {
                contentViewHolder.l.setState(1);
            }
            contentViewHolder.l.setProgress(0);
            contentViewHolder.l.setTextId(k22VarB.a());
            contentViewHolder.l.setEnabled(k22VarB.d());
            if (k22VarB.c() == 4) {
                this.C = i;
            }
            contentViewHolder.l.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.kca
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.i0(i, f7lVar, view);
                }
            });
        }
        contentViewHolder.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.lca
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.j0(i, f7lVar, view);
            }
        });
        contentViewHolder.j.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.mca
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.k0(i, f7lVar, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof ContentViewHolder) {
            l0((ContentViewHolder) viewHolder, i);
        }
    }

    @Override // com.heytap.health.watch.watchface.business.main.adapter.BaseAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return i == 0 ? new ContentViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.watch_face_item_status_info, viewGroup, false)) : super.onCreateViewHolder(viewGroup, i);
    }
}
