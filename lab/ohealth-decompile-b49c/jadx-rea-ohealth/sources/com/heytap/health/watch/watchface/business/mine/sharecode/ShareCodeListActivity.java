package com.heytap.health.watch.watchface.business.mine.sharecode;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.platform.ComposeView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity;
import com.heytap.health.watch.watchface.business.mine.sharecode.ShareCodeListActivity;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.network.bean.ShareCodeDto;
import com.heytap.health.watchface.utils.BiEventUtil;
import com.oplus.aiunit.vision.aci;
import com.oplus.aiunit.vision.dai;
import com.oplus.aiunit.vision.kbi;
import com.oplus.aiunit.vision.lbi;
import com.oplus.aiunit.vision.obi;
import com.oplus.aiunit.vision.rc8;
import com.oplus.aiunit.vision.u1;
import com.platform.account.webview.constant.Constants;
import java.util.List;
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
@Route(path = "/watch_face/main/ShareCodeListActivity")
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 O2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002:\u0001PB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0005J\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\u00062\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0005J\u001f\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0006H\u0014¢\u0006\u0004\b(\u0010\u0005R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00170)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R+\u00103\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\u001c8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u0010#R+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\u001c8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b4\u0010/\u001a\u0004\b5\u00101\"\u0004\b6\u0010#R+\u0010\u001e\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\u001c8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b7\u0010/\u001a\u0004\b8\u00101\"\u0004\b9\u0010#R+\u0010=\u001a\u00020\u001c2\u0006\u0010-\u001a\u00020\u001c8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b:\u0010/\u001a\u0004\b;\u00101\"\u0004\b<\u0010#R\u0016\u0010@\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010J\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010?R\u0016\u0010N\u001a\u00020K8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006Q"}, d2 = {"Lcom/heytap/health/watch/watchface/business/mine/sharecode/ShareCodeListActivity;", "Lcom/heytap/health/watch/watchface/base/BaseWatchFaceSyncActivity;", "Lcom/oplus/aiunit/vision/lbi;", "Lcom/oplus/aiunit/vision/kbi;", "<init>", "()V", "", "Za", "Ka", "", "xa", "()Ljava/lang/String;", "Landroid/view/View;", "wa", "()Landroid/view/View;", Constants.JS_ACTION_ON_RESUME, "Landroid/os/Bundle;", "savedInstanceState", "z6", "(Landroid/os/Bundle;)V", "Wa", "()Lcom/oplus/aiunit/vision/kbi;", "", "Lcom/oplus/aiunit/vision/aci;", "items", "a3", "(Ljava/util/List;)V", "T6", "", "hasMore", "isLoadingMore", "h4", "(ZZ)V", "refreshing", "r7", "(Z)V", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "view", "e3", "(Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;)Z", "onDestroy", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "o", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "uiItems", "<set-?>", TtmlNode.TAG_P, "Landroidx/compose/runtime/MutableState;", "Xa", "()Z", "bb", "isEmpty", "q", "La", "cb", "r", "Ya", "db", CmcdData.STREAMING_FORMAT_SS, "Va", "eb", "pullRefreshing", "t", "Z", "delayDismissAfterPull", "Landroid/os/Handler;", "u", "Landroid/os/Handler;", "mainHandler", "Ljava/lang/Runnable;", "v", "Ljava/lang/Runnable;", "refreshDismissRunnable", "w", "pageShowReported", "Lcom/oplus/aiunit/vision/dai;", "x", "Lcom/oplus/aiunit/vision/dai;", "actionHandler", "y", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareCodeListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareCodeListActivity.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/ShareCodeListActivity\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,175:1\n81#2:176\n107#2,2:177\n81#2:179\n107#2,2:180\n81#2:182\n107#2,2:183\n81#2:185\n107#2,2:186\n1#3:188\n1225#4,6:189\n1225#4,6:195\n1225#4,6:201\n1225#4,6:207\n1225#4,6:213\n1225#4,6:219\n1225#4,6:225\n1225#4,6:231\n*S KotlinDebug\n*F\n+ 1 ShareCodeListActivity.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/ShareCodeListActivity\n*L\n35#1:176\n35#1:177,2\n36#1:179\n36#1:180,2\n37#1:182\n37#1:183,2\n38#1:185\n38#1:186,2\n68#1:189,6\n72#1:195,6\n73#1:201,6\n74#1:207,6\n75#1:213,6\n76#1:219,6\n77#1:225,6\n78#1:231,6\n*E\n"})
/* loaded from: classes2.dex */
public final class ShareCodeListActivity extends BaseWatchFaceSyncActivity<lbi, kbi> implements lbi {
    public static final int z = 8;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateList<aci> uiItems = SnapshotStateKt.mutableStateListOf();

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final MutableState isEmpty;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final MutableState hasMore;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final MutableState isLoadingMore;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final MutableState pullRefreshing;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean delayDismissAfterPull;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Handler mainHandler;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public Runnable refreshDismissRunnable;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean pageShowReported;

