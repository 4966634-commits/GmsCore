package com.heytap.health.watchpair.setting.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.watchpair.ability.OobeAbility;
import com.heytap.health.watchpair.setting.BaseOobeCompatActivity;
import com.heytap.health.watchpair.setting.ui.OobePermissionActivity;
import com.oplus.aiunit.vision.gjd;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.mb1;
import com.oplus.aiunit.vision.xkd;
import com.oplus.aiunit.vision.zde;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\r\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0003J\r\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0003R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/heytap/health/watchpair/setting/ui/OobePermissionActivity;", "Lcom/heytap/health/watchpair/setting/BaseOobeCompatActivity;", "<init>", "()V", "", "ob", "()Z", "Landroid/os/Bundle;", "savedInstanceState", "", "Ta", "(Landroid/os/Bundle;)V", "Lcom/oplus/aiunit/vision/mb1;", "Sa", "()Lcom/oplus/aiunit/vision/mb1;", "Wa", "ub", "sb", "rb", "", "z", "Ljava/lang/String;", "TAG", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOobePermissionActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OobePermissionActivity.kt\ncom/heytap/health/watchpair/setting/ui/OobePermissionActivity\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,93:1\n37#2:94\n36#2,3:95\n37#2:98\n36#2,3:99\n*S KotlinDebug\n*F\n+ 1 OobePermissionActivity.kt\ncom/heytap/health/watchpair/setting/ui/OobePermissionActivity\n*L\n58#1:94\n58#1:95,3\n76#1:98\n76#1:99,3\n*E\n"})
/* loaded from: classes2.dex */
public final class OobePermissionActivity extends BaseOobeCompatActivity {

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "OobePermissionActivity";

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/watchpair/setting/ui/OobePermissionActivity$a", "Lcom/oplus/aiunit/vision/zde$f;", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements zde.f {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            OobePermissionActivity.this.sb();
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"com/heytap/health/watchpair/setting/ui/OobePermissionActivity$b", "Lcom/oplus/aiunit/vision/zde$f;", "", "b", "()V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements zde.f {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void a() {
            OobePermissionActivity.this.rb();
        }

        @Override // com.oplus.aiunit.vision.zde.f
        public void b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Fragment tb() {
        return new PermissionUiFragment();
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    @NotNull
    public mb1 Sa() {
        return Ya(new Function0() { // from class: com.oplus.aiunit.vision.gkd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return OobePermissionActivity.tb();
            }
        }, "permission_content");
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Ta(@Nullable Bundle savedInstanceState) {
        OobeAbility.b bVarC = gjd.c(this.l);
        TextView textViewNa = Na();
        Integer num = bVarC.K5()[0];
        Intrinsics.checkNotNull(num);
        textViewNa.setText(num.intValue());
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public void Wa() {
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity, com.heytap.health.base.BaseOobeActivity, com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.watchpair.setting.BaseOobeCompatActivity
    public boolean ob() {
        return false;
    }

    public final void rb() {
        OobeAbility.b bVarC = gjd.c(this.l);
        if (!bVarC.I1()) {
            sb();
        } else {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            new zde.d(this, 11).r(true).o((String[]) bVarC.o2().toArray(new String[0])).n(new a()).t();
        }
    }

    public final void sb() {
        xkd.Q(this);
    }

    public final void ub() {
        ArrayList arrayList = new ArrayList();
        for (String str : gjd.c(this.l).R3()) {
            if (!zde.j(9, str)) {
                arrayList.add(str);
            }
        }
        gp4.a(this.TAG, "requestAllPermissions:" + arrayList.size());
        if (arrayList.size() > 0) {
            new zde.d(this, 9).r(true).o((String[]) arrayList.toArray(new String[0])).n(new b()).t();
        } else {
            rb();
        }
    }
}
