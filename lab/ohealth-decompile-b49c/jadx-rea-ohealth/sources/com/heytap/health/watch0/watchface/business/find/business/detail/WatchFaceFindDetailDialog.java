package com.heytap.health.watch0.watchface.business.find.business.detail;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.media.MediaPlayer;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.heytap.health.base.view.dialog.AlertDismissDialog;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch0.watchface.R$drawable;
import com.heytap.health.watch0.watchface.R$id;
import com.heytap.health.watch0.watchface.R$layout;
import com.heytap.health.watch0.watchface.R$string;
import com.heytap.health.watch0.watchface.business.find.business.home.FindDetailStyleAdapter;
import com.heytap.health.watch0.watchface.business.main.bean.FindDetailStyleBean;
import com.heytap.health.watch0.watchface.business.main.bean.WatchFaceGroupBean;
import com.heytap.health.watch0.watchface.business.main.util.GirdSpacesItemDecoration;
import com.heytap.health.watch0.watchface.business.main.widget.WatchFaceVideoView;
import com.heytap.health.watch0.watchface.view.RoundImageView;
import com.oplus.aiunit.vision.eli;
import com.oplus.aiunit.vision.eq7;
import com.oplus.aiunit.vision.hf8;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.qh6;
import com.oplus.aiunit.vision.rnp;
import com.oplus.aiunit.vision.snd;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.yqa;
import com.oplus.aiunit.vision.zv4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes2.dex */
public class WatchFaceFindDetailDialog extends COUIBottomSheetDialog implements zv4 {
    public RoundImageView i;
    public TextView j;
    public TextView k;
    public RecyclerView l;
    public WatchFaceVideoView m;
    public ImageView n;
    public COUIButton o;
    public WatchFaceGroupBean p;
    public List<FindDetailStyleBean> q;
    public boolean r;
    public boolean s;
    public Context t;
    public eq7 u;
    public snd v;
    public Proto.DeviceInfo w;

    public class a implements eli<Boolean> {
        public final /* synthetic */ String i;

        public a(String str) {
            this.i = str;
        }

        @Override // com.oplus.aiunit.vision.eli
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            iin.e(WatchFaceFindDetailDialog.this.t.getResources().getString(R$string.watch_face_add_to_my_watch_face_family));
            WatchFaceFindDetailDialog.this.N(true);
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onError(Throwable th) {
        }

        @Override // com.oplus.aiunit.vision.eli
        public void onSubscribe(io.reactivex.rxjava3.disposables.a aVar) {
            hnp.a("WatchFaceFindDetailDialog", "[onSubscribe] --> addWatchFace key=" + this.i);
        }
    }

