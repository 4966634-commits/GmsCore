package com.oplus.aiunit.vision;

import android.app.Activity;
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
import com.heytap.health.operations.router.MedalPublicService;
import com.heytap.health.sport.IDialogService;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class e3h {
    public Context a;
    public BaseFragment b;
    public AlertDialog c;

    public class a extends yv0<CommonBackBean> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            List list;
            f2b.c("ResumeSportPresenter", "continueMoving errorCode:" + commonBackBean.getErrorCode());
            if (commonBackBean.getErrorCode() != 0 || (list = (List) commonBackBean.getObj()) == null || list.size() == 0) {
                return;
            }
            f2b.c("ResumeSportPresenter", "continueMoving mills:" + (System.currentTimeMillis() - ((OneTimeSport) list.get(0)).getTimestamp()));
            if (System.currentTimeMillis() - ((OneTimeSport) list.get(0)).getTimestamp() < 3600000) {
                f2b.c("ResumeSportPresenter", "continueMoving jump to movingActivity");
                e3h.this.q((OneTimeSport) list.get(0));
            } else {
                f2b.c("ResumeSportPresenter", "continueMoving delete last data");
                e3h.this.n((OneTimeSport) list.get(0));
                e3h.this.p((OneTimeSport) list.get(0));
            }
        }
    }

    public class b extends yv0<CommonBackBean> {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.g("ResumeSportPresenter", "deleteTemporaryData errorCode:" + commonBackBean.getErrorCode());
            f2b.c("ResumeSportPresenter", "deleteTemporaryData obj:" + commonBackBean.getObj().toString());
        }
    }

    public class c extends yv0<CommonBackBean> {
        public final /* synthetic */ TrackMetaData i;

        public c(TrackMetaData trackMetaData) {
            this.i = trackMetaData;
        }

        @Override // com.oplus.aiunit.vision.yv0
        public void next(CommonBackBean commonBackBean) {
            f2b.g("ResumeSportPresenter", "saveRecord errorCode:" + commonBackBean.getErrorCode());
            f2b.c("ResumeSportPresenter", "saveRecord List:" + commonBackBean.getObj().toString());
            e3h.this.i();
            ((MedalPublicService) u1.c().a("/operation/medal").navigation()).n(this.i);
            iin.e(jf8.a().getString(com.heytap.health.home.R$string.home_dialog_continue_to_exercise_save_success));
        }
    }

    public e3h(@NonNull Context context, @NonNull BaseFragment baseFragment) {
        this.a = context;
        this.b = baseFragment;
    }

    public final void h() {
        f2b.c("ResumeSportPresenter", "continueMoving enter");
        SportHealthDataAPI.getInstance().readTrackTemp(hnh.l().t("user_ssoid")).h0(oc0.b()).subscribe(new a());
    }

    public final void i() {
        f2b.c("ResumeSportPresenter", "saveRecordAndDelTemporaryData enter");
        hnh.l().D("is_in_motion", false);
        hnh.l().B("user_moving_goal", "");
        ((wdd) SportHealthDataAPI.getInstance().deleteTrackTemp(hnh.l().t("user_ssoid")).D0(mqh.f()).P0(kfh.a(this.b))).subscribe(new b());
    }

    public final boolean j(int i) {
        return new BigDecimal(((double) i) / 1000.0d).compareTo(new BigDecimal(0.2d)) >= 0;
    }

    public final /* synthetic */ void k(OneTimeSport oneTimeSport, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (i == -1) {
            ifc.a();
            n(oneTimeSport);
        } else if (i == -2) {
            i();
        }
    }

    public final /* synthetic */ void l(OneTimeSport oneTimeSport, DialogInterface dialogInterface, int i) {
        p(oneTimeSport);
        this.c.dismiss();
        this.c = null;
        n(oneTimeSport);
    }

    public final /* synthetic */ void m(OneTimeSport oneTimeSport, DialogInterface dialogInterface, int i) {
        ifc.a();
        this.c.dismiss();
        this.c = null;
        n(oneTimeSport);
    }

    public final void n(OneTimeSport oneTimeSport) {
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

    public void o() {
        if (hnh.l().g("is_in_motion")) {
            h();
        }
    }

    public final void p(final OneTimeSport oneTimeSport) {
        f2b.c("ResumeSportPresenter", "enter saveRecord");
        TrackMetaData trackMetaData = (TrackMetaData) nk8.a(oneTimeSport.getMetaData(), TrackMetaData.class);
        if (!j(trackMetaData.getTotalDistance())) {
            if (this.a instanceof Activity) {
                ((IDialogService) u1.c().a("/sports/IDialogService").navigation()).m2(oneTimeSport.getSportMode(), (Activity) this.a, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.d3h
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        this.i.k(oneTimeSport, dialogInterface, i);
                    }
                }).show();
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(oneTimeSport);
        f2b.c("ResumeSportPresenter", "saveRecord sportList size=" + arrayList.size());
        DataInsertOption dataInsertOption = new DataInsertOption();
        dataInsertOption.setDataTable(1004);
        dataInsertOption.setDatas(arrayList);
        SportHealthDataAPI.getInstance().insertSportHealthData(dataInsertOption).subscribe(new c(trackMetaData));
    }

    public final void q(final OneTimeSport oneTimeSport) {
        Context context = this.a;
        if (context == null) {
            this.c = null;
            return;
        }
        View viewInflate = View.inflate(context, com.heytap.health.home.R$layout.home_dialog_abnormal_exit, null);
        ((TextView) viewInflate.findViewById(com.heytap.health.home.R$id.abnormal_exit_tv)).setText(this.a.getString(com.heytap.health.home.R$string.home_dialog_continue_to_exercise));
        AlertDialog alertDialogCreate = new COUIAlertDialogBuilder(this.a).setTitle("").setView(viewInflate).setCancelable(false).setNegativeButton(com.heytap.health.base.R$string.lib_base_dialog_finish, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.b3h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.l(oneTimeSport, dialogInterface, i);
            }
        }).setPositiveButton(com.heytap.health.base.R$string.lib_base_continue, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.c3h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.i.m(oneTimeSport, dialogInterface, i);
            }
        }).create();
        this.c = alertDialogCreate;
        alertDialogCreate.show();
    }
}
