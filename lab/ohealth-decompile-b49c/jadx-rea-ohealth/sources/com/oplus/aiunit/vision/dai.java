package com.oplus.aiunit.vision;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import com.heytap.health.watch.watchface.business.mine.sharecode.card.ShareTaskStage;
import com.heytap.health.watch.watchface.business.mine.sharecode.card.TemplateShareTaskManager;
import com.heytap.health.watch.watchface.network.bean.share.ShareCreateResp;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.network.bean.ShareCodeDto;
import com.heytap.health.watchface.utils.BiEventUtil;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 ,2\u00020\u0001:\u00010B\u0088\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070\t\u00126\u0010\u0012\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00070\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001e\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001f\u0010\u001cJ\r\u0010 \u001a\u00020\u0007¢\u0006\u0004\b \u0010!J7\u0010&\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\"2\u0016\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\n\u0012\b\u0012\u0006\u0012\u0002\b\u00030$0\tH\u0002¢\u0006\u0004\b&\u0010'J'\u0010,\u001a\u00020\u00072\u0006\u0010)\u001a\u00020(2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00103R/\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106RD\u0010\u0012\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00070\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010B¨\u0006D"}, d2 = {"Lcom/oplus/aiunit/vision/dai;", "", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfoProvider", "", "onListRefresh", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "shareId", "onItemStatusRefresh", "Lkotlin/Function2;", "oldShareId", "newShareId", "onItemReplaceRefresh", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "", "code", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;)V", "Lcom/heytap/health/watchface/network/bean/ShareCodeDto;", "data", "k", "(Lcom/heytap/health/watchface/network/bean/ShareCodeDto;)V", CmcdData.STREAM_TYPE_LIVE, "o", "n", "j", "()V", "", "targetStatus", "Lcom/oplus/aiunit/vision/lki;", Constants.EXTRA_INTENT_ACTION, "r", "(Lcom/heytap/health/watchface/network/bean/ShareCodeDto;ILkotlin/jvm/functions/Function1;)V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Landroidx/appcompat/app/AlertDialog;", "loadingDialog", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Landroidx/appcompat/app/AppCompatActivity;Lcom/heytap/health/watchface/network/bean/ShareCodeDto;Landroidx/appcompat/app/AlertDialog;)V", "q", "(J)Ljava/lang/Long;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "b", "Lkotlin/jvm/functions/Function0;", "c", "d", "Lkotlin/jvm/functions/Function1;", "e", "Lkotlin/jvm/functions/Function2;", "Lcom/oplus/aiunit/vision/fai;", "f", "Lcom/oplus/aiunit/vision/fai;", "repository", "Lcom/oplus/aiunit/vision/bdi;", "g", "Lcom/oplus/aiunit/vision/bdi;", "goLauncher", "Lio/reactivex/rxjava3/disposables/a;", "Lio/reactivex/rxjava3/disposables/a;", "actionDisposable", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareCodeActionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareCodeActionHandler.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/ShareCodeActionHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,228:1\n1#2:229\n*E\n"})
/* loaded from: classes2.dex */
public final class dai {
    public static final int j = 8;

    @NotNull
    public static final Set<ShareTaskStage> k = SetsKt.setOf((Object[]) new ShareTaskStage[]{ShareTaskStage.PRESIGNED, ShareTaskStage.UPLOADING, ShareTaskStage.CREATING, ShareTaskStage.REVIEWING});

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function0<Proto.DeviceInfo> deviceInfoProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> onListRefresh;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<Long, Unit> onItemStatusRefresh;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function2<Long, Long, Unit> onItemReplaceRefresh;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final fai repository;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final bdi goLauncher;

    /* renamed from: h, reason: from kotlin metadata */
    @Nullable
    public io.reactivex.rxjava3.disposables.a actionDisposable;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nShareCodeActionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareCodeActionHandler.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/ShareCodeActionHandler$onGoShare$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,228:1\n1#2:229\n*E\n"})
    public static final class b<T> implements a04 {
        public final /* synthetic */ AlertDialog i;
        public final /* synthetic */ dai j;
        public final /* synthetic */ ShareCodeDto k;
        public final /* synthetic */ AppCompatActivity l;

