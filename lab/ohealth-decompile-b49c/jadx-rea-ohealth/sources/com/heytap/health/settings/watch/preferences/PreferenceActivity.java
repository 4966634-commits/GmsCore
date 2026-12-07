package com.heytap.health.settings.watch.preferences;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.COUILinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.band.R$id;
import com.heytap.health.band.R$layout;
import com.heytap.health.band.R$string;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.settings.watch.preferences.PreferenceAdapter;
import com.heytap.health.settings.watch.preferences.controlcenter.ControlCenterActivity;
import com.heytap.health.settings.watch.preferences.quickcenter.QuickCenterActivity;
import com.heytap.wearable.music.proto.MusicProto;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.d7b;
import com.oplus.aiunit.vision.e5c;
import com.oplus.aiunit.vision.ed7;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.kfh;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.kq4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.mz0;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.wdd;
import com.oplus.aiunit.vision.yv0;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

/* loaded from: classes11.dex */
public class PreferenceActivity extends BaseActivity implements PreferenceAdapter.d {
    public RecyclerView i;
    public PreferenceAdapter j;
    public Bundle k;
    public String l;
    public String m;
    public PreferenceViewModel n;

    public class a extends yv0<Boolean> {
        public final /* synthetic */ boolean i;

        public a(boolean z) {
            this.i = z;
        }

        @Override // com.oplus.aiunit.vision.yv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void next(Boolean bool) {
            PreferenceActivity.this.j.v(PreferenceActivity.this.n.s(this.i));
        }

        @Override // com.oplus.aiunit.vision.yv0, com.oplus.aiunit.vision.bed
        public void onError(Throwable th) {
            super.onError(th);
            PreferenceActivity.this.j.v(PreferenceActivity.this.n.r(PreferenceActivity.this.l));
        }
    }

    public class b implements kp4 {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void a(@NonNull String str, @NonNull MessageEvent messageEvent) {
            try {
                final MusicProto.DeviceMusicControlConfig from = MusicProto.DeviceMusicControlConfig.parseFrom(messageEvent.getData());
                boolean zH = hnh.l().h("key_band_music_control/" + PreferenceActivity.this.l, true);
                f2b.c("PreferenceActivity", "localState: " + zH + ", bandState: " + from.getShowControlView());
                if (from.getShowControlView() != zH) {
                    hnh.l().D("key_band_music_control/" + PreferenceActivity.this.l, from.getShowControlView());
                    PreferenceActivity.this.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.vue
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.i.f(from);
                        }
                    });
                }
            } catch (Exception e) {
                f2b.g("PreferenceActivity", e.getMessage());
            }
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(@NonNull DMCallException dMCallException) {
            PreferenceActivity.this.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.uue
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.e();
                }
            });
        }

        public final /* synthetic */ void e() {
            PreferenceActivity.this.j.v(PreferenceActivity.this.n.r(PreferenceActivity.this.l));
        }

        public final /* synthetic */ void f(MusicProto.DeviceMusicControlConfig deviceMusicControlConfig) {
            PreferenceActivity.this.j.v(PreferenceActivity.this.n.s(deviceMusicControlConfig.getShowControlView()));
        }
    }

    @SuppressLint({"AutoDispose"})
    private void initView() {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getString(R$string.band_settings_band_preference));
        initToolbar(this.mToolbar, true);
        this.i = (RecyclerView) findViewById(R$id.rv_settings);
        PreferenceAdapter preferenceAdapter = new PreferenceAdapter(this.n.t(this.l));
        this.j = preferenceAdapter;
        preferenceAdapter.setOnItemClickListener(this);
        this.i.setLayoutManager(new COUILinearLayoutManager(this.mContext, 1, false));
        this.i.setAdapter(this.j);
        ua();
    }

    private void ta() {
        this.n = (PreferenceViewModel) ViewModelProviders.of(this).get(PreferenceViewModel.class);
        if (getIntent() == null) {
            f2b.v("PreferenceActivity", "mBundle is null");
            finish();
        } else {
            Bundle bundleExtra = getIntent().getBundleExtra("settingsDeviceMacBundle");
            this.k = bundleExtra;
            this.l = bundleExtra.getString("settingsDeviceMac");
            this.m = this.k.getString("settingsDeviceMacType");
        }
    }

    @Override // com.heytap.health.settings.watch.preferences.PreferenceAdapter.d
    public void a(int i) {
        if (!lo4.managerApi.isConnected(this.l)) {
            iin.e(ed7.c(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
            return;
        }
        if (i == 1) {
            Intent intent = new Intent(this, (Class<?>) ControlCenterActivity.class);
            intent.putExtra("settingsDeviceMacBundle", this.k);
            startActivity(intent);
        } else {
            if (i != 2) {
                return;
            }
            Intent intent2 = new Intent(this, (Class<?>) QuickCenterActivity.class);
            intent2.putExtra("settingsDeviceMacBundle", this.k);
            startActivity(intent2);
        }
    }

    @Override // com.heytap.health.settings.watch.preferences.PreferenceAdapter.d
    public void g(int i, final boolean z) {
        if (i == 3) {
            if (lo4.managerApi.isConnected(this.l)) {
                ((wdd) ocd.q(new odd() { // from class: com.oplus.aiunit.vision.rue
                    @Override // com.oplus.aiunit.vision.odd
                    public final void a(add addVar) throws Throwable {
                        this.a.sa(z, addVar);
                    }
                }).D0(mqh.d()).h0(oc0.b()).P0(kfh.b(this))).subscribe(new a(z));
                return;
            }
            f2b.v("PreferenceActivity", "disconnected from " + d7b.a(this.l) + "; switch fail");
            iin.e(ed7.c(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
            this.j.v(this.n.s(z ^ true));
        }
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.band_sport_health_settings);
        ta();
        initView();
    }

    public final /* synthetic */ void sa(boolean z, add addVar) throws Throwable {
        boolean zV = mz0.h().v(z);
        if (zV) {
            hnh.l().D("key_band_music_control/" + this.l, z);
        }
        addVar.onNext(Boolean.valueOf(zV));
    }

    public final void ua() {
        lo4.devicePrimary.callApi.h(this.l, e5c.d(), new b(), new kq4.b(8, 16), 0L, 0);
    }
}
