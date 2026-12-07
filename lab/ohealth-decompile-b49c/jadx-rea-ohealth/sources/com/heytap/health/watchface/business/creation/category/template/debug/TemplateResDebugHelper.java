package com.heytap.health.watchface.business.creation.category.template.debug;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.debug.TemplateDebugResourceHelper;
import com.heytap.health.watchface.business.creation.category.template.debug.TemplateResDebugHelper;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.p6b;
import com.oplus.aiunit.vision.ufl;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0002\u0010\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/debug/TemplateResDebugHelper;", "", "Lcom/heytap/health/watchface/business/creation/category/template/debug/TemplateResDebugHelper$b;", "host", "<init>", "(Lcom/heytap/health/watchface/business/creation/category/template/debug/TemplateResDebugHelper$b;)V", "", "f", "()V", "Landroid/net/Uri;", "treeUri", "d", "(Landroid/net/Uri;)V", "c", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/health/watchface/business/creation/category/template/debug/TemplateResDebugHelper$b;", "b", "Landroid/net/Uri;", "pendingImportTreeUri", "Lcom/heytap/health/watchface/business/creation/category/template/debug/TemplateDebugResourceHelper$b;", "Lcom/heytap/health/watchface/business/creation/category/template/debug/TemplateDebugResourceHelper$b;", "pendingImportPlan", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class TemplateResDebugHelper {
    public static final int e = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final b host;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Uri pendingImportTreeUri;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public TemplateDebugResourceHelper.ImportPlan pendingImportPlan;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\bR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/debug/TemplateResDebugHelper$b;", "", "", "message", "", "n2", "(Ljava/lang/String;)V", CmcdData.STREAMING_FORMAT_HLS, "()V", "Lcom/heytap/health/watchface/business/creation/category/template/debug/TemplateDebugResourceHelper$b;", "plan", "Ljava/lang/Runnable;", "onConfirm", "R5", "(Lcom/heytap/health/watchface/business/creation/category/template/debug/TemplateDebugResourceHelper$b;Ljava/lang/Runnable;)V", "L0", "Landroid/content/Context;", "I8", "()Landroid/content/Context;", "appContext", "Landroidx/lifecycle/LifecycleOwner;", "G8", "()Landroidx/lifecycle/LifecycleOwner;", "coroutineScopeOwner", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "getDeviceInfo", "()Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
        @NotNull
        LifecycleOwner G8();

        @NotNull
        Context I8();

        void L0();

        void R5(@NotNull TemplateDebugResourceHelper.ImportPlan plan, @NotNull Runnable onConfirm);

        @Nullable
        Proto.DeviceInfo getDeviceInfo();

        void h();

        void n2(@NotNull String message);
    }

    public TemplateResDebugHelper(@NotNull b host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.host = host;
    }

    public static final void e(TemplateResDebugHelper templateResDebugHelper) {
        templateResDebugHelper.c();
    }

    public final void c() {
        TemplateDebugResourceHelper.ImportPlan importPlan;
        Uri uri = this.pendingImportTreeUri;
        if (uri == null || (importPlan = this.pendingImportPlan) == null) {
            return;
        }
        this.pendingImportTreeUri = null;
        this.pendingImportPlan = null;
        Proto.DeviceInfo deviceInfo = this.host.getDeviceInfo();
        String deviceMac = deviceInfo != null ? deviceInfo.getDeviceMac() : null;
        if (deviceMac == null) {
            deviceMac = "";
        }
        if (StringsKt.isBlank(deviceMac)) {
            iin.e(this.host.I8().getString(R$string.watch_face_template_debug_import_failed, "device mac missing"));
            return;
        }
        String strK = new ufl(p6b.a(deviceMac)).K();
        b bVar = this.host;
        String string = bVar.I8().getString(R$string.watch_face_template_debug_importing);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        bVar.n2(string);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.host.G8()), null, null, new TemplateResDebugHelper$confirmImportAndLoadTemplate$1(this, uri, strK, importPlan, deviceInfo, null), 3, null);
    }

    public final void d(@NotNull Uri treeUri) {
        Object objM4889constructorimpl;
        Intrinsics.checkNotNullParameter(treeUri, "treeUri");
        try {
            Result.Companion companion = Result.INSTANCE;
            this.host.I8().getContentResolver().takePersistableUriPermission(treeUri, 1);
            objM4889constructorimpl = Result.m4889constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g("TemplateResDebugHelper", "takePersistableUriPermission failed: " + thM4892exceptionOrNullimpl.getMessage());
        }
        TemplateDebugResourceHelper.ImportPlan importPlanK = TemplateDebugResourceHelper.a.k(this.host.I8(), treeUri);
        if (importPlanK == null) {
            iin.e(this.host.I8().getString(R$string.watch_face_template_debug_import_invalid_folder));
            return;
        }
        this.pendingImportTreeUri = treeUri;
        this.pendingImportPlan = importPlanK;
        this.host.R5(importPlanK, new Runnable() { // from class: com.oplus.aiunit.vision.uzm
            @Override // java.lang.Runnable
            public final void run() {
                TemplateResDebugHelper.e(this.i);
            }
        });
    }

    public final void f() {
        this.host.L0();
    }
}