    /* renamed from: x, reason: from kotlin metadata */
    public dai actionHandler;

    public ShareCodeListActivity() {
        Boolean bool = Boolean.FALSE;
        this.isEmpty = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bool, null, 2, null);
        this.hasMore = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bool, null, 2, null);
        this.isLoadingMore = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bool, null, 2, null);
        this.pullRefreshing = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(bool, null, 2, null);
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    public static final Proto.DeviceInfo Ma(ShareCodeListActivity shareCodeListActivity) {
        Proto.DeviceInfo deviceInfoS = ((kbi) shareCodeListActivity.k).s();
        return deviceInfoS == null ? rc8.a.c() : deviceInfoS;
    }

    public static final Unit Na(ShareCodeListActivity shareCodeListActivity) {
        ((kbi) shareCodeListActivity.k).Q();
        return Unit.INSTANCE;
    }

    @ComposableTarget(applier = "androidx.compose.ui.UiComposable")
    @Composable
    public static final Unit Oa(final ShareCodeListActivity shareCodeListActivity, Composer composer, int i) {
        if ((i & 3) == 2 && composer.getSkipping()) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1548975077, i, -1, "com.heytap.health.watch.watchface.business.mine.sharecode.ShareCodeListActivity.getNormalLayoutView.<anonymous>.<anonymous> (ShareCodeListActivity.kt:61)");
            }
            SnapshotStateList<aci> snapshotStateList = shareCodeListActivity.uiItems;
            boolean zXa = shareCodeListActivity.Xa();
            boolean zLa = shareCodeListActivity.La();
            boolean zYa = shareCodeListActivity.Ya();
            boolean zVa = shareCodeListActivity.Va();
            boolean zChangedInstance = composer.changedInstance(shareCodeListActivity);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.oplus.aiunit.vision.gbi
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ShareCodeListActivity.Qa(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            boolean zChangedInstance2 = composer.changedInstance(shareCodeListActivity);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.oplus.aiunit.vision.hbi
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ShareCodeListActivity.Ra(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function0 function02 = (Function0) objRememberedValue2;
            boolean zChangedInstance3 = composer.changedInstance(shareCodeListActivity);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.oplus.aiunit.vision.ibi
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ShareCodeListActivity.Sa(this.i, (ShareCodeDto) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            Function1 function1 = (Function1) objRememberedValue3;
            dai daiVar = shareCodeListActivity.actionHandler;
            if (daiVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("actionHandler");
                daiVar = null;
            }
            boolean zChangedInstance4 = composer.changedInstance(daiVar);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new ShareCodeListActivity$getNormalLayoutView$5$1$4$1(daiVar);
                composer.updateRememberedValue(objRememberedValue4);
            }
            Function1 function12 = (Function1) objRememberedValue4;
            dai daiVar2 = shareCodeListActivity.actionHandler;
            if (daiVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("actionHandler");
                daiVar2 = null;
            }
            boolean zChangedInstance5 = composer.changedInstance(daiVar2);
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChangedInstance5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new ShareCodeListActivity$getNormalLayoutView$5$1$5$1(daiVar2);
                composer.updateRememberedValue(objRememberedValue5);
            }
            Function1 function13 = (Function1) objRememberedValue5;
            dai daiVar3 = shareCodeListActivity.actionHandler;
            if (daiVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("actionHandler");
                daiVar3 = null;
            }
            boolean zChangedInstance6 = composer.changedInstance(daiVar3);
            Object objRememberedValue6 = composer.rememberedValue();
            if (zChangedInstance6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new ShareCodeListActivity$getNormalLayoutView$5$1$6$1(daiVar3);
                composer.updateRememberedValue(objRememberedValue6);
            }
            Function1 function14 = (Function1) objRememberedValue6;
            dai daiVar4 = shareCodeListActivity.actionHandler;
            if (daiVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("actionHandler");
                daiVar4 = null;
            }
            boolean zChangedInstance7 = composer.changedInstance(daiVar4);
            Object objRememberedValue7 = composer.rememberedValue();
            if (zChangedInstance7 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new ShareCodeListActivity$getNormalLayoutView$5$1$7$1(daiVar4);
                composer.updateRememberedValue(objRememberedValue7);
            }
            Function1 function15 = (Function1) objRememberedValue7;
            boolean zChangedInstance8 = composer.changedInstance(shareCodeListActivity);
            Object objRememberedValue8 = composer.rememberedValue();
            if (zChangedInstance8 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.oplus.aiunit.vision.jbi
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ShareCodeListActivity.Pa(this.i);
                    }
                };
                composer.updateRememberedValue(objRememberedValue8);
            }
            ShareCodeListScreenKt.n(snapshotStateList, zXa, zLa, zYa, zVa, function0, function02, function1, function12, function13, function14, function15, (Function0) objRememberedValue8, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Unit Pa(ShareCodeListActivity shareCodeListActivity) {
        u1.c().a("/watch_face/main/RedeemActivity").withFlags(268435456).addFlags(67108864).navigation(shareCodeListActivity);
        return Unit.INSTANCE;
    }

    public static final Unit Qa(ShareCodeListActivity shareCodeListActivity) {
        shareCodeListActivity.delayDismissAfterPull = true;
        ((kbi) shareCodeListActivity.k).Q();
        return Unit.INSTANCE;
    }

    public static final Unit Ra(ShareCodeListActivity shareCodeListActivity) {
        ((kbi) shareCodeListActivity.k).P();
        return Unit.INSTANCE;
    }

    public static final Unit Sa(ShareCodeListActivity shareCodeListActivity, ShareCodeDto dto) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        dai daiVar = shareCodeListActivity.actionHandler;
        if (daiVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("actionHandler");
            daiVar = null;
        }
        daiVar.h(dto.getShareCode());
        return Unit.INSTANCE;
    }

    public static final Unit Ta(ShareCodeListActivity shareCodeListActivity, long j) {
        ((kbi) shareCodeListActivity.k).R(j);
        return Unit.INSTANCE;
    }

    public static final Unit Ua(ShareCodeListActivity shareCodeListActivity, long j, long j2) {
        ((kbi) shareCodeListActivity.k).S(j, j2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean Xa() {
        return ((Boolean) this.isEmpty.getValue()).booleanValue();
    }

    public static final void ab(ShareCodeListActivity shareCodeListActivity) {
        shareCodeListActivity.refreshDismissRunnable = null;
        shareCodeListActivity.eb(false);
    }

    public final void Ka() {
        Runnable runnable = this.refreshDismissRunnable;
        if (runnable != null) {
            this.mainHandler.removeCallbacks(runnable);
        }
        this.refreshDismissRunnable = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean La() {
        return ((Boolean) this.hasMore.getValue()).booleanValue();
    }

    @Override // com.oplus.aiunit.vision.lbi
    public void T6() {
        this.uiItems.clear();
        bb(true);
        cb(false);
        db(false);
        S5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean Va() {
        return ((Boolean) this.pullRefreshing.getValue()).booleanValue();
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceActivity
    @NotNull
    /* renamed from: Wa, reason: merged with bridge method [inline-methods] */
    public kbi sa() {
        return new obi();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean Ya() {
        return ((Boolean) this.isLoadingMore.getValue()).booleanValue();
    }

    public final void Za() {
        Ka();
        if (Va()) {
            Runnable runnable = new Runnable() { // from class: com.oplus.aiunit.vision.abi
                @Override // java.lang.Runnable
                public final void run() {
                    ShareCodeListActivity.ab(this.i);
                }
            };
            this.refreshDismissRunnable = runnable;
            this.mainHandler.postDelayed(runnable, 1200L);
        }
    }

    @Override // com.oplus.aiunit.vision.lbi
    public void a3(@NotNull List<? extends aci> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.uiItems.clear();
        this.uiItems.addAll(items);
        bb(false);
    }

    public final void bb(boolean z2) {
        this.isEmpty.setValue(Boolean.valueOf(z2));
    }

    public final void cb(boolean z2) {
        this.hasMore.setValue(Boolean.valueOf(z2));
    }

    public final void db(boolean z2) {
        this.isLoadingMore.setValue(Boolean.valueOf(z2));
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.oplus.aiunit.vision.hgd
    public boolean e3(@NotNull DevicePageLayout view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ((kbi) this.k).Q();
        return true;
    }

    public final void eb(boolean z2) {
        this.pullRefreshing.setValue(Boolean.valueOf(z2));
    }

    @Override // com.oplus.aiunit.vision.lbi
    public void h4(boolean hasMore, boolean isLoadingMore) {
        cb(hasMore);
        db(isLoadingMore);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseDeviceInfoActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity, com.heytap.health.watch.watchface.base.BaseWatchFaceActivity, com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Ka();
        dai daiVar = this.actionHandler;
        if (daiVar != null) {
            if (daiVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("actionHandler");
                daiVar = null;
            }
            daiVar.j();
        }
        super.onDestroy();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.pageShowReported) {
            return;
        }
        this.pageShowReported = true;
        BiEventUtil.INSTANCE.w();
    }

    @Override // com.oplus.aiunit.vision.lbi
    public void r7(boolean refreshing) {
        if (refreshing) {
            Ka();
            eb(true);
        } else if (this.delayDismissAfterPull) {
            this.delayDismissAfterPull = false;
            Za();
        } else {
            Ka();
            eb(false);
        }
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity
    @NotNull
    public View wa() {
        this.actionHandler = new dai(this, new Function0() { // from class: com.oplus.aiunit.vision.bbi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShareCodeListActivity.Ma(this.i);
            }
        }, new Function0() { // from class: com.oplus.aiunit.vision.cbi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ShareCodeListActivity.Na(this.i);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.dbi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShareCodeListActivity.Ta(this.i, ((Long) obj).longValue());
            }
        }, new Function2() { // from class: com.oplus.aiunit.vision.ebi
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ShareCodeListActivity.Ua(this.i, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        });
        ComposeView composeView = new ComposeView(this, null, 0, 6, null);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1548975077, true, new Function2() { // from class: com.oplus.aiunit.vision.fbi
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ShareCodeListActivity.Oa(this.i, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
        return composeView;
    }

    @Override // com.heytap.health.watch.watchface.base.BaseWatchFaceSyncActivity
    @NotNull
    public String xa() {
        String string = getString(R$string.watch_face_share_code_entry);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.oplus.aiunit.vision.gp9
    public void z6(@Nullable Bundle savedInstanceState) {
    }
}