        public b(AlertDialog alertDialog, dai daiVar, ShareCodeDto shareCodeDto, AppCompatActivity appCompatActivity) {
            this.i = alertDialog;
            this.j = daiVar;
            this.k = shareCodeDto;
            this.l = appCompatActivity;
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void accept(ShareCodeDto merged) {
            Intrinsics.checkNotNullParameter(merged, "merged");
            if (ici.a.a(merged)) {
                this.j.i(this.l, merged, this.i);
                return;
            }
            this.i.dismiss();
            String shareStatusText = merged.getShareStatusText();
            if (shareStatusText == null) {
                shareStatusText = this.j.context.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_image_invalid);
                Intrinsics.checkNotNullExpressionValue(shareStatusText, "getString(...)");
            } else {
                if (StringsKt.isBlank(shareStatusText)) {
                    shareStatusText = null;
                }
                if (shareStatusText == null) {
                }
            }
            iin.e(shareStatusText);
            if (merged.getShareStatus() == this.k.getShareStatus() && Intrinsics.areEqual(merged.getShareCode(), this.k.getShareCode())) {
                return;
            }
            this.j.onListRefresh.invoke();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public final /* synthetic */ ShareCodeDto i;
        public final /* synthetic */ dai j;
        public final /* synthetic */ AppCompatActivity k;
        public final /* synthetic */ AlertDialog l;

        public c(ShareCodeDto shareCodeDto, dai daiVar, AppCompatActivity appCompatActivity, AlertDialog alertDialog) {
            this.i = shareCodeDto;
            this.j = daiVar;
            this.k = appCompatActivity;
            this.l = alertDialog;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            hnp.b("ShareCodeActionHandler", "onGoShare resolve failed: " + error.getMessage());
            if (ici.a.a(this.i)) {
                this.j.i(this.k, this.i, this.l);
            } else {
                this.l.dismiss();
                iin.e(this.j.context.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_image_invalid));
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public final /* synthetic */ Long j;

        public d(Long l) {
            this.j = l;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(ShareCreateResp resp) {
            Intrinsics.checkNotNullParameter(resp, "resp");
            long shareId = resp.getShareId();
            if (shareId <= 0) {
                dai.this.onListRefresh.invoke();
            } else {
                TemplateShareTaskManager.a.f0(this.j.longValue(), resp);
                dai.this.onItemReplaceRefresh.invoke(this.j, Long.valueOf(shareId));
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements a04 {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            hnp.b("ShareCodeActionHandler", "onReshare failed: " + error.getMessage());
            String string = dai.this.context.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_code_action_failed);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            iin.e(wci.a(error, string));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T> implements a04 {
        public final /* synthetic */ Long i;
        public final /* synthetic */ int j;
        public final /* synthetic */ dai k;

        public f(Long l, int i, dai daiVar) {
            this.i = l;
            this.j = i;
            this.k = daiVar;
        }

        @Override // com.oplus.aiunit.vision.a04
        public final void accept(Object it) {
            Intrinsics.checkNotNullParameter(it, "it");
            TemplateShareTaskManager.a.w(this.i.longValue(), this.j);
            this.k.onItemStatusRefresh.invoke(this.i);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g<T> implements a04 {
        public g() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            hnp.b("ShareCodeActionHandler", "share action failed: " + error.getMessage());
            iin.e(dai.this.context.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_code_action_failed));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public dai(@NotNull Context context, @NotNull Function0<Proto.DeviceInfo> deviceInfoProvider, @NotNull Function0<Unit> onListRefresh, @NotNull Function1<? super Long, Unit> onItemStatusRefresh, @NotNull Function2<? super Long, ? super Long, Unit> onItemReplaceRefresh) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceInfoProvider, "deviceInfoProvider");
        Intrinsics.checkNotNullParameter(onListRefresh, "onListRefresh");
        Intrinsics.checkNotNullParameter(onItemStatusRefresh, "onItemStatusRefresh");
        Intrinsics.checkNotNullParameter(onItemReplaceRefresh, "onItemReplaceRefresh");
        this.context = context;
        this.deviceInfoProvider = deviceInfoProvider;
        this.onListRefresh = onListRefresh;
        this.onItemStatusRefresh = onItemStatusRefresh;
        this.onItemReplaceRefresh = onItemReplaceRefresh;
        this.repository = new fai();
        this.goLauncher = new bdi(null, 1, 0 == true ? 1 : 0);
    }

    public static final lki m(dai daiVar, long j2) {
        return daiVar.repository.b(j2);
    }

    public static final lki p(dai daiVar, long j2) {
        return daiVar.repository.d(j2);
    }

    public final void h(@Nullable String code) {
        if (code == null || code.length() == 0) {
            return;
        }
        Object systemService = this.context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("share_code", code));
        iin.e(this.context.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_code_copy_success));
    }

    public final void i(AppCompatActivity activity, ShareCodeDto data, AlertDialog loadingDialog) {
        tdi.a.e(activity, wdi.a.a(this.context, data, this.deviceInfoProvider.invoke(), data.getThumbnailUrl()), loadingDialog);
    }

    public final void j() {
        io.reactivex.rxjava3.disposables.a aVar = this.actionDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        this.actionDisposable = null;
        tdi.a.d();
    }

    public final void k(@NotNull ShareCodeDto data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BiEventUtil.INSTANCE.v(data.getShareCode());
        hnp.a("ShareCodeActionHandler", "onGoShare shareId=" + data.getShareId() + " status=" + data.getShareStatus());
        Context context = this.context;
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity == null) {
            return;
        }
        ShareTaskSnapshot shareTaskSnapshotT0 = TemplateShareTaskManager.a.t0(data.getShareId());
        Integer wfType = data.getWfType();
        boolean z = wfType != null && wfType.intValue() == 10 && data.getShareStatus() == 0 && !zai.a(data.getShareCode());
        if (CollectionsKt.contains(k, shareTaskSnapshotT0 != null ? shareTaskSnapshotT0.getStage() : null) || zbi.c(data.getShareStatus()) || z) {
            if (data.getShareId() > 0) {
                hci.b(hci.a, appCompatActivity, data.getShareId(), "share_list", null, 8, null);
            }
        } else {
            if (!wrc.e()) {
                iin.e(this.context.getString(com.heytap.health.base.R$string.lib_base_network_error_and_tips));
                return;
            }
            AlertDialog alertDialogB = af2.a.b(appCompatActivity, com.heytap.health.watch.watchface.R$string.watch_face_loading);
            alertDialogB.show();
            io.reactivex.rxjava3.disposables.a aVar = this.actionDisposable;
            if (aVar != null) {
                aVar.dispose();
            }
            this.actionDisposable = this.goLauncher.a(data).y(pz8.b("wf_share_go")).t(oc0.b()).b(new b(alertDialogB, this, data, appCompatActivity), new c(data, this, appCompatActivity, alertDialogB));
        }
    }

    public final void l(@NotNull ShareCodeDto data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BiEventUtil.INSTANCE.y(data.getShareCode());
        hnp.a("ShareCodeActionHandler", "onPauseShare shareId=" + data.getShareId());
        r(data, 1, new Function1() { // from class: com.oplus.aiunit.vision.cai
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return dai.m(this.i, ((Long) obj).longValue());
            }
        });
    }

    public final void n(@NotNull ShareCodeDto data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BiEventUtil.INSTANCE.z(data.getShareCode());
        hnp.a("ShareCodeActionHandler", "onReshare shareId=" + data.getShareId());
        Long lQ = q(data.getShareId());
        if (lQ == null) {
            iin.e(this.context.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_code_action_failed));
            return;
        }
        if (!wrc.e()) {
            iin.e(this.context.getString(com.heytap.health.base.R$string.lib_base_network_error_and_tips));
            return;
        }
        io.reactivex.rxjava3.disposables.a aVar = this.actionDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        this.actionDisposable = this.repository.c(lQ.longValue(), this.deviceInfoProvider.invoke(), 180).y(pz8.b("wf_share_reshare")).t(oc0.b()).b(new d(lQ), new e());
    }

