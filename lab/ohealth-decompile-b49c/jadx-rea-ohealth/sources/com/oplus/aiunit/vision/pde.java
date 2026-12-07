package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Build;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.permission.PermissionsUtil;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\bJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/pde;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "d", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Z", "e", "c", "b", "Landroid/content/Context;", "lib_base_overseasRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPermissionFlagInitializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermissionFlagInitializer.kt\ncom/heytap/health/base/permission/wxbpermission/PermissionFlagInitializer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,125:1\n1869#2,2:126\n1869#2,2:128\n*S KotlinDebug\n*F\n+ 1 PermissionFlagInitializer.kt\ncom/heytap/health/base/permission/wxbpermission/PermissionFlagInitializer\n*L\n78#1:126,2\n119#1:128,2\n*E\n"})
/* loaded from: classes8.dex */
public final class pde {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    public pde(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final boolean a() {
        if (Build.VERSION.SDK_INT >= 31) {
            return zde.j(8, "android.permission.BLUETOOTH_CONNECT") && zde.j(8, "android.permission.BLUETOOTH_SCAN");
        }
        return true;
    }

    public final void b() {
        List<String> listListOf = CollectionsKt.listOf((Object[]) new String[]{"android.permission.READ_PHONE_STATE", "android.permission.READ_CALL_LOG", "android.permission.READ_CONTACTS", "android.permission.SEND_SMS"});
        List list = listListOf;
        CollectionsKt.plus((Collection<? extends String>) list, "android.permission.ANSWER_PHONE_CALLS");
        CollectionsKt.plus((Collection<? extends String>) list, "android.permission.ANSWER_PHONE_CALLS");
        for (String str : listListOf) {
            if (PermissionsUtil.b(this.context, str)) {
                zde.x(9, str, true);
            }
        }
    }

    public final void c() {
        for (String str : CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.READ_PHONE_STATE", "android.permission.ACCESS_BACKGROUND_LOCATION"})) {
            if (PermissionsUtil.b(this.context, str)) {
                zde.x(13, str, true);
            }
        }
        if (Build.VERSION.SDK_INT < 31 || !a()) {
            return;
        }
        zde.x(8, "android.permission.BLUETOOTH_CONNECT", true);
        zde.x(8, "android.permission.BLUETOOTH_SCAN", true);
    }

    public final void d() {
        e();
    }

    public final void e() {
        c();
        b();
    }
}