    public WatchFaceFindDetailDialog(@NonNull Context context, WatchFaceGroupBean watchFaceGroupBean, eq7 eq7Var) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        super(context);
        this.q = new ArrayList();
        this.t = context;
        this.p = watchFaceGroupBean;
        this.u = eq7Var;
        Proto.DeviceInfo deviceInfoH = eq7Var.h();
        this.w = deviceInfoH;
        this.v = new snd(deviceInfoH);
        s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(View view) {
        qh6.e(view);
        p(this.p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(View view) throws IllegalStateException {
        qh6.e(view);
        dismiss();
    }

    private void F() throws IllegalStateException {
        if (this.m.isPlaying()) {
            hnp.a("WatchFaceFindDetailDialog", "pauseVideo getChineseName " + this.p.getChineseName());
            this.m.pause();
        }
    }

    private void L() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        WatchFaceGroupBean watchFaceGroupBean = this.p;
        if (watchFaceGroupBean == null) {
            return;
        }
        O(watchFaceGroupBean);
        N(this.p.isAdded(this.u));
        String[] styleImgList = this.p.getStyleImgList();
        if (styleImgList == null || styleImgList.length == 0) {
            return;
        }
        hf8.c(this.t, null, styleImgList[0], this.i, R$drawable.watch_face_default_bg);
        q(styleImgList);
        I(this.q.size());
        G();
    }

    private void initView() {
        View viewInflate = View.inflate(this.t, R$layout.watch_face_op_dialog_find_detail, null);
        View viewFindViewById = viewInflate.findViewById(R$id.tv_cancel);
        this.i = (RoundImageView) viewInflate.findViewById(R$id.iv_watch_face_in_center);
        this.j = (TextView) viewInflate.findViewById(R$id.tv_watch_face_name);
        this.k = (TextView) viewInflate.findViewById(R$id.tv_watch_face_desc);
        this.l = (RecyclerView) viewInflate.findViewById(R$id.watch_face_recycler_view);
        this.m = (WatchFaceVideoView) viewInflate.findViewById(R$id.video_view);
        this.n = (ImageView) viewInflate.findViewById(R$id.iv_video_play);
        this.o = (COUIButton) viewInflate.findViewById(R$id.add_button);
        if (getBehavior() != null) {
            getBehavior().setDraggable(false);
        }
        setContentView(viewInflate);
        ((ViewGroup) getContentView().getParent()).getChildAt(0).setVisibility(8);
        this.n.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.yto
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
                this.i.z(view);
            }
        });
        this.o.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.zto
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.A(view);
            }
        });
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.auo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws IllegalStateException {
                this.i.B(view);
            }
        });
    }

    private boolean r() {
        return true;
    }

    private void s() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        initView();
        t();
        L();
    }

    private void t() {
        this.l.setLayoutManager(new GridLayoutManager(this.t, 3));
        this.l.addItemDecoration(new GirdSpacesItemDecoration(oth.a(getContext(), 10.0f), oth.a(getContext(), 0.0f)));
        this.l.setAdapter(new FindDetailStyleAdapter(this.t, this.q));
        this.l.setNestedScrollingEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(View view) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        qh6.e(view);
        this.s = true;
        u();
    }

    public final /* synthetic */ void C() {
        N(this.p.isAdded(this.u));
    }

    public final /* synthetic */ void D(DialogInterface dialogInterface, int i) {
        u1.c().a("/watch_face_oplus/main/edit/EditWatchPanelActivity").navigation((Activity) this.t, 2);
        dialogInterface.dismiss();
    }

    public final /* synthetic */ void E() {
        this.k.setGravity(this.k.getLineCount() == 1 ? 17 : 19);
    }

    public final void G() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (v() && r()) {
            boolean z = wrc.d(this.t) && !this.s;
            this.n.setVisibility(z ? 0 : 8);
            if (z) {
                return;
            }
            u();
        }
    }

    public final void H(float f) {
        this.m.setScaleX(f);
        this.m.setScaleY(f);
    }

    public final void I(int i) {
        this.l.setLayoutManager(new GridLayoutManager(this.t, i));
    }

    public void J() {
        new AlertDismissDialog.Builder(this.t).setTitle(this.t.getResources().getString(R$string.watch_face_watch_face_count_touch_max)).setMessage(String.format(Locale.getDefault(), this.t.getString(R$string.watch_face_watch_face_count_touch_max_tips), Integer.valueOf(rnp.j().g(this.w).c().getMaxCount()))).setPositiveButton(this.t.getString(R$string.watch_face_remove_form_my), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.duo
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.D(dialogInterface, i);
            }
        }).setNegativeButton(this.t.getString(R$string.watch_face_cancel), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.euo
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).create().show();
    }

    public final void K() {
        H(1.0f);
        this.i.setVisibility(8);
    }

    public final void M() throws IllegalStateException {
        if (this.m.isPlaying() || !this.s) {
            return;
        }
        hnp.a("WatchFaceFindDetailDialog", "startVideo getChineseName " + this.p.getChineseName());
        this.n.setVisibility(8);
        this.m.start();
    }

    public final void N(boolean z) {
        if (z) {
            this.o.setEnabled(false);
            this.o.setText(this.t.getString(R$string.watch_face_add_watch_faces_already));
        } else {
            this.o.setEnabled(true);
            this.o.setText(this.t.getString(R$string.watch_face_add_watch_faces));
        }
    }

    public final void O(WatchFaceGroupBean watchFaceGroupBean) {
        boolean zA = yqa.a(this.t);
        this.j.setText(zA ? watchFaceGroupBean.getChineseName() : watchFaceGroupBean.getEnglishName());
        this.k.setText(zA ? watchFaceGroupBean.getChineseDesc() : watchFaceGroupBean.getEnglishDesc());
        this.k.post(new Runnable() { // from class: com.oplus.aiunit.vision.xto
            @Override // java.lang.Runnable
            public final void run() {
                this.i.E();
            }
        });
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() throws IllegalStateException {
        super.dismiss();
        F();
    }

    @Override // com.oplus.aiunit.vision.zv4
    public void g8(int i, int i2) {
        Context context;
        if (i != -1 || (context = this.t) == null) {
            return;
        }
        ((Activity) context).runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.cuo
            @Override // java.lang.Runnable
            public final void run() {
                this.i.C();
            }
        });
    }

    @Override // com.oplus.aiunit.vision.zv4
    public String getDeviceMac() {
        return this.u.i();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public void onStart() {
        super.onStart();
        rnp.j().m(this);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    public void onStop() throws IllegalStateException {
        super.onStop();
        this.r = false;
        WatchFaceVideoView watchFaceVideoView = this.m;
        if (watchFaceVideoView != null) {
            watchFaceVideoView.z();
        }
        rnp.j().n(this);
    }

    public final void p(WatchFaceGroupBean watchFaceGroupBean) {
        if (watchFaceGroupBean == null || watchFaceGroupBean.isAdded(this.u)) {
            return;
        }
        String str = watchFaceGroupBean.getPackageName() + "/" + watchFaceGroupBean.getDialKey();
        if (rnp.j().g(this.w).c().checkSelectCount(str)) {
            this.v.h(str, new a(str));
        } else {
            J();
        }
    }

    public final void q(String[] strArr) {
        this.q.clear();
        for (String str : strArr) {
            FindDetailStyleBean findDetailStyleBean = new FindDetailStyleBean();
            findDetailStyleBean.setStyleImgUrl(str);
            this.q.add(findDetailStyleBean);
        }
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog, android.app.Dialog
    public void show() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        super.show();
        if (this.r) {
            M();
        } else {
            G();
        }
    }

    public final void u() throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        if (this.p == null) {
            return;
        }
        this.i.setVisibility(0);
        this.m.setVisibility(0);
        this.m.setVideoPath(this.p.getVideoUrl());
        this.m.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.oplus.aiunit.vision.vto
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer) throws IllegalStateException {
                this.i.x(mediaPlayer);
            }
        });
        this.m.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.oplus.aiunit.vision.wto
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                return this.i.y(mediaPlayer, i, i2);
            }
        });
    }

    public final boolean v() {
        return !TextUtils.isEmpty(this.p.getVideoUrl());
    }

    public final /* synthetic */ boolean w(MediaPlayer mediaPlayer, int i, int i2) {
        hnp.a("WatchFaceFindDetailDialog", "[initVideo] setOnInfoListener what = " + i);
        if (i != 3) {
            return true;
        }
        K();
        return true;
    }

    public final /* synthetic */ void x(MediaPlayer mediaPlayer) throws IllegalStateException {
        hnp.a("WatchFaceFindDetailDialog", "onPrepared getChineseName = " + this.p.getChineseName());
        this.r = true;
        mediaPlayer.setLooping(true);
        if (r()) {
            this.n.setVisibility(8);
            mediaPlayer.start();
        }
        mediaPlayer.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: com.oplus.aiunit.vision.buo
            @Override // android.media.MediaPlayer.OnInfoListener
            public final boolean onInfo(MediaPlayer mediaPlayer2, int i, int i2) {
                return this.i.w(mediaPlayer2, i, i2);
            }
        });
    }

    public final /* synthetic */ boolean y(MediaPlayer mediaPlayer, int i, int i2) throws IllegalStateException {
        WatchFaceVideoView watchFaceVideoView = this.m;
        if (watchFaceVideoView == null) {
            return true;
        }
        watchFaceVideoView.z();
        return true;
    }
}