    public final void o(@NotNull ShareCodeDto data) {
        Intrinsics.checkNotNullParameter(data, "data");
        BiEventUtil.INSTANCE.z(data.getShareCode());
        hnp.a("ShareCodeActionHandler", "onResumeShare shareId=" + data.getShareId());
        r(data, 0, new Function1() { // from class: com.oplus.aiunit.vision.bai
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return dai.p(this.i, ((Long) obj).longValue());
            }
        });
    }

    public final Long q(long shareId) {
        Long lValueOf = Long.valueOf(shareId);
        if (lValueOf.longValue() > 0) {
            return lValueOf;
        }
        return null;
    }

    public final void r(ShareCodeDto data, int targetStatus, Function1<? super Long, ? extends lki<?>> action) {
        Long lQ = q(data.getShareId());
        if (lQ == null) {
            iin.e(this.context.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_code_action_failed));
            return;
        }
        if (!wrc.e()) {
            iin.e(this.context.getString(com.heytap.health.base.R$string.lib_base_network_error_and_tips));
            return;
        }
        io.reactivex.rxjava3.disposables.a aVar = this.actionDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        this.actionDisposable = action.invoke(lQ).y(pz8.b("wf_share_action")).t(oc0.b()).b(new f(lQ, targetStatus, this), new g());
    }
}
