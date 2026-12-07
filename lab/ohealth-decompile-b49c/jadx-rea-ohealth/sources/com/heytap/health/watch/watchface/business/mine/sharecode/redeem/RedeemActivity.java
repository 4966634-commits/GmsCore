package com.heytap.health.watch.watchface.business.mine.sharecode.redeem;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.platform.ComposeView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$menu;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.RedeemActivity;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.c;
import com.heytap.health.watch.watchface.business.mine.sharecode.redeem.model.RedeemResourceResp;
import com.oplus.aiunit.vision.o84;
import com.oplus.aiunit.vision.qog;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.zai;
import com.platform.account.webview.constant.Constants;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Route(path = "/watch_face/main/RedeemActivity")
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 <2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0001=B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00102\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0010H\u0014¢\u0006\u0004\b \u0010\u0005J\u0019\u0010#\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0003H\u0014¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u00102\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0010H\u0016¢\u0006\u0004\b/\u0010\u0005J\u0017\u00102\u001a\u00020\u00102\u0006\u00101\u001a\u000200H\u0014¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0010H\u0002¢\u0006\u0004\b4\u0010\u0005R+\u0010;\u001a\u00020+2\u0006\u00105\u001a\u00020+8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010.¨\u0006>"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/RedeemActivity;", "Lcom/heytap/health/watch/watchface/base/BaseWatchFaceSyncActivity;", "Lcom/oplus/aiunit/vision/qog;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/a;", "<init>", "()V", "", "xa", "()Ljava/lang/String;", "", "isFullScreen", "()Z", "Lcom/heytap/health/base/base/BaseActivity;", "baseActivity", "isStatusBarLight", "(Lcom/heytap/health/base/base/BaseActivity;)Z", "", "configStatusBar", "(Lcom/heytap/health/base/base/BaseActivity;)V", "Landroid/view/View;", "wa", "()Landroid/view/View;", "b3", "w2", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "view", "e3", "(Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;)Z", "Landroid/os/Bundle;", "savedInstanceState", "z6", "(Landroid/os/Bundle;)V", Constants.JS_ACTION_ON_RESUME, "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Oa", "()Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/a;", "Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c;", "state", "U1", "(Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c;)V", "O4", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "Ga", "<set-?>", "o", "Landroidx/compose/runtime/MutableState;", "Na", "()Lcom/heytap/health/watch/watchface/business/mine/sharecode/redeem/c;", "Pa", "uiState", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRedeemActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RedeemActivity.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/redeem/RedeemActivity\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,147:1\n81#2:148\n107#2,2:149\n1225#3,6:151\n1225#3,6:157\n1225#3,6:163\n1225#3,6:169\n*S KotlinDebug\n*F\n+ 1 RedeemActivity.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/redeem/RedeemActivity\n*L\n36#1:148\n36#1:149,2\n55#1:151,6\n56#1:157,6\n57#1:163,6\n58#1:169,6\n*E\n"})
/* loaded from: classes2.dex */
public final class RedeemActivity extends BaseWatchFaceSyncActivity<qog, a> implements qog {
    public static final int q = 8;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final MutableState uiState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new c.Input(null, null, 3, null), null, 2, null);

    public static final void Ha(COUIToolbar cOUIToolbar) {
        o84.a.j(cOUIToolbar);
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Ia(final RedeemActivity redeemActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-225717589, i, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.redeem.RedeemActivity.getNormalLayoutView.<anonymous>.<anonymous> (RedeemActivity.kt:52)");
            }
            c cVarNa = redeemActivity.Na();
            boolean zChangedInstance = composer.changedInstance(redeemActivity);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.oplus.aiunit.vision.fog
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RedeemActivity.Ja(this.i, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            boolean zChangedInstance2 = composer.changedInstance(redeemActivity);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.oplus.aiunit.vision.gog
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RedeemActivity.Ka(this.i, (RedeemResourceResp) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function1 function12 = (Function1) objRememberedValue2;
            boolean zChangedInstance3 = composer.changedInstance(redeemActivity);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.hog
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RedeemActivity.La(this.i, (RedeemResourceResp) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            Function1 function13 = (Function1) objRememberedValue3;
            boolean zChangedInstance4 = composer.changedInstance(redeemActivity);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.oplus.aiunit.vision.iog
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RedeemActivity.Ma(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            RedeemScreenKt.s0(cVarNa, function1, function12, function13, (Function0) objRememberedValue4, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit Ja(RedeemActivity redeemActivity, String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        ((a) redeemActivity.k).Q(code);
        return Unit.INSTANCE;
    }

    public static final Unit Ka(RedeemActivity redeemActivity, RedeemResourceResp resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        ((a) redeemActivity.k).P(resource);
        return Unit.INSTANCE;
    }

    public static final Unit La(RedeemActivity redeemActivity, RedeemResourceResp resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        ((a) redeemActivity.k).R(resource);
        return Unit.INSTANCE;
    }

    public static final Unit Ma(RedeemActivity redeemActivity) {
        ((a) redeemActivity.k).T();
        return Unit.INSTANCE;
    }

    public final void Ga() {
        getWindow().setStatusBarColor(0);
        final COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        if (cOUIToolbar == null) {
            return;
        }
        cOUIToolbar.setBackgroundColor(0);
        COUIToolbar cOUIToolbar2 = this.mToolbar;
        if (cOUIToolbar2 != null) {
            cOUIToolbar2.setBackgroundColor(0);
        }
        o84.a.j(cOUIToolbar);
        cOUIToolbar.post(new Runnable() { // from class: com.oplus.aiunit.vision.eog
            @Override // java.lang.Runnable
            public final void run() {
                RedeemActivity.Ha(cOUIToolbar);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final c Na() {
        return (c) this.uiState.getValue();
    }

    @Override // com.oplus.aiunit.vision.qog
    public void O4() {
        finish();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    @NotNull
    /* renamed from: Oa, reason: merged with bridge method [inline-methods] */
    public a sa() {
        return new b();
    }

    public final void Pa(c cVar) {
        this.uiState.setValue(cVar);
    }

    @Override // com.oplus.aiunit.vision.qog
    public void U1(@NotNull c state) {
        Intrinsics.checkNotNullParameter(state, "state");
        Pa(state);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.oplus.aiunit.vision.gp9
    public void b3() throws IOException {
        S5();
        String code = Na().getCode();
        if (code.length() == 0) {
            zai zaiVar = zai.a;
            String stringExtra = getIntent().getStringExtra("code");
            if (stringExtra == null) {
                stringExtra = "";
            }
            code = zaiVar.b(stringExtra);
        }
        ((a) this.k).U(code);
    }

    @Override // com.oplus.aiunit.vision.v31
    public void configStatusBar(@NotNull BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        fitStatusBar(baseActivity, false, true);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.oplus.aiunit.vision.hgd
    public boolean e3(@NotNull DevicePageLayout view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((a) this.k).T();
        return true;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.oplus.aiunit.vision.v31
    public boolean isStatusBarLight(@NotNull BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        return false;
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(@Nullable Menu menu) {
        getMenuInflater().inflate(R$menu.watch_face_menu_redeem, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        setIntent(intent);
        String stringExtra = intent.getStringExtra("code");
        if (stringExtra == null) {
            stringExtra = "";
        }
        ((a) this.k).S(stringExtra);
    }

    @Override // com.heytap.health.base.base.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != R$id.menu_share_code) {
            return super.onOptionsItemSelected(item);
        }
        u1.c().a("/watch_face/main/ShareCodeListActivity").withFlags(268435456).addFlags(67108864).navigation(this);
        return true;
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Ga();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.oplus.aiunit.vision.gp9
    public void w2() throws IOException {
        b3();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity
    @NotNull
    public View wa() {
        ComposeView composeView = new ComposeView(this, null, 0, 6, null);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-225717589, true, new Function2() { // from class: com.oplus.aiunit.vision.dog
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RedeemActivity.Ia(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity
    @NotNull
    public String xa() {
        String string = getString(R$string.watch_face_share_code_get_watch_face);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.aiunit.vision.gp9
    public void z6(@Nullable Bundle savedInstanceState) {
        Ga();
    }
}
