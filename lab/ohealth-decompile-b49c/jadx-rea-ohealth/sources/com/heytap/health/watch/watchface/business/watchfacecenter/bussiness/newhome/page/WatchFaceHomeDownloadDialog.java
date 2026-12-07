package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.newhome.page;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.heytap.health.base.view.processbuttonview.ProgressView;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean.WfDownloadInfoBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.bean.WfStatusBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.exception.WfInstallExceptionType;
import com.heytap.health.watch.watchface.business.watchfacecenter.net.bean.WatchFaceHomeCard;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch.watchface.view.WatchFaceView;
import com.oplus.aiunit.vision.bse;
import com.oplus.aiunit.vision.cxe;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.god;
import com.oplus.aiunit.vision.h7l;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.l4a;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nto;
import com.oplus.aiunit.vision.onp;
import com.oplus.aiunit.vision.ph6;
import com.oplus.aiunit.vision.tya;
import com.oplus.aiunit.vision.ufl;
import com.oplus.aiunit.vision.xmp;
import com.support.panel.R$style;
import java.util.List;

/* loaded from: classes2.dex */
public class WatchFaceHomeDownloadDialog extends COUIBottomSheetDialog {
    public ProgressView i;
    public Context j;
    public WfDownloadInfoBean k;
    public xmp l;
    public int m;

    public WatchFaceHomeDownloadDialog(@NonNull Context context, WatchFaceHomeCard.Item item) {
        super(context, R$style.DefaultBottomSheetDialog);
        this.m = 1;
        this.j = context;
        o(item);
        n();
    }

