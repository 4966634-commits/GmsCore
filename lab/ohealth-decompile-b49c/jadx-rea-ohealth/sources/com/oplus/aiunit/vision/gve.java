package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import com.heytap.health.band.settings.sporthealthsetting.appsedit.AppsEditActivity;
import com.heytap.health.band.settings.sporthealthsetting.raisewrist.RaiseWristActivity;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.wearable.music.proto.MusicProto;
import com.oplus.aiunit.vision.kq4;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class gve implements ave {
    public bve i;
    public Bundle j;
    public String k;
    public bec l;
    public rkf m;

    public class a extends yv0<Boolean> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(Boolean bool) {
            gve.this.i.t4(gve.this.r0());
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            gve.this.i.t4(gve.this.r0());
        }
    }

    public class b implements kp4 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void a(@NonNull String str, @NonNull MessageEvent messageEvent) {
            try {
                MusicProto.DeviceMusicControlConfig from = MusicProto.DeviceMusicControlConfig.parseFrom(messageEvent.getData());
                boolean zH = hnh.l().h("key_band_music_control" + gve.this.k, true);
                f2b.c("PreferencePresenter", "localState: " + zH + ", bandState: " + from.getShowControlView());
                if (from.getShowControlView() != zH) {
                    hnh.l().D("key_band_music_control" + gve.this.k, from.getShowControlView());
                    gve.this.i.t4(gve.this.r0());
                }
            } catch (Exception e) {
                f2b.g("PreferencePresenter", e.getMessage());
            }
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(@NonNull DMCallException dMCallException) {
            gve.this.i.t4(gve.this.r0());
        }
    }

    public gve(bve bveVar, Bundle bundle) {
        this.i = bveVar;
        this.j = bundle;
        String string = bundle.getString("settingsDeviceMac");
        this.k = string;
        this.l = bec.c(string);
        this.m = new rkf(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v0(boolean z, add addVar) throws Throwable {
        boolean zG = k11.a().g(z);
        if (zG) {
            hnh.l().D("key_band_music_control" + this.k, z);
        }
        addVar.onNext(Boolean.valueOf(zG));
    }

    private void x0() {
        lo4.devicePrimary.callApi.h(this.k, e5c.d(), new b(), new kq4.b(8, 16), 0L, 0);
    }

    @Override // com.oplus.aiunit.vision.ave
    public void L(final int i) {
        if (!lo4.managerApi.isConnected(this.k)) {
            iin.e(ed7.c(com.heytap.health.band.R$string.band_settings_toast_disconnected_with_watch));
            this.i.h7(false, null);
        } else {
            this.l.e(i);
            this.l.d();
            ((wdd) ocd.q(new odd() { // from class: com.oplus.aiunit.vision.dve
                @Override // com.oplus.aiunit.vision.odd
                public final void a(add addVar) {
                    addVar.onNext(Boolean.valueOf(k11.a().b(q1f.a(i))));
                }
            }).D0(mqh.d()).h0(oc0.b()).P0(kfh.b((LifecycleOwner) this.i.getContext()))).d(new a04() { // from class: com.oplus.aiunit.vision.eve
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.w0((Boolean) obj);
                }
            });
        }
    }

    @Override // com.oplus.aiunit.vision.ave
    public int Q() {
        return this.l.a();
    }

    @Override // com.oplus.aiunit.vision.ave
    public void a(int i) {
        if (!lo4.managerApi.isConnected(this.k)) {
            iin.e(ed7.c(com.heytap.health.band.R$string.band_settings_toast_disconnected_with_watch));
            return;
        }
        if (i == -4) {
            Intent intent = new Intent(this.i.getContext(), (Class<?>) AppsEditActivity.class);
            intent.putExtra("settingsDeviceMacBundle", this.j);
            this.i.getContext().startActivity(intent);
            dxg.f("1000700");
            return;
        }
        if (i == -3) {
            Intent intent2 = new Intent(this.i.getContext(), (Class<?>) RaiseWristActivity.class);
            intent2.putExtra("settingsDeviceMacBundle", this.j);
            intent2.putExtra("RAISE_WRIST_MODE", 2);
            this.i.getContext().startActivityForResult(intent2, 2);
            return;
        }
        if (i != -2) {
            if (i != -1) {
                return;
            }
            this.i.D1();
        } else {
            Intent intent3 = new Intent(this.i.getContext(), (Class<?>) RaiseWristActivity.class);
            intent3.putExtra("settingsDeviceMacBundle", this.j);
            intent3.putExtra("RAISE_WRIST_MODE", 1);
            this.i.getContext().startActivityForResult(intent3, 1);
            dxg.f("1000900");
        }
    }

    @Override // com.oplus.aiunit.vision.ave
    public void c0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(u0());
        arrayList.add(t0());
        arrayList.add(s0());
        arrayList.add(q0());
        arrayList.add(r0());
        x0();
        this.i.f7(arrayList);
    }

    @Override // com.oplus.aiunit.vision.ave
    public void d(int i, int i2, @Nullable Intent intent) {
        if (i2 != -1) {
            return;
        }
        if (i == 1) {
            this.i.t4(t0());
        } else if (i == 2) {
            this.i.t4(s0());
        }
    }

    @Override // com.oplus.aiunit.vision.ave
    public void g(int i, final boolean z) {
        if (i == -5) {
            if (lo4.managerApi.isConnected(this.k)) {
                ((wdd) ocd.q(new odd() { // from class: com.oplus.aiunit.vision.fve
                    @Override // com.oplus.aiunit.vision.odd
                    public final void a(add addVar) throws Throwable {
                        this.a.v0(z, addVar);
                    }
                }).D0(mqh.d()).h0(oc0.b()).P0(kfh.b((LifecycleOwner) this.i.getContext()))).subscribe(new a());
                return;
            }
            f2b.v("PreferencePresenter", "disconnected from " + this.k + "; switch fail");
            iin.e(ed7.c(com.heytap.health.band.R$string.band_settings_toast_disconnected_with_watch));
            this.i.t4(r0());
        }
    }

    public final zue q0() {
        zue zueVar = new zue();
        zueVar.h(-4);
        zueVar.k(ed7.c(com.heytap.health.band.R$string.band_settings_apps));
        zueVar.g(ed7.c(com.heytap.health.band.R$string.band_settings_app_description));
        zueVar.j(false);
        return zueVar;
    }

    public final zue r0() {
        zue zueVar = new zue();
        zueVar.h(-5);
        zueVar.k(ed7.c(com.heytap.health.band.R$string.band_settings_music_controller));
        zueVar.g(ed7.c(com.heytap.health.band.R$string.band_settings_music_controller_description));
        zueVar.j(true);
        zueVar.i(hnh.l().h("key_band_music_control" + this.k, true));
        return zueVar;
    }

    public final zue s0() {
        zue zueVar = new zue();
        zueVar.h(-3);
        zueVar.k(ed7.c(com.heytap.health.band.R$string.band_settings_night_mode));
        ftc ftcVarB = this.m.b();
        if (ftcVarB.f()) {
            zueVar.g(rdn.a(ftcVarB.e()) + " - " + rdn.a(ftcVarB.c()));
        } else {
            zueVar.g(ed7.c(com.heytap.health.band.R$string.band_settings_already_off));
        }
        zueVar.j(false);
        return zueVar;
    }

    public final zue t0() {
        zue zueVar = new zue();
        zueVar.h(-2);
        zueVar.k(ed7.c(com.heytap.health.band.R$string.band_settings_raise_hand));
        qkf qkfVarC = this.m.c();
        if (!qkfVarC.g()) {
            zueVar.g(ed7.c(com.heytap.health.band.R$string.band_settings_already_off));
        } else if (qkfVarC.f()) {
            zueVar.g(ed7.c(com.heytap.health.band.R$string.band_raisewrist_allday));
        } else {
            zueVar.g(rdn.a(qkfVarC.e()) + " - " + rdn.a(qkfVarC.c()));
        }
        zueVar.j(false);
        return zueVar;
    }

    public final zue u0() {
        zue zueVar = new zue();
        zueVar.h(-1);
        zueVar.k(ed7.c(com.heytap.health.band.R$string.band_settings_wearing));
        zueVar.g(ed7.c(this.l.a() == 0 ? com.heytap.health.watchpair.R$string.oobe_setting_hand_left : com.heytap.health.watchpair.R$string.oobe_setting_hand_right));
        zueVar.j(false);
        return zueVar;
    }

    public final /* synthetic */ void w0(Boolean bool) throws Throwable {
        this.i.h7(bool.booleanValue(), u0());
    }
}
