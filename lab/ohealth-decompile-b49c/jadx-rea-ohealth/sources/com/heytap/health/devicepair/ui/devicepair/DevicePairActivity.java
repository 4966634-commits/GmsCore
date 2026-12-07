package com.heytap.health.devicepair.ui.devicepair;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.os.Binder;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.media3.exoplayer.ExoPlayer;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.NavCallback;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.BaseOobeActivity;
import com.heytap.health.base.R$id;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.devicemanager.client.call.DMCallException;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicepair.manager.params.PairParams;
import com.heytap.health.devicepair.ui.wearospair.PairGuideActivity;
import com.heytap.health.protocol.iwatch.IWatch$RetryResult;
import com.heytap.health.service.PairService;
import com.heytap.health.watchpair.R$color;
import com.heytap.health.watchpair.R$drawable;
import com.heytap.health.watchpair.R$layout;
import com.heytap.health.watchpair.R$menu;
import com.heytap.health.watchpair.R$raw;
import com.heytap.health.watchpair.R$string;
import com.heytap.health.watchpair.ability.OobeAbility;
import com.heytap.health.watchpair.view.OobeLayoutView;
import com.heytap.health.watchpair.view.PairFailView;
import com.heytap.health.watchpair.view.WatchView;
import com.heytap.health.watchpair.watchconnect.pair.pair.CommonProblemActivity;
import com.oplus.aiunit.vision.al0;
import com.oplus.aiunit.vision.bm;
import com.oplus.aiunit.vision.d5c;
import com.oplus.aiunit.vision.g5d;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.hgd;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.kq4;
import com.oplus.aiunit.vision.kx1;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.n16;
import com.oplus.aiunit.vision.nsa;
import com.oplus.aiunit.vision.o1e;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.x16;
import com.oplus.aiunit.vision.xkd;
import com.oplus.aiunit.vision.yx1;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public class DevicePairActivity extends BaseOobeActivity implements View.OnClickListener, hgd {
    public PairFailView W;
    public OobeLayoutView Y;
    public WatchView Z;
    public OobeAbility.b d0;
    public String f0;
    public PairParams g0;
    public PairFailView n;
    public PairFailView o;
    public PairFailView p;
    public DevicePageLayout q;
    public PairFailView r;
    public PairFailView s;
    public PairFailView t;
    public x16 u;
    public long v;
    public kx1 w;
    public final int x = 0;
    public final int y = 2;
    public final int z = 4;
    public final int A = 8;
    public final int B = 16;
    public final int C = 32;
    public final int D = 64;
    public final int E = 128;
    public final int F = 256;
    public final int G = 512;
    public final int H = 1024;
    public final int I = 2048;
    public final int L = 4096;
    public final int M = 8192;
    public final int Q = 16384;
    public final int R = 32768;
    public Binder X = new Binder();
    public boolean e0 = true;

    public class a extends NavCallback {
        public a() {
        }

        @Override // com.alibaba.android.arouter.facade.callback.NavCallback, com.alibaba.android.arouter.facade.callback.NavigationCallback
        public void onArrival(Postcard postcard) {
            bm.a().j(DevicePairActivity.this);
        }
    }

    public class b extends ClickableSpan {
        public b() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View view) {
            Intent intent = new Intent(DevicePairActivity.this, (Class<?>) CommonProblemActivity.class);
            intent.setFlags(335544320);
            DevicePairActivity.this.startActivity(intent);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        @SuppressLint({"ResourceType"})
        public void updateDrawState(@NonNull TextPaint textPaint) {
            super.updateDrawState(textPaint);
            textPaint.setColor(DevicePairActivity.this.getResources().getColor(R$color.oobe_family_use_statement_tip_content));
            textPaint.setUnderlineText(false);
        }
    }

    public class c implements kx1.b {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.kx1.b
        public void a() {
            DevicePairActivity.this.u.x();
        }

        @Override // com.oplus.aiunit.vision.kx1.b
        public void b() {
            DevicePairActivity.this.ib();
        }
    }

    public class d implements kp4 {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void a(@NonNull String str, @NonNull final MessageEvent messageEvent) {
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.q16
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.f(messageEvent);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.kp4
        public void b(@NonNull DMCallException dMCallException) {
            gp4.b("DevicePairActivity", "retry result fail " + dMCallException.getMessage());
            ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.r16
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.e();
                }
            });
        }

        public final /* synthetic */ void e() {
            DevicePairActivity.this.Ya();
        }

        public final /* synthetic */ void f(MessageEvent messageEvent) {
            try {
                IWatch$RetryResult from = IWatch$RetryResult.parseFrom(messageEvent.getData());
                gp4.d("DevicePairActivity", "retry result " + o1e.c(from));
                DevicePairActivity.this.g0.setId(from.getDeviceId());
                DevicePairActivity.this.g0.setR1(from.getR1());
                DevicePairActivity.this.g0.setKey(from.getKey());
                DevicePairActivity.this.Tb();
            } catch (Exception e) {
                gp4.b("DevicePairActivity", "parse retry result fail " + e.getMessage());
                DevicePairActivity.this.Ya();
            }
        }
    }

    private void fb() {
        x16 x16Var = new x16(this, this.g0);
        this.u = x16Var;
        x16Var.j();
    }

    private void initView() throws Resources.NotFoundException {
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle("");
        this.mToolbar.setIsTitleCenterStyle(true);
        int iIndexOf = 0;
        initToolbar(this.mToolbar, false);
        DevicePageLayout devicePageLayout = (DevicePageLayout) findViewById(com.heytap.health.watchpair.R$id.dpl_layout);
        this.q = devicePageLayout;
        devicePageLayout.setCurrentPageType(DevicePageType.NETWORK_ERROR);
        this.q.f(this, 1000L);
        PairFailView pairFailView = (PairFailView) findViewById(com.heytap.health.watchpair.R$id.fail_view_tip);
        this.p = pairFailView;
        int i = R$drawable.oobe_fail_error;
        pairFailView.setTopImg(i);
        this.p.o(getString(R$string.oobe_exit_pair), "");
        this.p.setFirstOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.h16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.lambda$initView$0(view);
            }
        });
        PairFailView pairFailView2 = (PairFailView) findViewById(com.heytap.health.watchpair.R$id.rl_account_device_notmatch);
        this.o = pairFailView2;
        pairFailView2.setTopImg(i);
        this.o.o(getString(R$string.oobe_pair_exit_login), "");
        this.o.setFirstOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.m16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.kb(view);
            }
        });
        PairFailView pairFailView3 = (PairFailView) findViewById(com.heytap.health.watchpair.R$id.fail_layout);
        this.n = pairFailView3;
        pairFailView3.setTopImg(i);
        this.n.p(getString(R$string.oobe_pair_default), "");
        Boolean bool = (Boolean) ur5.e(this.l).a(new n16());
        if (bool.booleanValue()) {
            this.n.o(getString(R$string.oobe_setpass_ofwear_connect_again), getString(com.heytap.health.base.R$string.lib_base_device_exist));
            this.n.setFirstOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.o16
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.ob(view);
                }
            });
            this.n.setSecondOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.p16
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.pb(view);
                }
            });
        } else {
            this.n.o(getString(R$string.oobe_setpass_ofwear_connect_again), getString(R$string.oobe_pair_question));
            this.n.setFirstOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.a16
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.qb(view);
                }
            });
            this.n.setSecondOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.b16
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.i.rb(view);
                }
            });
        }
        StringBuilder sb = new StringBuilder();
        this.n.getTvTitleTip().setGravity(GravityCompat.START);
        if (bool.booleanValue()) {
            sb.append(getString(R$string.oobe_iwatch_pair_fail_tips));
            sb.append("\n");
            sb.append(getString(R$string.oobe_iwatch_pair_fail_tips1));
            sb.append("\n");
            sb.append(getString(R$string.oobe_iwatch_pair_fail_tips2));
            sb.append("\n");
            sb.append(getString(R$string.oobe_iwatch_pair_fail_tips3));
            sb.append("\n\n");
            sb.append(getString(R$string.oobe_iwatch_pair_fail_retry_tips));
            sb.append("\n");
            sb.append(getString(R$string.oobe_iwatch_pair_fail_retry_tips1, "[[ICON]]"));
            sb.append("\n");
            sb.append(getString(R$string.oobe_iwatch_pair_fail_retry_tips2, "[[ICON]]"));
            ArrayList arrayList = new ArrayList();
            while (iIndexOf != -1) {
                iIndexOf = sb.indexOf("[[ICON]]", iIndexOf);
                if (iIndexOf != -1) {
                    Integer numValueOf = Integer.valueOf(iIndexOf);
                    iIndexOf += 8;
                    arrayList.add(new Pair<>(numValueOf, Integer.valueOf(iIndexOf)));
                }
            }
            gp4.a("DevicePairActivity", "find index " + arrayList.toString());
            gb(this.n.getTvTitleTip(), sb.toString(), R$drawable.oobe_icon_info, arrayList);
        } else {
            String str = String.format(Locale.getDefault(), this.mContext.getResources().getString(R$string.oobe_retry_operation_2_ex), TextUtils.isEmpty(this.f0) ? (String) ur5.e(this.l).a(new Function1() { // from class: com.oplus.aiunit.vision.c16
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return this.i.sb((DeviceModel) obj);
                }
            }) : this.f0);
            String string = getResources().getString(R$string.oobe_pair_question);
            sb.append(getString(com.heytap.health.base.R$string.lib_base_retry_operation));
            sb.append("\n\n");
            sb.append(getString(R$string.oobe_retry_operation_1));
            sb.append("\n\n");
            sb.append(str);
            sb.append("\n\n");
            sb.append(getResources().getString(R$string.oobe_retry_operation_other, string));
            Db(this.n.getTvTitleTip(), sb.toString(), string, new b());
        }
        PairFailView pairFailView4 = (PairFailView) findViewById(com.heytap.health.watchpair.R$id.pair_no_bluetooth_layout);
        this.r = pairFailView4;
        int i2 = R$drawable.oobe_fail_error;
        pairFailView4.setTopImg(i2);
        this.r.p(getString(R$string.oobe_pair_default), getString(com.heytap.health.base.R$string.oobe_permmision_bluetooth_enable_message));
        this.r.o(getString(R$string.oobe_permmision_bluetooth_enable_positive_button), "");
        this.r.setFirstOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.d16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.tb(view);
            }
        });
        PairFailView pairFailView5 = (PairFailView) findViewById(com.heytap.health.watchpair.R$id.pair_other_layout_by_rots);
        this.s = pairFailView5;
        pairFailView5.setTopImg(R$drawable.oobe_reset_img);
        this.s.setFirstOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.e16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.ub(view);
            }
        });
        PairFailView pairFailView6 = (PairFailView) findViewById(com.heytap.health.watchpair.R$id.rl_update_container);
        this.t = pairFailView6;
        pairFailView6.setTopImg(R$drawable.oobe_fail_tip);
        this.t.p(getString(R$string.oobe_pair_update_des), "");
        this.t.o(getString(R$string.oobe_pair_update_now), getString(R$string.oobe_pair_update_later));
        this.t.setFirstOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.i16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.vb(view);
            }
        });
        this.t.setSecondOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.j16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.lb(view);
            }
        });
        OobeLayoutView oobeLayoutView = (OobeLayoutView) findViewById(com.heytap.health.watchpair.R$id.pair_layout);
        this.Y = oobeLayoutView;
        oobeLayoutView.setStepIcon(Integer.valueOf(R$raw.oobe_bluetooth));
        this.Y.d(new nsa(R$layout.layou_oobe_pair, new Function1() { // from class: com.oplus.aiunit.vision.k16
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.mb((ConstraintLayout.LayoutParams) obj);
            }
        }));
        WatchView watchView = (WatchView) this.Y.findViewById(com.heytap.health.watchpair.R$id.watchview);
        this.Z = watchView;
        watchView.E(this.k, this.l);
        PairFailView pairFailView7 = (PairFailView) findViewById(com.heytap.health.watchpair.R$id.root_migrate_layout);
        this.W = pairFailView7;
        pairFailView7.setTopImg(i2);
        this.W.setFirstOnclicklistener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.l16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.i.nb(view);
            }
        });
        this.W.o(getString(R$string.oobe_pair_device_sure), "");
    }

    public void Ab() {
        if (Wa(bb().M1(this.Z))) {
            this.Z.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.oplus.aiunit.vision.f16
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer) {
                    this.i.wb(mediaPlayer);
                }
            });
        } else {
            Gb();
        }
    }

    public void Bb() {
        if (Wa(bb().I2(this.Z))) {
            this.Z.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.oplus.aiunit.vision.g16
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer) {
                    this.i.xb(mediaPlayer);
                }
            });
        } else {
            jb();
        }
    }

    public void Cb() {
        lo4.businessApi.addPairMonitor(this.X, this.k, this.l);
        startService(new Intent(this, (Class<?>) PairService.class));
    }

    public final void Db(TextView textView, String str, String str2, ClickableSpan clickableSpan) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        Matcher matcher = Pattern.compile(str2).matcher(str);
        if (matcher.find()) {
            spannableStringBuilder.setSpan(clickableSpan, matcher.start(), matcher.end(), 33);
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public void Eb(String str, String str2) {
        this.o.p(str, str2);
        Ob(2048);
    }

    public void Fb(String str, boolean z) {
        this.Y.getTvTitle().setText(R$string.oobe_pair_start);
        this.Y.getTvTitleTip().setText(str);
        if (z) {
            bb().C3(this.Z);
        }
    }

    public final void Gb() {
        Lb();
    }

    public void Hb() {
        this.u.t();
        Ob(8);
    }

    public void Ib() {
        Ob(16);
    }

    public void Jb() {
        Ob(4);
        this.n.o(getString(R$string.oobe_pair_device_sure), "");
        this.n.p(getString(R$string.pair_ptc_need_update), getString(R$string.pair_ptc_not_support_second_tips));
    }

    public void Kb(String str, String str2, String str3) {
        this.s.p(str, str2);
        this.s.o(str3, "");
        Ob(256);
    }

    public final void Lb() {
        Ob(4);
    }

    public void Mb() {
        this.Y.getTvTitle().setText(R$string.oobe_pair_ready);
        this.Y.getTvTitleTip().setText("");
        bb().m4(this.Z);
        Ob(2);
    }

    public void Nb() {
        Ob(1024);
    }

    public final void Ob(int i) {
        Node nodeByMac;
        gp4.a("DevicePairActivity", "showSpecifyView viewFlag:" + i);
        boolean zXa = Xa(i, 2);
        this.Y.setVisibility(zXa ? 0 : 8);
        boolean zXa2 = Xa(i, 32);
        this.W.setVisibility(zXa2 ? 0 : 8);
        boolean zXa3 = Xa(i, 128);
        this.t.setVisibility(zXa3 ? 0 : 8);
        boolean z = (i == 0 || zXa2 || zXa || zXa3 || Xa(i, 1024)) ? false : true;
        this.mToolbar.setVisibility(z ? 0 : 8);
        za(z);
        this.n.setVisibility(Xa(i, 4) ? 0 : 8);
        TextView tvTitle = this.n.getTvTitle();
        int i2 = R$string.oobe_pair_default;
        tvTitle.setText(getString(i2));
        ip4 ip4Var = lo4.managerApi;
        String activeNodeId = ip4Var.getActiveNodeId();
        if (activeNodeId != null && (nodeByMac = ip4Var.getNodeByMac(activeNodeId)) != null) {
            String errorMsg = nodeByMac.getErrorMsg();
            if (!TextUtils.isEmpty(errorMsg)) {
                this.n.getTvTitle().setText(getString(i2) + "(" + errorMsg + ")");
            }
        }
        this.r.setVisibility(Xa(i, 8) ? 0 : 8);
        this.s.setVisibility(Xa(i, 256) ? 0 : 8);
        this.o.setVisibility(Xa(i, 2048) ? 0 : 8);
        this.p.setVisibility(Xa(i, 4096) ? 0 : 8);
        if (Xa(i, 16)) {
            this.q.setVisibility(0);
            this.q.setCurrentPageType(DevicePageType.NETWORK_ERROR);
        } else if (!Xa(i, 1024)) {
            this.q.setVisibility(8);
        } else {
            this.q.setVisibility(0);
            this.q.setCurrentPageType(DevicePageType.LOADING);
        }
    }

    public void Pb(String str) {
        Ob(4096);
        this.p.p(getString(R$string.oobe_pair_default), str);
    }

    public void Qb() {
        Ob(128);
    }

    public void Rb() {
        Ob(512);
    }

    public void Sb() {
        if (((Boolean) ur5.e(this.l).a(new n16())).booleanValue()) {
            xkd.G(this);
        } else {
            xkd.M(this);
        }
    }

    public final void Tb() {
        if (this.w == null) {
            kx1 kx1VarO = kx1.o(this, false);
            this.w = kx1VarO;
            kx1VarO.A(new c());
        }
        this.w.C(this.l);
        this.w.F();
    }

    public final boolean Wa(boolean z) {
        return z && this.Y.getVisibility() == 0;
    }

    public final boolean Xa(int i, int i2) {
        return (i & i2) != 0;
    }

    public void Ya() {
        ib();
    }

    public void Za(boolean z) {
        ab(z, true, null);
    }

    public void ab(boolean z, boolean z2, NavigationCallback navigationCallback) {
        xkd.s(this, z, z2, 0L, navigationCallback);
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.z06
            @Override // java.lang.Runnable
            public final void run() {
                this.i.finish();
            }
        }, 500L);
    }

    public final OobeAbility.b bb() {
        if (this.d0 == null) {
            this.d0 = gjd.c(this.l);
        }
        return this.d0;
    }

    public final void cb() {
        Intent intent = new Intent(this, (Class<?>) CommonProblemActivity.class);
        intent.setFlags(335544320);
        startActivity(intent);
    }

    public void db() {
        Context context = this.mContext;
        al0.d(context, context.getPackageName());
    }

    @Override // com.oplus.aiunit.vision.hgd
    public boolean e3(DevicePageLayout devicePageLayout) {
        Tb();
        return false;
    }

    public final void eb() {
        Intent intent = getIntent();
        String strI = oea.i(intent, "device_address", "");
        String strI2 = oea.i(intent, "device_model", "");
        boolean zB = oea.b(intent, "device_pair_gms_associate", false);
        boolean zB2 = oea.b(intent, "device_pair_transfer", false);
        String strI3 = oea.i(intent, "device_pair_iwatch_key", "");
        String strI4 = oea.i(intent, "device_pair_iwatch_r", "");
        boolean zB3 = oea.b(intent, "device_second", false);
        g5d.i(this, strI2);
        g5d.h(this, strI);
        this.g0 = new PairParams(strI, strI2, zB, zB2, zB3, strI3, strI4);
        this.f0 = oea.i(intent, "device_pair_devicename", "");
        gp4.a("DevicePairActivity", "handleIntent pairParams:" + this.g0);
    }

    public void gb(TextView textView, String str, int i, List<Pair<Integer, Integer>> list) {
        SpannableString spannableString = new SpannableString(str);
        Drawable drawable = ContextCompat.getDrawable(this, i);
        if (drawable != null) {
            for (Pair<Integer, Integer> pair : list) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                spannableString.setSpan(new ImageSpan(drawable, 2), pair.getFirst().intValue(), pair.getSecond().intValue(), 33);
            }
        }
        textView.setText(spannableString);
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    public final void hb() {
        Nb();
        lo4.devicePrimary.callApi.h(this.g0.getId(), d5c.E(), new d(), kq4.c.a, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, 0);
    }

    public final void ib() {
        Za(true);
    }

    public final void jb() {
        gp4.d("DevicePairActivity", "jumpSuccess");
        if (!this.g0.getGmsAssociate()) {
            Sb();
            return;
        }
        if (this.e0) {
            u1.c().a("/app/MainActivity").withBoolean("from_oobe", true).withFlags(335544320).navigation(this);
        } else {
            Intent intent = new Intent(this.mContext, (Class<?>) PairGuideActivity.class);
            intent.setFlags(335544320);
            intent.putExtra("device_address", this.k);
            intent.putExtra("device_model", this.l);
            intent.putExtra("device_skip_pair", true);
            this.mContext.startActivity(intent);
        }
        finish();
    }

    public final /* synthetic */ void kb(View view) {
        ab(true, true, new a());
    }

    public final /* synthetic */ void lambda$initView$0(View view) {
        Ya();
    }

    public final /* synthetic */ void lb(View view) {
        ib();
    }

    public final /* synthetic */ Unit mb(ConstraintLayout.LayoutParams layoutParams) {
        this.Y.setWatchCenterLayoutParams(layoutParams);
        return Unit.INSTANCE;
    }

    public final /* synthetic */ void nb(View view) {
        ib();
    }

    public final /* synthetic */ void ob(View view) {
        hb();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        ib();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.v < 1000) {
            return;
        }
        this.v = jCurrentTimeMillis;
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        za(false);
        eb();
        ta(this.g0.getId(), this.g0.getModel());
        setContentView(R$layout.activity_device_pair);
        initView();
        fb();
        Ob(0);
        Tb();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R$menu.pair_medal_details_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() throws IllegalStateException, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        gp4.a("DevicePairActivity", "onDestroy");
        stopService(new Intent(this, (Class<?>) PairService.class));
        this.u.i();
        this.Z.K();
        kx1 kx1Var = this.w;
        if (kx1Var != null) {
            kx1Var.y();
        }
        lo4.businessApi.removePairMonitor(this.X, this.k, this.l);
        super.onDestroy();
    }

    @Override // com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != com.heytap.health.watchpair.R$id.menu_cancel) {
            return super.onOptionsItemSelected(menuItem);
        }
        ib();
        return true;
    }

    public final /* synthetic */ void pb(View view) {
        ib();
    }

    public final /* synthetic */ void qb(View view) {
        ib();
    }

    public final /* synthetic */ void rb(View view) {
        cb();
    }

    public final /* synthetic */ String sb(DeviceModel deviceModel) {
        return deviceModel.S5() ? deviceModel.i7("") : deviceModel.i7(this.k);
    }

    public final /* synthetic */ void tb(View view) {
        yx1 yx1Var = yx1.a;
        if (yx1Var.o()) {
            return;
        }
        yx1Var.r(this, null);
    }

    public final /* synthetic */ void ub(View view) {
        this.u.h();
    }

    public final /* synthetic */ void vb(View view) {
        db();
    }

    public final /* synthetic */ void wb(MediaPlayer mediaPlayer) {
        Gb();
    }

    @Override // com.heytap.health.base.BaseOobeActivity
    public void xa() {
        ib();
    }

    public final /* synthetic */ void xb(MediaPlayer mediaPlayer) {
        jb();
    }

    public void yb() {
        bb().k3(this.Z);
    }

    public void zb(boolean z) {
        this.e0 = z;
    }
}