    private void i() {
        Context context = this.j;
        if (context != null) {
            ((Activity) context).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.quo
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.p();
                }
            });
        }
    }

    public static int m(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            hnp.g("WatchFaceOnlineDetailDialog", "[NumberFormatException] number format exception, e" + e.getMessage());
            return 0;
        }
    }

    private void n() {
        xmp xmpVarQ = xmp.Q();
        this.l = xmpVarQ;
        xmpVarQ.F0(this.m);
        this.l.E0(ufl.d);
        this.l.G0(new tya());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(View view) {
        dismiss();
    }

    private void u(final int i, final int i2, final float f) {
        f2b.c("WatchFaceOnlineDetailDialog", "[setProcessOrText] --> state=" + i + ", process=" + f);
        Context context = this.j;
        if (context != null) {
            ((Activity) context).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.puo
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.t(i, i2, f);
                }
            });
        }
    }

    public final void j(List<BaseWatchFaceBean> list, final String str, final WfDownloadInfoBean wfDownloadInfoBean) {
        hnp.a("WatchFaceOnlineDetailDialog", "[addDownloadTask] uniqueId: " + str);
        this.l.N(list, wfDownloadInfoBean, new xmp.c() { // from class: com.oplus.aiunit.vision.ouo
            @Override // com.oplus.aiunit.vision.xmp.c
            public final void a(int i, WfStatusBean wfStatusBean) {
                this.i.q(str, wfDownloadInfoBean, i, wfStatusBean);
            }
        });
    }

    public final void k(String str, WfDownloadInfoBean wfDownloadInfoBean) {
        Context context = getContext();
        if (context == null) {
            hnp.g("WatchFaceOnlineDetailDialog", "[downloadAndInstall] --> context = null");
            return;
        }
        ip4 ip4Var = lo4.managerApi;
        if (!ip4Var.isCurrentConnected()) {
            hnp.g("WatchFaceOnlineDetailDialog", "[downloadAndInstall] --> watch is not connected or watch is not v2");
            u(0, R$string.watch_face_online_add_new_face, 0.0f);
            iin.e(context.getString(R$string.watch_face_store_no_connect_tips));
        } else {
            if (ip4Var.isMainModule()) {
                j(onp.l().g().k(), str, wfDownloadInfoBean);
                return;
            }
            hnp.g("WatchFaceOnlineDetailDialog", "[downloadAndInstall] --> watch is not main module");
            u(0, R$string.watch_face_online_add_new_face, 0.0f);
            bse.a.b(context, ip4Var.getCurrentConnectId());
        }
    }

    public final WfDownloadInfoBean l(int i, int i2, WatchFaceHomeCard.Item item) {
        WfDownloadInfoBean wfDownloadInfoBean = new WfDownloadInfoBean(item.getPkgName(), String.valueOf(item.getVersionCode()), item.getDownloadUrl(), 0, 0, new WfDownloadInfoBean.a(i, i2));
        wfDownloadInfoBean.setWfName(item.getAppName());
        wfDownloadInfoBean.setPreviewUrl(item.getThumbnailPic());
        return wfDownloadInfoBean;
    }

    public final void o(final WatchFaceHomeCard.Item item) {
        View viewInflate = View.inflate(this.j, R$layout.watch_face_dialog_online_download, null);
        WatchFaceView watchFaceView = (WatchFaceView) viewInflate.findViewById(R$id.wfv_watch);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_watch_face_name);
        View viewFindViewById = viewInflate.findViewById(R$id.iv_base_close);
        this.i = (ProgressView) viewInflate.findViewById(R$id.progress);
        Proto.DeviceInfo deviceInfoH = onp.l().g().h();
        watchFaceView.setWatchFaceInfo(deviceInfoH);
        if (item == null) {
            hnp.g("WatchFaceOnlineDetailDialog", "[initView] item = null and return.");
            return;
        }
        l4a.m(getContext(), watchFaceView, R$drawable.watch_face_default_bg, item.getThumbnailPic());
        textView.setText(item.getAppName());
        this.k = l(deviceInfoH.getScreenWidth(), deviceInfoH.getScreenHeight(), item);
        getBehavior().setDraggable(false);
        setContentView(viewInflate);
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.muo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.r(view);
            }
        });
        if (nto.j(this.k.getUniqueId(), this.k.getVersion())) {
            this.i.setEnabled(false);
            this.i.setState(0);
            this.i.f(this.j.getString(R$string.watch_face_online_added), 0.0f);
        } else {
            this.i.setEnabled(true);
            u(0, R$string.watch_face_online_add_new_face, 0.0f);
        }
        this.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.nuo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.s(item, view);
            }
        });
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog, com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WfDownloadInfoBean wfDownloadInfoBean = this.k;
        if (wfDownloadInfoBean != null) {
            this.l.H(wfDownloadInfoBean.getUniqueId());
        }
    }

    public final /* synthetic */ void p() {
        dismiss();
    }

    public final /* synthetic */ void q(String str, WfDownloadInfoBean wfDownloadInfoBean, int i, WfStatusBean wfStatusBean) {
        if (wfStatusBean == null) {
            return;
        }
        hnp.a("WatchFaceOnlineDetailDialog", "[addDownloadTask] uniqueId: " + str + ",statusBean: " + wfStatusBean + " result:" + i);
        if (!TextUtils.equals(str, wfStatusBean.getUniqueId())) {
            hnp.g("WatchFaceOnlineDetailDialog", "[addDownloadTask] callback uniqueId is exception,and the status is " + wfStatusBean);
            return;
        }
        if (i == WfInstallExceptionType.NORMAL.getValue()) {
            int process = wfStatusBean.getProcess();
            wfStatusBean.getStatus();
            u(1, R$string.watch_face_online_dial_downloading, process);
            v(wfStatusBean.getStatus(), wfDownloadInfoBean);
            return;
        }
        u(0, R$string.watch_face_online_add_new_face, 0.0f);
        if (i == WfInstallExceptionType.EXCEPTION_INSTALL_STACK_MAX_LIMIT.getValue()) {
            iin.e(WfInstallExceptionType.getTips(WfInstallExceptionType.forNumber(i), String.valueOf(this.m)));
        } else {
            iin.e(WfInstallExceptionType.getTips(i));
        }
    }

    public final /* synthetic */ void s(WatchFaceHomeCard.Item item, View view) {
        ph6.d(view);
        k(item.getPkgName(), this.k);
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog, android.app.Dialog
    public void show() {
        super.show();
        ph6.b();
    }

    public final /* synthetic */ void t(int i, int i2, float f) {
        this.i.setState(i);
        this.i.f(this.j.getString(i2), f);
    }

    public final void v(int i, WfDownloadInfoBean wfDownloadInfoBean) {
        if (i == 7) {
            List<BaseWatchFaceBean> listI = onp.l().i();
            String uniqueId = wfDownloadInfoBean.getUniqueId();
            BaseWatchFaceBean baseWatchFaceBeanB = nto.b(uniqueId);
            if (baseWatchFaceBeanB != null) {
                String version = wfDownloadInfoBean.getVersion();
                if (m(version) > m(baseWatchFaceBeanB.getWfVersion())) {
                    hnp.d("WatchFaceOnlineDetailDialog", "[updateFavorites] update online newest version " + version);
                    baseWatchFaceBeanB.setWfVersion(version);
                }
                god.b(uniqueId, wfDownloadInfoBean.getStyleIndex());
                h7l.a(-1, 4);
                cxe.e().h();
            } else {
                BaseWatchFaceBean baseWatchFaceBean = new BaseWatchFaceBean();
                baseWatchFaceBean.setWfUnique(uniqueId);
                baseWatchFaceBean.setWfVersion(wfDownloadInfoBean.getVersion());
                baseWatchFaceBean.setCurrentStyleIndex(wfDownloadInfoBean.getStyleIndex());
                listI.add(baseWatchFaceBean);
            }
            i();
        }
    }
}
