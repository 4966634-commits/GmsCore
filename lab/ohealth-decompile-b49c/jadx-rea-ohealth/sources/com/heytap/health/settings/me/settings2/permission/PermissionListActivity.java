package com.heytap.health.settings.me.settings2.permission;

import android.app.AppOpsManager;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.permission.PermissionsUtil;
import com.heytap.health.base.permission.a;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.me.settings2.permission.PermissionListActivity;
import com.heytap.health.watch.notification.NotificationListenerUtil;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jde;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.rj8;
import com.platform.account.webview.constant.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\u00020\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bRf\u0010!\u001aR\u0012\"\u0012 \u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u001d\u0012\u0004\u0012\u00020\u00180\u001d\u0018\u00010\u001cj(\u0012\"\u0012 \u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0012\u0004\u0012\u00020\u00180\u001d\u0012\u0004\u0012\u00020\u00180\u001d\u0018\u0001`\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/heytap/health/settings/me/settings2/permission/PermissionListActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "<init>", "()V", "", "xa", "initToolbar", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", Constants.JS_ACTION_ON_RESUME, "wa", "", "va", "()Z", "ua", "ta", "pa", "", "", "qa", "(F)I", "", "", "perms", "ra", "(Ljava/util/List;)Ljava/lang/String;", "Ljava/util/ArrayList;", "Lkotlin/Pair;", "Lkotlin/collections/ArrayList;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/util/ArrayList;", "permUseList", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "j", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "sa", "()Lcom/coui/appcompat/toolbar/COUIToolbar;", "za", "(Lcom/coui/appcompat/toolbar/COUIToolbar;)V", "toolbar", "k", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPermissionListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermissionListActivity.kt\ncom/heytap/health/settings/me/settings2/permission/PermissionListActivity\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,281:1\n1869#2,2:282\n1869#2,2:284\n*S KotlinDebug\n*F\n+ 1 PermissionListActivity.kt\ncom/heytap/health/settings/me/settings2/permission/PermissionListActivity\n*L\n162#1:282,2\n234#1:284,2\n*E\n"})
/* loaded from: classes11.dex */
public final class PermissionListActivity extends BaseActivity {
    public static final int l = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public ArrayList<Pair<Pair<List<String>, String>, String>> permUseList;

    /* renamed from: j, reason: from kotlin metadata */
    public COUIToolbar toolbar;

