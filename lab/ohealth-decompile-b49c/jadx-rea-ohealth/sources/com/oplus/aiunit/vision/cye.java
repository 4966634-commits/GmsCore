package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.panel.COUIBottomSheetDialog;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.watch.watchapp.proto.WatchAppProto$PrivacyAgreement;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class cye {

    public class a implements ft9<WatchAppProto$PrivacyAgreement> {
        public final /* synthetic */ WeakReference a;
        public final /* synthetic */ int b;

        public a(WeakReference weakReference, int i) {
            this.a = weakReference;
            this.b = i;
        }

        @Override // com.oplus.aiunit.vision.ft9
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(WatchAppProto$PrivacyAgreement watchAppProto$PrivacyAgreement) {
            Context context = (Context) this.a.get();
            if (cye.f(context) || watchAppProto$PrivacyAgreement.getIsAgree()) {
                return;
            }
            cye.h(context, this.b);
        }

        @Override // com.oplus.aiunit.vision.ft9
        public void onFail(int i) {
            cro.d("PrivacyAgreementHelper", "[checkPrivacyAgreement] errorCode " + i);
        }
    }

    public class b implements ft9<WatchAppProto$PrivacyAgreement> {
        @Override // com.oplus.aiunit.vision.ft9
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(WatchAppProto$PrivacyAgreement watchAppProto$PrivacyAgreement) {
        }

        @Override // com.oplus.aiunit.vision.ft9
        public void onFail(int i) {
            cro.d("PrivacyAgreementHelper", "[sendPullWatchPrivacyAgreementMsg] errorCode " + i);
        }
    }

    public static /* synthetic */ void a(COUIBottomSheetDialog cOUIBottomSheetDialog, View view) {
        if (cOUIBottomSheetDialog.isShowing()) {
            cOUIBottomSheetDialog.dismiss();
        }
        g();
    }

    public static /* synthetic */ void b(Context context, int i) {
        if (f(context)) {
            return;
        }
        i(context, i);
    }

    public static void e(Context context, int i) {
        tk0.d().h(dye.b(new a(new WeakReference(context), i)));
    }

    public static boolean f(Context context) {
        if (context == null) {
            return true;
        }
        if (!(context instanceof Activity)) {
            return false;
        }
        Activity activity = (Activity) context;
        return activity.isFinishing() || activity.isDestroyed();
    }

    public static void g() {
        tk0.d().h(dye.a(new b()));
    }

    public static void h(final Context context, final int i) {
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.aye
            @Override // java.lang.Runnable
            public final void run() {
                cye.b(context, i);
            }
        });
    }

    public static void i(Context context, int i) {
        final COUIBottomSheetDialog cOUIBottomSheetDialog = new COUIBottomSheetDialog(context, com.support.panel.R$style.DefaultBottomSheetDialog);
        cOUIBottomSheetDialog.setCancelable(true);
        cOUIBottomSheetDialog.setCanceledOnTouchOutside(true);
        cOUIBottomSheetDialog.getBehavior().setDraggable(true);
        View viewInflate = View.inflate(context, com.heytap.health.device_app_store.impl.R$layout.watch_app_dialog_privacy_agreement, null);
        ((COUIButton) viewInflate.findViewById(com.heytap.health.device_app_store.impl.R$id.cb_try_to_look)).setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.bye
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                cye.a(cOUIBottomSheetDialog, view);
            }
        });
        ((ImageView) viewInflate.findViewById(com.heytap.health.device_app_store.impl.R$id.iv_guide_tips)).setImageResource(i == 0 ? com.heytap.health.device_app_store.impl.R$drawable.watch_app_ic_privacyment_tips : com.heytap.health.device_app_store.impl.R$drawable.watch_app_ic_round_privacyment_tips);
        cOUIBottomSheetDialog.setContentView(viewInflate);
        cOUIBottomSheetDialog.show();
    }
}
