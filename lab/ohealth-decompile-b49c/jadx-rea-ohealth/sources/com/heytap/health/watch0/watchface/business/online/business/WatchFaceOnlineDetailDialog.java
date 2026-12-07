package com.heytap.health.watch0.watchface.business.online.business;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.R$drawable;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.R$string;
import com.heytap.health.watch0.watchface.business.main.util.GirdSpacesItemDecoration;
import com.heytap.health.watch0.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch0.watchface.datamanager.rswatch.bean.DialOnlineBean;
import com.heytap.health.watch0.watchface.view.textprogress.ProgressView;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bed;
import com.oplus.aiunit.vision.f6c;
import com.oplus.aiunit.vision.frf;
import com.oplus.aiunit.vision.fxe;
import com.oplus.aiunit.vision.g7l;
import com.oplus.aiunit.vision.hf8;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jj6;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.q6b;
import com.oplus.aiunit.vision.qh6;
import com.oplus.aiunit.vision.qvo;
import com.oplus.aiunit.vision.r6;
import com.oplus.aiunit.vision.rnp;
import com.oplus.aiunit.vision.ulp;
import com.oplus.aiunit.vision.vfl;
import com.oplus.aiunit.vision.zn7;
import com.oplus.aiunit.vision.zv4;
import com.support.panel.R$style;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class WatchFaceOnlineDetailDialog extends COUIBottomSheetDialog implements zv4 {
    public ProgressView i;
    public Context j;
    public DialOnlineBean k;
    public io.reactivex.rxjava3.disposables.a l;
    public boolean m;
    public String n;

    public class a extends r6 {
        public a(Proto.WatchFaceMessage watchFaceMessage) {
            super(watchFaceMessage);
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void a() {
            hnp.d("WatchFaceOnlineDetailDialog", "[onSendSuccess] --> send add wf msg success, wait cid=16 result");
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void b(int i) {
            frf.a(i);
        }
    }

    public class b implements bed<zn7> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.bed
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onNext(zn7 zn7Var) {
            WatchFaceOnlineDetailDialog.this.n = zn7Var.c();
            hnp.a("WatchFaceOnlineDetailDialog", "[handleNext] mCurrentTaskId " + WatchFaceOnlineDetailDialog.this.n);
            float fB = ((((float) zn7Var.b()) * 75.0f) / 100.0f) + 25.0f;
            if (fB == 100.0f) {
                fB = 99.0f;
            }
            WatchFaceOnlineDetailDialog.this.F(1, R$string.watch_face_online_dial_syncing, fB);
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onComplete() {
            hnp.d("WatchFaceOnlineDetailDialog", "[onComplete] --> send wf package success");
            WatchFaceOnlineDetailDialog.this.E();
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            WatchFaceOnlineDetailDialog.this.G();
            hnp.b("WatchFaceOnlineDetailDialog", "[onError] --> error=" + th.getMessage());
        }

        @Override // com.oplus.aiunit.vision.bed
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
        }
    }

    public class c extends r6 {
        public c(Proto.WatchFaceMessage watchFaceMessage) {
            super(watchFaceMessage);
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void a() {
            hnp.d("WatchFaceOnlineDetailDialog", "[onSendSuccess] --> sendAddWfMsg success, wait for cid=17");
        }

        @Override // com.oplus.aiunit.vision.g6c
        public void b(int i) {
            frf.a(i);
        }
    }

    public WatchFaceOnlineDetailDialog(@NonNull Context context, DialOnlineBean dialOnlineBean) {
        super(context, R$style.DefaultBottomSheetDialog);
        this.j = context;
        this.k = dialOnlineBean;
        initView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(View view) {
        hnp.d("WatchFaceOnlineDetailDialog", "[initView] --> add wf , click");
        if (qh6.d(1000L)) {
            hnp.d("WatchFaceOnlineDetailDialog", "[initView] --> doubleClick, return");
            return;
        }
        Proto.AskStatus askStatusBuild = Proto.AskStatus.newBuilder().setFileType(1).setFileUnique(q6b.a(this.k.getResPackageUrl())).setFileSize(this.k.getResPackageSize()).build();
        Proto.MessageEnhanceBody.Builder builderNewBuilder = Proto.MessageEnhanceBody.newBuilder();
        builderNewBuilder.setAskStatusMsg(askStatusBuild);
        Proto.WatchFaceMessage watchFaceMessageB = qvo.b(15, builderNewBuilder.build());
        hnp.a("WatchFaceOnlineDetailDialog", "[onSendSuccess] --> start send add wf msg");
        f6c.b().i(watchFaceMessageB, new a(watchFaceMessageB));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        F(0, R$string.watch_face_online_face_sync_fail, 0.0f);
    }

    private void initView() {
        View viewInflate = View.inflate(this.j, R$layout.watch_face_op_dialog_online_detail, null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R$id.iv_watch_face);
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_watch_face_name);
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_watch_face_desc);
        TextView textView3 = (TextView) viewInflate.findViewById(R$id.tv_file_size);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R$id.watch_face_recycler_view);
        this.i = (ProgressView) viewInflate.findViewById(R$id.progress);
        DialOnlineBean dialOnlineBean = this.k;
        if (dialOnlineBean == null) {
            return;
        }
        hf8.c(this.j, null, dialOnlineBean.getPreviewImg(), imageView, R$drawable.watch_face_rs_default_bg);
        textView.setText(this.k.getChineseName());
        textView2.setText(this.k.getChineseDesc());
        int resPackageSize = this.k.getResPackageSize() >> 10;
        if (resPackageSize < 1) {
            resPackageSize = 1;
        }
        textView3.setText(String.format(Locale.getDefault(), "%dKB", Integer.valueOf(resPackageSize)));
        F(0, R$string.watch_face_online_add_new_face, 0.0f);
        x(recyclerView, this.k.getStyleImgList());
        setContentView(viewInflate);
        this.i.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.axo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.B(view);
            }
        });
    }

    public final /* synthetic */ void A(Throwable th) throws Throwable {
        G();
    }

    public final /* synthetic */ void C(int i, int i2, float f) {
        this.i.setState(i);
        this.i.a(this.j.getString(i2), f);
    }

    public final /* synthetic */ void D(Boolean bool) throws Throwable {
        rnp.j().n(this);
    }

    public final void E() {
        if (TextUtils.equals(String.valueOf(3), rnp.j().e().getDeviceCategory())) {
            Proto.WfBaseEventMessage.Builder builderNewBuilder = Proto.WfBaseEventMessage.newBuilder();
            builderNewBuilder.setEventType(1);
            Proto.WfEntity.Builder builderNewBuilder2 = Proto.WfEntity.newBuilder();
            builderNewBuilder2.setIsCurrent(true);
            builderNewBuilder2.setWfUnique(this.k.getDialKey());
            builderNewBuilder2.setStyleIndex(0);
            ArrayList arrayList = new ArrayList();
            arrayList.add(builderNewBuilder2.build());
            builderNewBuilder.addAllOperateWf(arrayList);
            Proto.MessageEnhanceBody.Builder builderNewBuilder3 = Proto.MessageEnhanceBody.newBuilder();
            builderNewBuilder3.setBaseEventMsg((Proto.WfBaseEventMessage) builderNewBuilder.build());
            Proto.WatchFaceMessage watchFaceMessageB = qvo.b(4, builderNewBuilder3.build());
            f6c.b().i(watchFaceMessageB, new c(watchFaceMessageB));
        }
    }

    public final void F(final int i, final int i2, final float f) {
        if (f % 10.0f == 0.0f) {
            hnp.a("WatchFaceOnlineDetailDialog", "[setProcessOrText] --> state=" + i + ", process=" + f);
        }
        Context context = this.j;
        if (context != null) {
            ((Activity) context).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.bxo
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.C(i, i2, f);
                }
            });
        }
    }

    public final void H() {
        ocd.W(new Callable() { // from class: com.oplus.aiunit.vision.xwo
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.TRUE;
            }
        }).s(900L, TimeUnit.MILLISECONDS).D0(pz8.a()).h0(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.ywo
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.D((Boolean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.zwo
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                hnp.d("WatchFaceOnlineDetailDialog", "[dismiss] --> wf dialog dismiss, error=" + ((Throwable) obj).getMessage());
            }
        });
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    @SuppressLint({"CheckResult"})
    public void dismiss() {
        qh6.b();
        ocd.W(new Callable() { // from class: com.oplus.aiunit.vision.qwo
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Boolean.TRUE;
            }
        }).D0(mqh.d()).h0(oc0.b()).b(new a04() { // from class: com.oplus.aiunit.vision.two
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.y((Boolean) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.uwo
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                hnp.d("WatchFaceOnlineDetailDialog", "[dismiss] --> wf dialog dismiss, error=" + ((Throwable) obj).getMessage());
            }
        });
        u();
        H();
    }

    @Override // com.oplus.aiunit.vision.zv4
    public void g8(int i, int i2) {
        hnp.d("WatchFaceOnlineDetailDialog", "[onDataChanged] --> command=" + i2 + " ,status=" + i);
        if (i2 == 16 && i == -1) {
            v(this.k.getResPackageUrl());
            return;
        }
        if (i2 != 17 || i != 8) {
            if (i2 == 17 && i == 9) {
                iin.e(getContext().getString(R$string.watch_face_install_fail_toast));
                dismiss();
                return;
            }
            return;
        }
        List<BaseWatchFaceBean> listF = rnp.j().f();
        Iterator<BaseWatchFaceBean> it = listF.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            BaseWatchFaceBean next = it.next();
            if (next.isCurrent()) {
                next.setCurrent(false);
                break;
            }
        }
        BaseWatchFaceBean baseWatchFaceBean = new BaseWatchFaceBean();
        baseWatchFaceBean.setCurrent(true);
        baseWatchFaceBean.setWfUnique(this.k.getDialKey());
        baseWatchFaceBean.setPreviewUrls(this.k.getStyleImgList());
        baseWatchFaceBean.setWfName(this.k.getChineseName());
        baseWatchFaceBean.setWfNameEn(this.k.getEnglishName());
        baseWatchFaceBean.setWfDescription(this.k.getChineseDesc());
        baseWatchFaceBean.setWfDescriptionEn(this.k.getEnglishDesc());
        listF.add(baseWatchFaceBean);
        g7l.a(-1, 4);
        fxe.c().f();
        dismiss();
    }

    @Override // com.oplus.aiunit.vision.zv4
    public String getDeviceMac() {
        return rnp.j().d().e();
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog, com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        io.reactivex.rxjava3.disposables.a aVar = this.l;
        if (aVar == null || aVar.isDisposed()) {
            return;
        }
        this.l.dispose();
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog, android.app.Dialog
    public void show() {
        super.show();
        rnp.j().m(this);
        qh6.b();
    }

    public final void u() {
        hnp.a("WatchFaceOnlineDetailDialog", "[dismiss] mCurrentTaskId " + this.n);
        if (TextUtils.isEmpty(this.n)) {
            return;
        }
        ulp.g().f(this.n).D0(pz8.a()).h0(pz8.a()).b(new a04() { // from class: com.oplus.aiunit.vision.vwo
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                hnp.d("WatchFaceOnlineDetailDialog", "[cancelTask] --> mCurrentTaskId=" + ((String) obj));
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.wwo
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                hnp.d("WatchFaceOnlineDetailDialog", "[cancelTask] --> error=" + ((Throwable) obj).getMessage());
            }
        });
    }

    @SuppressLint({"AutoDispose"})
    public void v(String str) {
        hnp.a("WatchFaceOnlineDetailDialog", "[download] url=" + str);
        if (str == null) {
            hnp.a("WatchFaceOnlineDetailDialog", "download url = null,and return");
            return;
        }
        F(1, R$string.watch_face_online_dial_downloading, 0.0f);
        final String strA = q6b.a(str);
        this.m = false;
        this.l = jj6.g().f(str, vfl.e, strA, new a04() { // from class: com.oplus.aiunit.vision.rwo
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.z(strA, (Float) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.swo
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.A((Throwable) obj);
            }
        });
    }

    public final void w(String str, float f) {
        hnp.a("WatchFaceOnlineDetailDialog", "download progress=" + f);
        if (f < 100.0f) {
            F(1, R$string.watch_face_online_dial_downloading, (f * 25.0f) / 100.0f);
            return;
        }
        if (f != 100.0f || this.m) {
            if (this.m) {
                return;
            }
            G();
            return;
        }
        this.m = true;
        F(1, R$string.watch_face_online_dial_syncing, 25.0f);
        File file = new File(vfl.e, str);
        hnp.a("WatchFaceOnlineDetailDialog", "[handleNext] download finish file =" + file.getAbsolutePath());
        ulp.g().r("WF://wf/add", file.getAbsolutePath()).D0(pz8.a()).h0(oc0.b()).subscribe(new b());
    }

    public final void x(RecyclerView recyclerView, List<String> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        recyclerView.setLayoutManager(new GridLayoutManager(this.j, list.size()));
        recyclerView.addItemDecoration(new GirdSpacesItemDecoration(oth.a(getContext(), 10.0f), oth.a(getContext(), 0.0f)));
        recyclerView.setAdapter(new WatchFaceOnlineDetailStyleAdapter(this.j, list));
        recyclerView.setNestedScrollingEnabled(false);
    }

    public final /* synthetic */ void y(Boolean bool) throws Throwable {
        super.dismiss();
    }

    public final /* synthetic */ void z(String str, Float f) throws Throwable {
        w(str, f.floatValue());
    }
}
