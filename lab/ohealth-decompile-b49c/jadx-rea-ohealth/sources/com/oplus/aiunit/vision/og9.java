package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.heytap.databaseengine.api.SportHealthDataAPI;
import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.TrackMetaData;
import com.heytap.databaseengine.option.DataInsertOption;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.home.PrivacyStateSyncService;
import com.heytap.health.operations.router.MedalPublicService;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class og9 implements pf9 {
    public qf9 i;
    public Context j;
    public PrivacyStateSyncService k;
    public AlertDialog l;

    public class a extends yv0<CommonBackBean> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            List list;
            f2b.c("HomePresenter", "continueMoving errorCode:" + commonBackBean.getErrorCode());
            if (commonBackBean.getErrorCode() != 0 || (list = (List) commonBackBean.getObj()) == null || list.size() == 0) {
                return;
            }
            f2b.c("HomePresenter", "continueMoving mills:" + (System.currentTimeMillis() - ((OneTimeSport) list.get(0)).getTimestamp()));
            if (System.currentTimeMillis() - ((OneTimeSport) list.get(0)).getTimestamp() < 3600000) {
                f2b.c("HomePresenter", "continueMoving jump to movingActivity");
                og9.this.v0((OneTimeSport) list.get(0));
            } else {
                f2b.c("HomePresenter", "continueMoving delete last data");
                og9.this.t0((OneTimeSport) list.get(0));
                og9.this.u0((OneTimeSport) list.get(0));
            }
        }
    }

    public class b extends yv0<CommonBackBean> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.g("HomePresenter", "deleteTemporaryData errorCode:" + commonBackBean.getErrorCode());
            f2b.c("HomePresenter", "deleteTemporaryData obj:" + commonBackBean.getObj().toString());
        }
    }

    public class c extends yv0<CommonBackBean> {
        public final /* synthetic */ TrackMetaData i;

        public c(TrackMetaData trackMetaData) {
            this.i = trackMetaData;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.g("HomePresenter", "saveRecord errorCode:" + commonBackBean.getErrorCode());
            f2b.c("HomePresenter", "saveRecord List:" + commonBackBean.getObj().toString());
            og9.this.p0();
            ((MedalPublicService) u1.c().a("/operation/medal").navigation()).n(this.i);
        }
    }

    public og9(@NonNull Context context, @NonNull qf9 qf9Var) {
        qf9Var.setPresenter(this);
        this.i = qf9Var;
        this.j = context;
        this.k = (PrivacyStateSyncService) u1.c().a("/home/privacyStateSync").navigation();
    }

    @Override // com.oplus.aiunit.vision.pf9
    public void T() {
        f2b.c("HomePresenter", "continueMoving enter");
        SportHealthDataAPI.getInstance().readTrackTemp(hnh.l().t("user_ssoid")).h0(oc0.b()).subscribe(new a());
    }

    @Override // com.oplus.aiunit.vision.pf9
    public void i0() {
        this.k.y3();
    }

    public final void p0() {
        f2b.c("HomePresenter", "saveRecordAndDelTemporaryData enter");
        hnh.l().D("is_in_motion", false);
        hnh.l().B("user_moving_goal", "");
        ((wdd) SportHealthDataAPI.getInstance().deleteTrackTemp(hnh.l().t("user_ssoid")).D0(mqh.f()).P0(kfh.a((BaseFragment) this.i))).subscribe(new b());
    }

    public final boolean q0(int i) {
        return new BigDecimal(((double) i) / 1000.0d).compareTo(new BigDecimal(0.2d)) >= 0;
    }

    public final /* synthetic */ void r0(OneTimeSport oneTimeSport, DialogInterface dialogInterface, int i) {
        u0(oneTimeSport);
        this.l.dismiss();
        this.l = null;
        t0(oneTimeSport);
    }

    public final /* synthetic */ void s0(OneTimeSport oneTimeSport, DialogInterface dialogInterface, int i) {
        ifc.a();
        this.l.dismiss();
        this.l = null;
        t0(oneTimeSport);
    }

    @Override // com.oplus.aiunit.vision.bd1
    public void start() {
    }

    public final void t0(OneTimeSport oneTimeSport) {
        int sportMode = oneTimeSport.getSportMode();
        if (sportMode != 1) {
            if (sportMode != 2) {
                if (sportMode != 10) {
                    switch (sportMode) {
                    }
                    return;
                }
                dxg.h("20105", "3");
                return;
            }
            dxg.h("20105", "1");
            return;
        }
        dxg.h("20105", "2");
    }

    public final void u0(OneTimeSport oneTimeSport) {
        f2b.c("HomePresenter", "enter saveRecord");
        TrackMetaData trackMetaData = (TrackMetaData) nk8.a(oneTimeSport.getMetaData(), TrackMetaData.class);
        if (!q0(trackMetaData.getTotalDistance())) {
            p0();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(oneTimeSport);
        f2b.c("HomePresenter", "saveRecord sportList size=" + arrayList.size());
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1004);
        dataInsertOption.setDatas(arrayList);
        SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).subscribe(new c(trackMetaData));
    }

    public void v0(final OneTimeSport oneTimeSport) {
        Context context = this.j;
        if (context == null) {
            this.l = null;
            return;
        }
        View viewInflate = View.inflate(context, com.heytap.health.home.R$layout.home_dialog_abnormal_exit, null);
        ((TextView) viewInflate.findViewById(com.heytap.health.home.R$id.abnormal_exit_tv)).setText(this.j.getString(com.heytap.health.home.R$string.home_dialog_continue_to_exercise));
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this.j).setTitle("").setView(viewInflate).setCancelable(false).setNegativeButton(com.heytap.health.base.R$string.lib_base_dialog_finish, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.mg9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.r0(oneTimeSport, dialogInterface, i);
            }
        }).setPositiveButton(com.heytap.health.base.R$string.lib_base_continue, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ng9
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.s0(oneTimeSport, dialogInterface, i);
            }
        }).create();
        this.l = alertDialogCreate;
        alertDialogCreate.show();
    }
}