    private final void initToolbar() {
        View viewFindViewById = findViewById(R$id.lib_base_toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        za((COUIToolbar) viewFindViewById);
        sa().setTitle(R$string.settings_permission_manager_app);
        initToolbar(sa(), true);
    }

    private final void xa() {
        ((LinearLayout) findViewById(R$id.root_layout)).removeAllViews();
        ArrayList<Pair<Pair<List<String>, String>, String>> arrayList = this.permUseList;
        f2b.o("PermissionListActivity", "perms list size:" + (arrayList != null ? Integer.valueOf(arrayList.size()) : AbstractJsonLexerKt.NULL));
        ArrayList<Pair<Pair<List<String>, String>, String>> arrayList2 = this.permUseList;
        if (arrayList2 != null) {
            Iterator<T> it = arrayList2.iterator();
            while (it.hasNext()) {
                final Pair pair = (Pair) it.next();
                f2b.o("PermissionListActivity", "perm item:" + pair);
                if (!((Collection) ((Pair) pair.getFirst()).getFirst()).isEmpty()) {
                    final LinearLayout linearLayout = (LinearLayout) findViewById(R$id.root_layout);
                    linearLayout.addView(new AccountItemView(linearLayout.getContext()).d((String) ((Pair) pair.getFirst()).getSecond()).f(ra((List) ((Pair) pair.getFirst()).getFirst())).c((List) ((Pair) pair.getFirst()).getFirst()).e(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.ude
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            PermissionListActivity.ya(linearLayout, pair, this, view);
                        }
                    }), -1, qa(64.0f));
                }
            }
        }
    }

    public static final void ya(LinearLayout linearLayout, Pair pair, PermissionListActivity permissionListActivity, View view) {
        Intent intent = new Intent(linearLayout.getContext(), (Class<?>) PermissionDetailAct.class);
        intent.putExtra("permission", (String) ((List) ((Pair) pair.getFirst()).getFirst()).get(0));
        intent.putExtra("permission_name", (String) ((Pair) pair.getFirst()).getSecond());
        intent.putExtra("permission_desc", (String) pair.getSecond());
        permissionListActivity.startActivity(intent);
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.settings_activity_permission_list);
        wa();
        initToolbar();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        xa();
    }

    public final boolean pa() {
        return a.b(this);
    }

    public final int qa(float f) {
        return oth.a(this.mContext, f);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0011 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0011 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String ra(List<String> perms) {
        String string = getString(R$string.settings_already_off);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        for (String str : perms) {
            switch (str.hashCode()) {
                case -1561629405:
                    if (str.equals("android.permission.SYSTEM_ALERT_WINDOW")) {
                        if (pa()) {
                            string = getString(R$string.settings_already_on);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            break;
                        } else {
                            break;
                        }
                    } else if (PermissionsUtil.b(this, str)) {
                        break;
                    } else {
                        string = getString(R$string.settings_already_on);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        break;
                    }
                case -1142799244:
                    if (str.equals("android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
                        if (rj8.b(str) >= 100) {
                            string = getString(R$string.settings_already_on);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            break;
                        } else {
                            break;
                        }
                    } else if (PermissionsUtil.b(this, str)) {
                    }
                    break;
                case -162862488:
                    if (str.equals("android.permission.PACKAGE_USAGE_STATS")) {
                        if (ua()) {
                            string = getString(R$string.settings_already_on);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            break;
                        } else {
                            break;
                        }
                    } else if (PermissionsUtil.b(this, str)) {
                    }
                    break;
                case -121723492:
                    if (str.equals("android.permission.BIND_NOTIFICATION_LISTENER_SERVICE")) {
                        if (ta()) {
                            string = getString(R$string.settings_already_on);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            break;
                        } else {
                            break;
                        }
                    } else if (PermissionsUtil.b(this, str)) {
                    }
                    break;
                case 175802396:
                    if (str.equals("android.permission.READ_MEDIA_IMAGES")) {
                        if (rj8.b(str) >= 100) {
                        }
                    } else if (PermissionsUtil.b(this, str)) {
                    }
                    break;
                case 710297143:
                    if (str.equals("android.permission.READ_MEDIA_VIDEO")) {
                        if (rj8.b(str) >= 100) {
                        }
                    } else if (PermissionsUtil.b(this, str)) {
                    }
                    break;
                case 1777263169:
                    if (str.equals("android.permission.REQUEST_INSTALL_PACKAGES")) {
                        if (va()) {
                            string = getString(R$string.settings_already_on);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            break;
                        } else {
                            break;
                        }
                    } else if (PermissionsUtil.b(this, str)) {
                    }
                    break;
                default:
                    if (PermissionsUtil.b(this, str)) {
                    }
                    break;
            }
        }
        return string;
    }

    @NotNull
    public final COUIToolbar sa() {
        COUIToolbar cOUIToolbar = this.toolbar;
        if (cOUIToolbar != null) {
            return cOUIToolbar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("toolbar");
        return null;
    }

    public final boolean ta() {
        return NotificationListenerUtil.INSTANCE.g(this);
    }

    public final boolean ua() {
        Object systemService = jf8.a().getSystemService("appops");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AppOpsManager");
        return ((AppOpsManager) systemService).startOpNoThrow("android:get_usage_stats", Process.myUid(), jf8.a().getPackageName()) == 0;
    }

    public final boolean va() {
        PackageManager packageManager = getPackageManager();
        if (packageManager != null) {
            return packageManager.canRequestPackageInstalls();
        }
        return false;
    }

    public final void wa() {
        ArrayList<Pair<Pair<List<String>, String>, String>> arrayList;
        ArrayList arrayList2 = new ArrayList();
        f2b.g("PermissionListActivity", "add recognition perm");
        arrayList2.add("android.permission.ACTIVITY_RECOGNITION");
        Unit unit = Unit.INSTANCE;
        jde.Companion companion = jde.INSTANCE;
        Pair pair = TuplesKt.to(TuplesKt.to(arrayList2, companion.c("android.permission.ACTIVITY_RECOGNITION")), companion.d("android.permission.ACTIVITY_RECOGNITION"));
        List listMutableListOf = CollectionsKt.mutableListOf("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION");
        listMutableListOf.add("android.permission.ACCESS_BACKGROUND_LOCATION");
        Pair pair2 = TuplesKt.to(TuplesKt.to(listMutableListOf, companion.c("android.permission.ACCESS_COARSE_LOCATION")), companion.e(CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_BACKGROUND_LOCATION"})));
        Pair pair3 = TuplesKt.to(TuplesKt.to(CollectionsKt.mutableListOf("android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"), companion.c("android.permission.READ_CALENDAR")), companion.e(CollectionsKt.listOf((Object[]) new String[]{"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"})));
        Pair pair4 = TuplesKt.to(TuplesKt.to(CollectionsKt.mutableListOf("android.permission.SEND_SMS"), companion.c("android.permission.SEND_SMS")), companion.d("android.permission.SEND_SMS"));
        Pair pair5 = TuplesKt.to(TuplesKt.to(CollectionsKt.mutableListOf("android.permission.CAMERA"), companion.c("android.permission.CAMERA")), companion.d("android.permission.CAMERA"));
        Pair pair6 = TuplesKt.to(TuplesKt.to(CollectionsKt.mutableListOf("android.permission.READ_CONTACTS"), companion.c("android.permission.READ_CONTACTS")), companion.d("android.permission.READ_CONTACTS"));
        Pair pair7 = TuplesKt.to(TuplesKt.to(CollectionsKt.mutableListOf("android.permission.RECORD_AUDIO"), companion.c("android.permission.RECORD_AUDIO")), companion.d("android.permission.RECORD_AUDIO"));
        List listMutableListOf2 = CollectionsKt.mutableListOf("android.permission.CALL_PHONE", "android.permission.READ_PHONE_STATE");
        listMutableListOf2.add("android.permission.ANSWER_PHONE_CALLS");
        ArrayList<Pair<Pair<List<String>, String>, String>> arrayListArrayListOf = CollectionsKt.arrayListOf(pair, pair2, pair3, pair4, pair5, pair6, pair7, TuplesKt.to(TuplesKt.to(listMutableListOf2, companion.c("android.permission.CALL_PHONE")), companion.d("android.permission.CALL_PHONE")), TuplesKt.to(TuplesKt.to(CollectionsKt.mutableListOf("android.permission.READ_CALL_LOG"), companion.c("android.permission.READ_CALL_LOG")), companion.d("android.permission.READ_CALL_LOG")), TuplesKt.to(TuplesKt.to(CollectionsKt.mutableListOf("android.permission.BIND_NOTIFICATION_LISTENER_SERVICE"), companion.c("android.permission.BIND_NOTIFICATION_LISTENER_SERVICE")), companion.d("android.permission.BIND_NOTIFICATION_LISTENER_SERVICE")), TuplesKt.to(TuplesKt.to(CollectionsKt.mutableListOf("android.permission.PACKAGE_USAGE_STATS"), companion.c("android.permission.PACKAGE_USAGE_STATS")), companion.d("android.permission.PACKAGE_USAGE_STATS")), TuplesKt.to(TuplesKt.to(CollectionsKt.mutableListOf("android.permission.SYSTEM_ALERT_WINDOW"), companion.c("android.permission.SYSTEM_ALERT_WINDOW")), companion.d("android.permission.SYSTEM_ALERT_WINDOW")));
        this.permUseList = arrayListArrayListOf;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (arrayListArrayListOf != null) {
                arrayListArrayListOf.add(TuplesKt.to(TuplesKt.to(CollectionsKt.listOf("android.permission.READ_MEDIA_AUDIO"), companion.c("android.permission.READ_MEDIA_AUDIO")), companion.d("android.permission.READ_MEDIA_AUDIO")));
            }
            ArrayList<Pair<Pair<List<String>, String>, String>> arrayList3 = this.permUseList;
            if (arrayList3 != null) {
                arrayList3.add(TuplesKt.to(TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}), companion.c("android.permission.READ_MEDIA_IMAGES")), companion.e(CollectionsKt.listOf((Object[]) new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}))));
            }
        } else if (arrayListArrayListOf != null) {
            arrayListArrayListOf.add(TuplesKt.to(TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}), companion.c("android.permission.WRITE_EXTERNAL_STORAGE")), companion.e(CollectionsKt.listOf((Object[]) new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}))));
        }
        if (i < 31 || (arrayList = this.permUseList) == null) {
            return;
        }
        arrayList.add(TuplesKt.to(TuplesKt.to(CollectionsKt.listOf((Object[]) new String[]{"android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_SCAN"}), companion.c("android.permission.BLUETOOTH_CONNECT")), companion.e(CollectionsKt.listOf((Object[]) new String[]{"android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_SCAN"}))));
    }

    public final void za(@NotNull COUIToolbar cOUIToolbar) {
        Intrinsics.checkNotNullParameter(cOUIToolbar, "<set-?>");
        this.toolbar = cOUIToolbar;
    }
}
