package com.heytap.health.watchface.business.mine.sharecode.result;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.alibaba.android.arouter.facade.Postcard;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watch.watchface.network.bean.share.ShareStatusResp;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.mine.sharecode.result.ShareResultRoutePresenter;
import com.heytap.health.watchface.network.bean.ShareCodeDto;
import com.oplus.aiunit.vision.ShareImageModel;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bdi;
import com.oplus.aiunit.vision.bei;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.ici;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.oea;
import com.oplus.aiunit.vision.tdi;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.uei;
import com.oplus.aiunit.vision.vei;
import com.oplus.aiunit.vision.wdi;
import com.oplus.aiunit.vision.yei;
import io.reactivex.rxjava3.disposables.a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u0000 12\u00020\u0001:\u00012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0016\u00100\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010\u001b¨\u00063"}, d2 = {"Lcom/heytap/health/watchface/business/mine/sharecode/result/ShareResultRoutePresenter;", "Lcom/oplus/aiunit/vision/uei;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "k", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", "C", "(Landroid/os/Bundle;)V", "P", "K", "Y", "", "b0", "()Ljava/lang/String;", "d0", "", "shareId", "Lcom/heytap/health/watch/watchface/network/bean/share/ShareStatusResp;", "status", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(JLcom/heytap/health/watch/watchface/network/bean/share/ShareStatusResp;)V", ExifInterface.LONGITUDE_WEST, "Z", "(J)V", "X", "a0", "()Ljava/lang/Long;", "Lcom/oplus/aiunit/vision/yei;", "u", "Lcom/oplus/aiunit/vision/yei;", "statusRepository", "Lcom/oplus/aiunit/vision/bdi;", "v", "Lcom/oplus/aiunit/vision/bdi;", "goLauncher", "Lio/reactivex/rxjava3/disposables/a;", "w", "Lio/reactivex/rxjava3/disposables/a;", "queryDisposable", "x", "goShareDisposable", "", "y", "routed", "z", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareResultRoutePresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareResultRoutePresenter.kt\ncom/heytap/health/watchface/business/mine/sharecode/result/ShareResultRoutePresenter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n1#2:220\n*E\n"})
/* loaded from: classes2.dex */
public final class ShareResultRoutePresenter extends uei {

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final yei statusRepository;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final bdi goLauncher;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public a queryDisposable;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public a goShareDisposable;

    /* renamed from: y, reason: from kotlin metadata */
    public boolean routed;
    public static final int A = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public final /* synthetic */ AppCompatActivity j;

        public b(AppCompatActivity appCompatActivity) {
            this.j = appCompatActivity;
        }

        public static final Unit c(ShareResultRoutePresenter shareResultRoutePresenter, boolean z) {
            if (z) {
                vei veiVarT = ShareResultRoutePresenter.T(shareResultRoutePresenter);
                if (veiVarT != null) {
                    veiVarT.h3();
                }
            } else {
                shareResultRoutePresenter.X();
            }
            return Unit.INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void accept(ShareCodeDto merged) {
            Intrinsics.checkNotNullParameter(merged, "merged");
            if (ici.a.a(merged)) {
                ShareImageModel shareImageModelA = wdi.a.a(this.j, merged, ShareResultRoutePresenter.this.l, merged.getThumbnailUrl());
                tdi tdiVar = tdi.a;
                AppCompatActivity appCompatActivity = this.j;
                final ShareResultRoutePresenter shareResultRoutePresenter = ShareResultRoutePresenter.this;
                tdiVar.g(appCompatActivity, shareImageModelA, new Function1() { // from class: com.oplus.aiunit.vision.xei
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ShareResultRoutePresenter.b.c(shareResultRoutePresenter, ((Boolean) obj).booleanValue());
                    }
                });
                return;
            }
            hnp.d("ShareResultRoutePresenter", "goShare not ready shareStatus=" + merged.getShareStatus());
            ShareResultRoutePresenter.this.X();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            hnp.b("ShareResultRoutePresenter", "goShare resolve failed: " + error.getMessage());
            ShareResultRoutePresenter.this.X();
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
        public final void accept(ShareStatusResp status) {
            Intrinsics.checkNotNullParameter(status, "status");
            ShareResultRoutePresenter.this.V(this.j.longValue(), status);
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
            hnp.b("ShareResultRoutePresenter", "queryShareStatus failed: " + error.getMessage());
            ShareResultRoutePresenter.this.X();
        }
    }

    public ShareResultRoutePresenter() {
        yei yeiVar = new yei();
        this.statusRepository = yeiVar;
        this.goLauncher = new bdi(yeiVar);
    }

    public static final /* synthetic */ vei T(ShareResultRoutePresenter shareResultRoutePresenter) {
        return (vei) shareResultRoutePresenter.j();
    }

    public static final String c0(UserDeviceInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String mac = it.getMac();
        if (mac == null || StringsKt.isBlank(mac)) {
            return null;
        }
        return mac;
    }

    @Override // com.oplus.aiunit.vision.wg1
    public void C(@Nullable Bundle savedInstanceState) {
        d0();
    }

    @Override // com.oplus.aiunit.vision.wg1
    public void K() {
        super.K();
        a aVar = this.queryDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        a aVar2 = this.goShareDisposable;
        if (aVar2 != null) {
            aVar2.dispose();
        }
        tdi.a.d();
    }

