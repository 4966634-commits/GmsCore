package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.cloudconfig.CloudConfigCtrl;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/ve5;", "Lcom/oplus/aiunit/vision/wv9;", "<init>", "()V", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudConfigCtrl", "Landroid/content/Context;", "context", "", "", "map", "", "c", "(Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;Landroid/content/Context;Ljava/util/Map;)V", "d", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()J", "tag", "b", "(Ljava/lang/String;)V", "Lcom/heytap/nearx/cloudconfig/CloudConfigCtrl;", "cloudCtrl", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class ve5 implements wv9 {

    /* renamed from: a, reason: from kotlin metadata */
    public CloudConfigCtrl cloudCtrl;

    @Override // com.oplus.aiunit.vision.wv9
    public long a() {
        return 30000L;
    }

    @Override // com.oplus.aiunit.vision.wv9
    public void b(@NotNull String tag) {
        n2b logger;
        Intrinsics.checkParameterIsNotNull(tag, "tag");
        CloudConfigCtrl cloudConfigCtrl = this.cloudCtrl;
        if (cloudConfigCtrl == null || (logger = cloudConfigCtrl.getLogger()) == null) {
            return;
        }
        n2b.b(logger, "DefaultRetryPolicyTAG", "request failed.....default policy catch", null, null, 12, null);
    }

    @Override // com.oplus.aiunit.vision.wv9
    public void c(@NotNull CloudConfigCtrl cloudConfigCtrl, @NotNull Context context, @NotNull Map<String, String> map) {
        Intrinsics.checkParameterIsNotNull(cloudConfigCtrl, "cloudConfigCtrl");
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(map, "map");
        this.cloudCtrl = cloudConfigCtrl;
    }

    @Override // com.oplus.aiunit.vision.wv9
    public void d() {
    }
}