    @Override // com.oplus.aiunit.vision.uei
    public void P() {
        X();
    }

    public final void V(long shareId, ShareStatusResp status) {
        int shareStatus = status.getShareStatus();
        if (shareStatus == 0) {
            W(shareId, status);
            return;
        }
        if (shareStatus == 4) {
            Z(shareId);
            return;
        }
        hnp.d("ShareResultRoutePresenter", "dispatch fallback shareStatus=" + status.getShareStatus());
        X();
    }

    public final void W(long shareId, ShareStatusResp status) {
        Context contextI = i();
        AppCompatActivity appCompatActivity = contextI instanceof AppCompatActivity ? (AppCompatActivity) contextI : null;
        if (appCompatActivity == null) {
            return;
        }
        ShareCodeDto shareCodeDto = new ShareCodeDto(shareId, null, status.getShareStatus(), null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, 524282, null);
        a aVar = this.goShareDisposable;
        if (aVar != null) {
            aVar.dispose();
        }
        this.goShareDisposable = this.goLauncher.a(shareCodeDto).t(oc0.b()).b(new b(appCompatActivity), new c());
    }

    public final void X() {
        if (this.routed) {
            return;
        }
        this.routed = true;
        Postcard postcardA = u1.c().a("/watch_face/main/ShareCodeListActivity");
        String str = this.p;
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                postcardA.withString("currentMac", str);
            }
        }
        Proto.DeviceInfo deviceInfo = this.l;
        if (deviceInfo != null) {
            postcardA.withByteArray("bundle_device_info", deviceInfo.toByteArray());
        }
        postcardA.withFlags(268435456);
        postcardA.addFlags(67108864);
        postcardA.navigation(i());
        vei veiVar = (vei) j();
        if (veiVar != null) {
            veiVar.h3();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y(Intent intent) {
        String strB0;
        String strH = oea.h(intent, "currentMac");
        if (strH == null || StringsKt.isBlank(strH)) {
            strH = null;
        }
        if (strH == null || StringsKt.isBlank(strH)) {
            String strH2 = oea.h(intent, "currentMac");
            if (strH2 == null) {
                strB0 = b0();
            } else {
                strB0 = StringsKt.isBlank(strH2) ? null : strH2;
                if (strB0 == null) {
                }
            }
            if (strB0 == null || StringsKt.isBlank(strB0)) {
                hnp.g("ShareResultRoutePresenter", "injectMac skipped: no paired device mac");
            } else {
                intent.putExtra("currentMac", strB0);
                hnp.d("ShareResultRoutePresenter", "injectMac fallback from paired device");
            }
        }
    }

    public final void Z(long shareId) {
        Context contextI = i();
        AppCompatActivity appCompatActivity = contextI instanceof AppCompatActivity ? (AppCompatActivity) contextI : null;
        if (appCompatActivity == null) {
            return;
        }
        Proto.DeviceInfo deviceInfo = this.l;
        bei beiVar = bei.a;
        bei.Entry entryC = beiVar.c(shareId);
        if (deviceInfo != null && beiVar.e(entryC) && entryC != null) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(appCompatActivity), null, null, new ShareResultRoutePresenter$openLocalTemplateEdit$1(appCompatActivity, deviceInfo, entryC, this, null), 3, null);
            return;
        }
        hnp.d("ShareResultRoutePresenter", "openLocalTemplateEdit fallback: resource missing shareId=" + shareId);
        X();
    }

    public final Long a0() {
        Intent intent;
        String stringExtra;
        Context contextI = i();
        AppCompatActivity appCompatActivity = contextI instanceof AppCompatActivity ? (AppCompatActivity) contextI : null;
        String string = (appCompatActivity == null || (intent = appCompatActivity.getIntent()) == null || (stringExtra = intent.getStringExtra("shareId")) == null) ? null : StringsKt.trim((CharSequence) stringExtra).toString();
        if (string == null) {
            string = "";
        }
        Long longOrNull = StringsKt.toLongOrNull(string);
        if (longOrNull == null || longOrNull.longValue() <= 0) {
            return null;
        }
        return longOrNull;
    }

    public final String b0() {
        ip4 ip4Var = lo4.managerApi;
        String currActiveMac = ip4Var.getCurrActiveMac();
        if (StringsKt.isBlank(currActiveMac)) {
            currActiveMac = null;
        }
        return currActiveMac != null ? currActiveMac : (String) SequencesKt.firstOrNull(SequencesKt.mapNotNull(CollectionsKt.asSequence(ip4Var.getBoundDeviceInfos()), new Function1() { // from class: com.oplus.aiunit.vision.wei
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShareResultRoutePresenter.c0((UserDeviceInfo) obj);
            }
        }));
    }

    public final void d0() {
        Long lA0 = a0();
        if (lA0 == null) {
            hnp.g("ShareResultRoutePresenter", "route: invalid shareId");
            X();
        } else {
            a aVar = this.queryDisposable;
            if (aVar != null) {
                aVar.dispose();
            }
            this.queryDisposable = this.statusRepository.a(lA0.longValue()).t(oc0.b()).b(new d(lA0), new e());
        }
    }

    @Override // com.oplus.aiunit.vision.wg1, com.oplus.aiunit.vision.e61, com.oplus.aiunit.vision.rg1
    public void k(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Y(intent);
        super.k(intent);
    }
}
